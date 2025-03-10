package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker implements StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/player1.png", 2f);

    private float baseSpeed = 5;
    private float currentSpeed = baseSpeed;
    private static int score = 0;
    private static int lives = 3;
    private boolean isJumping = false;
    private int jumpCooldown = 0;
    private boolean levelCompleted = false;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 5; // Initial bullet count
    private AttachedImage sparkEffect = null;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private int powerups = 0;
    private int jumps =0;

    // Ground contact tracking for better jump control
    private int groundContactCount = 0;
    // Check time since last jump to prevent rapid jumps
    private int lastJumpTime = 0;

    private World world;

    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        world.addStepListener(this);

        // Modify physics properties for smoother movement
        for (Fixture fixture : this.getFixtureList()) {
            fixture.setDensity(0.2f);       // Lower friction for smoother sliding
            fixture.setDensity(0.0f);    // No bounce
            fixture.setDensity(1.5f);        // More mass for stability
        }

        // Apply the updated density
        this.setGravityScale(1.2f);

        // Initial image facing right
        updatePlayerImage();

        // Add this sensor-based ground detection
        // This will check bodies directly below player to improve jump detection
        SensorListener groundSensor = new SensorListener() {
            @Override
            public void beginContact(SensorEvent event) {
                // Only count static bodies as ground
                if (event.getContactBody() instanceof StaticBody) {
                    groundContactCount = 5; // Buffer for a few frames
                    isJumping = false;
                    jumps = 0;
                    System.out.println("ON GROUND");
                }
            }

            @Override
            public void endContact(SensorEvent event) {
                // Contact handling in preStep is enough
            }
        };
        Sensor sensor = new Sensor(this,playerShape);
        sensor.addSensorListener(groundSensor);
    }

    // Improved jump method with ground checking
    public void jump(float force) {
        if (canJump()) {
            Vec2 vel = this.getLinearVelocity();
            // Cancel any vertical velocity before applying jump force
            this.setLinearVelocity(new Vec2(vel.x, 0));
            this.applyImpulse(new Vec2(0, force));
            isJumping = true;
            lastJumpTime = 30; // Set cooldown
            System.out.println("Player jumped with force: " + force);
        }
    }

    // Better jump detection
    public boolean canJump() {
        return groundContactCount > 0 && lastJumpTime <= 0;
    }

    // Improved method to update player image based on direction
    private void updatePlayerImage() {
        // Remove existing images
        this.removeAllImages();

        // Add the correct directional image
        if (facingRight) {
            currentImage = this.addImage(imageRight);
        } else {
            // For left-facing, we'll use the same image but flip it horizontally
            currentImage = this.addImage(imageLeft);
            // Apply horizontal flip transformation
            currentImage.flipHorizontal();
        }

        // Re-add spark effect if active
        if (boostActive) {
            addSparkEffect();
        }
    }

    private void addSparkEffect() {
        // Remove previous spark effect if exists
        if (sparkEffect != null) {
            this.removeAttachedImage(sparkEffect);
        }

        // Add spark effect above player
        sparkEffect = this.addImage(new BodyImage("data/spark.jpg", 1f));
        // Position the spark above the player
        sparkEffect.setOffset(new Vec2(0, 1.5f));
    }

    public void addScore(int points) {
        score += points;
        // Check if player has enough score to win
        if (world instanceof GameWorld) {
            ((GameWorld)world).checkWinCondition();
        }
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public void addLives() {
        lives++;
    }

    public void loseLives() {
        lives--;
        if (lives <= 0) {
            ((GameWorld)world).setGameOver(true);
        }
    }

    public int getBoost() {
        return boost;
    }

    public void addboost() {
        boost++;
    }

    public void activateBoost() {
        if (boost > 0) {
            boost--;
            boostActive = true;
            boostDuration = 300; // Duration in steps (approximately 5 seconds)
            currentSpeed = baseSpeed * 1.5f; // 50% speed increase

            // Add spark effect
            addSparkEffect();
        }
    }

    public void addBullet() {
        bullets++;
    }

    public int getBullets() {
        return bullets;
    }

    public void shoot() {
        if (bullets > 0) {
            Vec2 bulletPosition;
            Vec2 velocity;

            if (facingRight) {
                bulletPosition = this.getPosition().add(new Vec2(1, 0));
                velocity = new Vec2(10, 0); // Faster bullets
            } else {
                bulletPosition = this.getPosition().add(new Vec2(-1, 0));
                velocity = new Vec2(-10, 0); // Faster bullets
            }

            Shoot b = new Shoot(world, bulletPosition, velocity);
            bullets--;
        }
    }

    // Improved flip horizontal method
    public void flipHorizontal(boolean right) {
        if (right != facingRight) {
            facingRight = right;
            updatePlayerImage();
        }
    }

    public boolean isFacingRight() {
        return facingRight;
    }

    public float getSpeed() {
        return currentSpeed;
    }



    @Override
    public void preStep(StepEvent stepEvent) {
        // Decrement jump cooldown
        if (lastJumpTime > 0) {
            lastJumpTime--;
        }

        // Check ground contact by looking at vertical velocity
        Vec2 vel = this.getLinearVelocity();
        if (Math.abs(vel.y) < 0.1f) {
            // We're probably on ground
            groundContactCount = 2; // Give a couple frames buffer
            isJumping = false;
        } else if (groundContactCount > 0) {
            groundContactCount--;
        }

        // Handle boost duration
        if (boostActive) {
            boostDuration--;
            if (boostDuration <= 0) {
                boostActive = false;
                currentSpeed = baseSpeed; // Return to normal speed

                // Remove spark effect
                if (sparkEffect != null) {
                    this.removeAttachedImage(sparkEffect);
                    sparkEffect = null;
                }
            }
        }

        // Check if player has fallen off the map
        if (this.getPosition().y < -15) {
            loseLives();
            // Reset position to avoid falling forever
            this.setPosition(new Vec2(3, -9f));
            // Reset velocity when respawning
            this.setLinearVelocity(new Vec2(0, 0));
        }

        // Limit maximum downward velocity to prevent too fast falling
        if (vel.y < -15) {
            this.setLinearVelocity(new Vec2(vel.x, -15));
        }

        // Limit maximum horizontal velocity for stability
        if (Math.abs(vel.x) > 15) {
            float clampedX = Math.signum(vel.x) * 15;
            this.setLinearVelocity(new Vec2(clampedX, vel.y));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }

    public int addPowerups() {
        return powerups++;
    }
}