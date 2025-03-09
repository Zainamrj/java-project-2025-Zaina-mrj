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
    private int jumpindex = 0;
    private boolean levelCompleted = false;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 5; // Initial bullet count
    private AttachedImage sparkEffect = null;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private int money = 0;
    private int powerups = 0;

    private World world;
    private int fc, ic;

    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        world.addStepListener(this);
        // Initial image facing right
        updatePlayerImage();
    }

    // Jump method that was missing in the original code
    public void jump(float force) {
        if (!isJumping) {
            this.applyImpulse(new Vec2(0, force));
            isJumping = true;
            jumpindex = 0;
            System.out.println("Player jumped with force: " + force);
        }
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
        sparkEffect = this.addImage(new BodyImage("data/spark.gif", 1f));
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
        // Activate boost immediately
        activateBoost();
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

    public void addMoney() {
        money++;
    }

    public int getMoney() {
        return money;
    }


    public int getPowerups() {
        return powerups;
    }

    public void addPowerups() {
        powerups++;
    }


    public void shoot() {
        if (bullets > 0) {
            Vec2 bulletPosition;
            Vec2 velocity;

            if (facingRight) {
                bulletPosition = this.getPosition().add(new Vec2(1, 0));
                velocity = new Vec2(6, 0);
            } else {
                bulletPosition = this.getPosition().add(new Vec2(-1, 0));
                velocity = new Vec2(-6, 0);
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
        fc++;
        if (this.getLinearVelocity().y != 0) {
            isJumping = true;
            jumpindex = 0;
        } else {
            isJumping = false;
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
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }
}