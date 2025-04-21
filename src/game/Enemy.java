package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener, CollisionListener {
    // Constants
    private static final Shape ENEMY_SHAPE = new BoxShape(0.8f, 1.2f);
    private static final BodyImage IMAGE_RIGHT = new BodyImage("data/enemy.png", 2f);
    private static final BodyImage IMAGE_LEFT = new BodyImage("data/enemy.png", 2f);
    private static final int SPEED = 3;
    private static final int RANGE = 5;
    private static final int SHOOT_INTERVAL = 100;
    private static final float DETECTION_RANGE = 8.0f;
    private static final int MAX_HEALTH = 4;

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
        this.currentHealth = MAX_HEALTH;
        this.healthBar = new HealthBar(MAX_HEALTH);
        this.addCollisionListener(this);
        world.addStepListener(this);
        updateEnemyImage();
        startWalking(SPEED);
    }

    private void updateEnemyImage() {
        this.removeAllImages();
        currentImage = this.addImage(facingRight ? IMAGE_RIGHT : IMAGE_LEFT);
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        leftBoundary = position.x - RANGE;
        rightBoundary = position.x + RANGE;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        handleMovement();
        handleShooting();
    }

    @Override
    public void postStep(StepEvent stepEvent) {}

    private void handleMovement() {
        float x = getPosition().x;
        if (x > rightBoundary) {
            changeDirection(false);
        } else if (x < leftBoundary) {
            changeDirection(true);
        }
    }

    private void changeDirection(boolean moveRight) {
        facingRight = moveRight;
        updateEnemyImage();
        startWalking(moveRight ? SPEED : -SPEED);
    }

    /*private void handleShooting() {
        if (--shootCooldown <= 0) {
            Player player = null;
            if (isPlayerInRange(player)) {
                shoot();
                shootCooldown = SHOOT_INTERVAL;
            }
        }
    }*/
    private void handleShooting() {
        if (--shootCooldown <= 0) {
            World world = this.getWorld();
            Player player = null;



            if (isPlayerInRange(player)) {
                shoot();
                shootCooldown = SHOOT_INTERVAL;
            }
        }
    }


    private boolean isPlayerInRange(Player player) {
        if (player == null) return false;

        Vec2 delta = this.getPosition().sub(player.getPosition());
        float distance = delta.length();
        boolean playerOnRight = player.getPosition().x > this.getPosition().x;

        return distance <= DETECTION_RANGE && ((playerOnRight && facingRight) || (!playerOnRight && !facingRight));
    }

    private void shoot() {
        Vec2 direction = facingRight ? new Vec2(1, 0) : new Vec2(-1, 0);
        Vec2 bulletPosition = this.getPosition().add(direction);
        Vec2 velocity = direction.mul(6);
        new EnemyShoot(getWorld(), bulletPosition, velocity);
    }

    @Override
    public void collide(CollisionEvent e) {
        Body other = e.getOtherBody();
        if (other instanceof Player player) {
            player.takeDamage(1);
        } else if (other instanceof Shoot) {
            takeDamage(1);
            other.destroy();
        }
    }

    public void takeDamage(int amount) {
        currentHealth = Math.max(0, currentHealth - amount);
        healthBar.setHealth(currentHealth);
        if (currentHealth <= 0)
            destroyEnemy();


    }

    private void destroyEnemy() {
        maybeDropItem();
        this.destroy();
    }

    private void maybeDropItem() {
        double chance = Math.random();
        Vec2 pos = this.getPosition();
        if (chance < 0.3) {
            new BulletPickup(getWorld()).setPosition(pos);
        } else if (chance < 0.5) {
            new Pickup(getWorld()).setPosition(pos);
        }
    }

    public HealthBar getHealthBar() {
        return healthBar;
    }

    public int getHealth() {
        return currentHealth;
    }
}
