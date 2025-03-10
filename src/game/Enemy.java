package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener, CollisionListener {

    private static final BodyImage imageRight = new BodyImage("data/enemy.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/enemy.png", 2f); // Should be flipped in image editor
    private static final Shape enemyShape = new BoxShape(0.8f, 1.2f);
    private final int SPEED = 3;

    private float left, right;
    private final int RANGE = 5;
    private int health = 2;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private int shootCooldown = 0;
    private final int SHOOT_INTERVAL = 100; // Steps between shots (adjust as needed)
    private static final float DETECTION_RANGE = 8.0f; // Range to detect player

    public Enemy(World world) {
        super(world, enemyShape);
        world.addStepListener(this);
        this.addCollisionListener(this);
        updateEnemyImage();
        startWalking(SPEED);
    }

    // Update enemy image based on direction
    private void updateEnemyImage() {
        // Remove existing images
        this.removeAllImages();

        // Add the correct directional image
        if (facingRight) {
            currentImage = this.addImage(imageRight);
        } else {
            currentImage = this.addImage(imageLeft);
            // Apply horizontal flip transformation
            currentImage.flipHorizontal();
        }
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        left = position.x - RANGE;
        right = position.x + RANGE;
    }

    // Method to check if player is in range to shoot
    private boolean isPlayerInRange(Player player) {
        if (player == null) return false;

        Vec2 enemyPos = this.getPosition();
        Vec2 playerPos = player.getPosition();

        // Calculate distance to player
        float distance = enemyPos.sub(playerPos).length();

        // Check if player is within detection range
        if (distance <= DETECTION_RANGE) {
            // Check if player is on the same side as enemy is facing
            boolean playerOnRight = playerPos.x > enemyPos.x;
            return (playerOnRight && facingRight) || (!playerOnRight && !facingRight);
        }
        return false;
    }

    // Enemy shooting method
    public void shoot() {
        Vec2 bulletPosition;
        Vec2 velocity;

        if (facingRight) {
            bulletPosition = this.getPosition().add(new Vec2(1, 0));
            velocity = new Vec2(6, 0);
        } else {
            bulletPosition = this.getPosition().add(new Vec2(-1, 0));
            velocity = new Vec2(-6, 0);
        }

        // Create a different color/style bullet for enemy
        EnemyShoot bullet = new EnemyShoot(getWorld(), bulletPosition, velocity);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        // Movement logic
        if (getPosition().x > right) {
            facingRight = false;
            updateEnemyImage();
            startWalking(-SPEED);
        }
        if (getPosition().x < left) {
            facingRight = true;
            updateEnemyImage();
            startWalking(SPEED);
        }

        // Shooting logic
        shootCooldown--;
        if (shootCooldown <= 0) {
            // Try to find player
            Player player = null;
            if (getWorld() instanceof GameWorld) {
                player = ((GameWorld) getWorld()).getPlayer();
            }

            // If player is in range, shoot
            if (isPlayerInRange(player)) {
                shoot();
                shootCooldown = SHOOT_INTERVAL;
            }
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.loseLives();
        } else if (e.getOtherBody() instanceof Shoot) {
            // Enemy hit by a player bullet
            health--;
            if (health <= 0) {
                // Enemy dies
                this.destroy();
                e.getOtherBody().destroy(); // Destroy the bullet too

                // Chance to drop a collectible
                float random = (float) Math.random();
                if (random < 0.3f) { // 30% chance to drop a bullet
                    BulletPickup bulletPickup = new BulletPickup(getWorld());
                    bulletPickup.setPosition(this.getPosition());
                } else if (random < 0.5f) { // 20% chance to drop a coin
                    Pickup coin = new Pickup(getWorld());
                    coin.setPosition(this.getPosition());
                }
            } else {
                // Just destroy the bullet
                e.getOtherBody().destroy();
            }
        }
    }
}
