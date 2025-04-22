package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener, CollisionListener {
    // Constants
    private static final BodyImage IMAGE_RIGHT = new BodyImage("data/enemy.png", 2f);
    private static final BodyImage IMAGE_LEFT = new BodyImage("data/enemy.png", 2f); // Create flipped version
    private static final Shape ENEMY_SHAPE = new BoxShape(0.8f, 1.2f);
    private static final int SPEED = 3;
    private static final int RANGE = 5;
    private static final int SHOOT_INTERVAL = 100;
    private static final float DETECTION_RANGE = 8.0f;
    private static final int MAX_HEALTH = 3;

    // State variables
    private float leftBoundary, rightBoundary;
    private boolean facingRight = true;
    private int shootCooldown = 0;
    private int currentHealth;
    private HealthBar healthBar;
    private AttachedImage currentImage;

    public Enemy(World world) {
        super(world, ENEMY_SHAPE);
        initializeEnemy(world);
    }

    private void initializeEnemy(World world) {
        world.addStepListener(this);
        this.addCollisionListener(this);
        this.currentHealth = MAX_HEALTH;
        this.healthBar = new HealthBar(MAX_HEALTH);
        updateEnemyImage();
        startWalking(SPEED);
    }

    // Health management
    public void takeDamage(int amount) {
        currentHealth = Math.max(0, currentHealth - amount);
        healthBar.setHealth(currentHealth);

        if (currentHealth <= 0) {
            destroyEnemy();
        }
    }

    private void destroyEnemy() {
        // Drop items before destruction
        maybeDropItem();
        this.destroy();
    }

    private void maybeDropItem() {
        double chance = Math.random();
        Vec2 position = this.getPosition();

        if (chance < 0.3) {
            new BulletPickup(getWorld()).setPosition(position);
        } else if (chance < 0.5) {
            new Pickup(getWorld()).setPosition(position);
        }
    }

    // Visuals
    private void updateEnemyImage() {
        this.removeAllImages();

        if (facingRight) {
            currentImage = this.addImage(IMAGE_RIGHT);
        } else {
            currentImage = this.addImage(IMAGE_LEFT);
            // No need to flip if you have separate left/right images
        }
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        leftBoundary = position.x - RANGE;
        rightBoundary = position.x + RANGE;
    }

    // Combat
    private boolean isPlayerInRange(Player player) {
        if (player == null) return false;

        float distance = this.getPosition().sub(player.getPosition()).length();
        boolean playerOnRight = player.getPosition().x > this.getPosition().x;

        return distance <= DETECTION_RANGE &&
                ((playerOnRight && facingRight) || (!playerOnRight && !facingRight));
    }

    private void shoot() {
        Vec2 direction = facingRight ? new Vec2(1, 0) : new Vec2(-1, 0);
        Vec2 bulletPosition = this.getPosition().add(direction);
        Vec2 velocity = direction.mul(6);

        new EnemyShoot(getWorld(), bulletPosition, velocity);
    }

    // StepListener implementation
    @Override
    public void preStep(StepEvent stepEvent) {
        handleMovement();
        handleShooting();
    }

    private void handleMovement() {
        Vec2 position = getPosition();
        if (position.x > rightBoundary) {
            changeDirection(false);
        } else if (position.x < leftBoundary) {
            changeDirection(true);
        }
    }

    private void changeDirection(boolean moveRight) {
        facingRight = moveRight;
        updateEnemyImage();
        startWalking(moveRight ? SPEED : -SPEED);
    }

    private void handleShooting() {
        if (shootCooldown-- <= 0) {
            Player player = getWorld() instanceof GameWorld ?
                    ((GameWorld) getWorld()).getPlayer() : null;

            if (isPlayerInRange(player)) {
                shoot();
                shootCooldown = SHOOT_INTERVAL;
            }
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {}

    // Collision handling
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.takeDamage(1); // Use proper damage method
        } else if (e.getOtherBody() instanceof Shoot) {
            takeDamage(1); // Use consistent damage system
            e.getOtherBody().destroy();
        }
    }

    // Getters
    public HealthBar getHealthBar() {
        return healthBar;
    }

    public int getHealth() {
        return currentHealth;
    }
}