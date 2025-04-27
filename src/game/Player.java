package game;

import city.cs.engine.*;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.jbox2d.common.Vec2;

/**
 * The Player class represents the player character in the game.
 * It extends {@link Walker} and implements {@link StepListener} to manage the player's movement, health, score,
 * power-ups, and interactions within the game world.
 * The player can jump, shoot, gain power-ups, and lose health. The class also handles the player's visual representation,
 * speed, and boosts.
 */

public class Player extends Walker implements StepListener {

    private static final Shape playerShape = new BoxShape(0.5f, 1.5f);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 3f);
    private static final BodyImage imageLeft = new BodyImage("data/player1.png", 3f);

    private final World world;
    private final HealthBar healthBar;

    private final float baseSpeed = 5f;
    private float currentSpeed = baseSpeed;

    private int score = 0;
    private int powerup = 0;
    private int bullets = 30;
    private int boost = 0;

    private final int maxHealth = 20;
    private int currentHealth = maxHealth;

    private boolean isJumping = false;
    private int lastJumpTime = 0;
    private int groundContactCount = 0;

    private boolean facingRight = true;
    private AttachedImage currentImage = null;

    private boolean doubleScoreActive = false;
    private Timer doubleScoreTimer;

    private boolean boostActive = false;
    private int boostTimer = 0;
    private AttachedImage sparkEffect = null;
    public float getSpeed() { return currentSpeed; }

    /**
     * Creates a new Player object.
     * Initializes the player's health bar, gravity, image, and other properties.
     * Adds a sensor to detect ground contact for jumping logic.
     *
     * @param world The game world where the player will exist.
     */
    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        this.healthBar = new HealthBar(world, this, true);
        healthBar.setAttachedTo(this);

        setGravityScale(1.2f);
        updatePlayerImage();
        world.addStepListener(this);

        Sensor sensor = new Sensor(this, playerShape);
        sensor.addSensorListener(new SensorListener() {
            @Override
            public void beginContact(SensorEvent e) {
                if (e.getContactBody() instanceof StaticBody) {
                    groundContactCount = 5;
                    isJumping = false;
                }
            }

            @Override
            public void endContact(SensorEvent e) {}
        });
    }


    /**
     * Returns the current speed of the player, considering any active boost.
     *
     * @return The player's current speed.
     */
    public float getMoveSpeed() {
        return boostActive ? baseSpeed * 10 : baseSpeed;
    }


    public boolean isBoostActive() {
        return boostActive;
    }

    public void activateBoost() {
        boostActive = true;
        boostTimer = 1200; // 20 seconds at 60 FPS
        currentSpeed = baseSpeed * 2; // apply speed increase
        addSparkEffect();
        System.out.println("Boost activated!");
    }



    public void activateDoubleScore() {
        doubleScoreActive = true;

        if (doubleScoreTimer != null) {
            doubleScoreTimer.stop();
        }

        doubleScoreTimer = new Timer(10000, e -> {
            doubleScoreActive = false;
            System.out.println("Double Score deactivated.");
        });
        doubleScoreTimer.setRepeats(false);
        doubleScoreTimer.start();

        System.out.println("Double Score activated!");
    }

    public boolean isDoubleScoreActive() {
        return doubleScoreActive;
    }

    private void updatePlayerImage() {
        removeAllImages();
        currentImage = addImage(facingRight ? imageRight : imageLeft);
        if (!facingRight) currentImage.flipHorizontal();
    }

    private void addSparkEffect() {
        if (sparkEffect != null) return;
        sparkEffect = addImage(new BodyImage("data/spark.png", 1f));
        sparkEffect.setOffset(new Vec2(0, 3f));
    }


    private void removeSparkEffect() {
        if (sparkEffect != null) {
            removeAttachedImage(sparkEffect);
            sparkEffect = null;
        }
    }

    public void jump(float force) {
        if (canJump()) {
            Vec2 vel = getLinearVelocity();
            setLinearVelocity(new Vec2(vel.x, 10));
            applyImpulse(new Vec2(0, force));
            isJumping = true;
            lastJumpTime = 30;
        }
    }

    public boolean canJump() {
        return groundContactCount > 0 && lastJumpTime <= 0;
    }

    public void shoot() {
        if (bullets > 0) {
            Vec2 position = getPosition().add(new Vec2(facingRight ? 1 : -1, 0));
            Vec2 velocity = new Vec2(facingRight ? 10 : -10, 0);
            new Shoot(world, position, velocity);
            bullets--;
        }
    }

    public void loseHealth() {
        currentHealth--;
        healthBar.setHealth(currentHealth);
        if (currentHealth <= 0) eliminate();
    }

    public void takeDamage(int amount) {
        currentHealth -= amount;
        currentHealth = Math.max(currentHealth, 0);
        healthBar.setHealth(currentHealth);
        if (currentHealth <= 0 && world instanceof Gamelevel) {
            ((Gamelevel) world).setGameOver(true);
            eliminate();
        }
    }

    public void eliminate() {
        healthBar.destroy();
        removeAllImages();
        super.destroy();
    }

    public void flipHorizontal(boolean right) {
        if (right != facingRight) {
            facingRight = right;
            updatePlayerImage();
            if (boostActive) {
                removeSparkEffect(); // remove old one (with wrong orientation)
                addSparkEffect();    // re-add new one above everything
            }
        }
    }



    /**
     * Updates the player's state before each step in the game, such as handling jump logic and boost expiration.
     *
     * @param e The step event.
     */
    @Override
    public void preStep(StepEvent e) {
        if (lastJumpTime > 0) lastJumpTime--;

        Vec2 vel = getLinearVelocity();

        if (Math.abs(vel.y) < 0.1f) {
            groundContactCount = 2;
            isJumping = false;
        } else if (groundContactCount > 0) {
            groundContactCount--;
        }

        if (boostActive) {
            boostTimer--;
            if (boostTimer <= 0) {
                boostActive = false;
                currentSpeed = baseSpeed;
                removeSparkEffect();
                System.out.println("Boost expired.");
            }
        }




        if (getPosition().y < -15) {
            loseHealth();
            setPosition(new Vec2(3, -9));
            setLinearVelocity(new Vec2(0, 0));
        }

        if (vel.y < -15) setLinearVelocity(new Vec2(vel.x, -15));
        if (Math.abs(vel.x) > 15) setLinearVelocity(new Vec2(Math.signum(vel.x) * 15, vel.y));
    }

    @Override
    public void postStep(StepEvent e) {}

    // --- Getters / Setters ---
    public int getScore() { return score; }
    public int getBoost() { return boostTimer; }
    public int getBullets() { return bullets; }
    public int getHealth() { return currentHealth; }
    public int getMaxHealth() { return maxHealth; }
    public boolean isAlive() { return currentHealth > 0; }
    public HealthBar getHealthBar() { return healthBar; }

    public void addScore(int points) {
        score += doubleScoreActive ? points * 2 : points;
        if (world instanceof Gamelevel) ((Gamelevel) world).checkWinCondition();
    }

    public void addBoost() {
        boost++;
        activateBoost();
    }

    public void addBullet() { bullets++; }

    public void addHealth() {
        currentHealth = Math.min(currentHealth + 1, maxHealth);
        healthBar.setHealth(currentHealth);
    }

    public int addPowerup() { return ++powerup; }

    public boolean isFacingRight() { return facingRight; }

}
