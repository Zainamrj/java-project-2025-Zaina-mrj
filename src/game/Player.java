package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker implements StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/player1.png", 2f);

    private float baseSpeed = 5;
    private float currentSpeed = baseSpeed;
    private int score = 0;
    private boolean isJumping = false;
    private int lastJumpTime = 0;
    private int groundContactCount = 0;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 15;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private AttachedImage sparkEffect = null;

    private int powerups = 0;
    private int maxHealth = 10;
    private int currentHealth = 10;
    private HealthBar healthBar;

    private World world;

    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        this.healthBar = new HealthBar(maxHealth);
        this.setGravityScale(1.2f);
        updatePlayerImage();
        world.addStepListener(this);

        // Sensor for ground detection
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

    private void updatePlayerImage() {
        this.removeAllImages();
        currentImage = this.addImage(facingRight ? imageRight : imageLeft);
        if (!facingRight) currentImage.flipHorizontal();

        if (boostActive) addSparkEffect();
    }


    public void eliminate() {
        if (getWorld() != null) {
            removeAllImages();
            super.destroy();  // Call parent method, not this one
            System.out.println("Enemy removed from world");
        }
    }

    private void addSparkEffect() {
        if (sparkEffect != null) this.removeAttachedImage(sparkEffect);
        sparkEffect = this.addImage(new BodyImage("data/spark.jpg", 1f));
        sparkEffect.setOffset(new Vec2(0, 1.5f));
    }

    // Improved jump method with ground checking
    public void jump(float force) {
        if (canJump()) {
            Vec2 vel = this.getLinearVelocity();
            // Cancel any vertical velocity before applying jump force
            this.setLinearVelocity(new Vec2(vel.x, 10));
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


    public void addScore(int points) {
        score += points;
        if (world instanceof Gamelevel) ((Gamelevel) world).checkWinCondition();
    }

    public int getScore() { return score; }
    public int getBoost() { return boost; }
    public int getBullets() { return bullets; }
    public int getHealth() { return currentHealth; }
    public HealthBar getHealthBar() { return healthBar; }

    public void addBoost() { boost++; }
    public void addBullet() { bullets++; }
    public void addHealth() {
        currentHealth = Math.min(currentHealth + 1, maxHealth);
        healthBar.setHealth(currentHealth);}
    public void addPowerup() { powerups++; }

    public void loseHealth() {
        currentHealth--;
        if (currentHealth <= 0 && world instanceof Gamelevel) {
            ((Gamelevel) world).setGameOver(true);
        }
    }

    public void activateBoost() {
        if (boost > 0) {
            boost--;
            boostActive = true;
            boostDuration = 300;
            currentSpeed = baseSpeed * 1.5f;
            addSparkEffect();
        }
    }

    public void shoot() {
        if (bullets > 0) {
            Vec2 position = this.getPosition().add(new Vec2(facingRight ? 1 : -1, 0));
            Vec2 velocity = new Vec2(facingRight ? 10 : -10, 0);
            new Shoot(world, position, velocity);
            bullets--;
        }
    }

    public void takeDamage(int amount) {
        currentHealth -= amount;
        if (currentHealth <= 0) {
            currentHealth = 0;
            if (world instanceof Gamelevel) ((Gamelevel) world).setGameOver(true);
        }
        healthBar.setHealth(currentHealth);
    }

    public void flipHorizontal(boolean right) {
        if (right != facingRight) {
            facingRight = right;
            updatePlayerImage();
        }
    }

    public boolean isFacingRight() { return facingRight; }
    public float getSpeed() { return currentSpeed; }

    @Override
    public void preStep(StepEvent e) {
        if (lastJumpTime > 0) lastJumpTime--;
        Vec2 vel = this.getLinearVelocity();
        if (Math.abs(vel.y) < 0.1f) {
            groundContactCount = 2;
            isJumping = false;
        } else if (groundContactCount > 0) {
            groundContactCount--;
        }

        if (boostActive) {
            boostDuration--;
            if (boostDuration <= 0) {
                boostActive = false;
                currentSpeed = baseSpeed;
                if (sparkEffect != null) {
                    this.removeAttachedImage(sparkEffect);
                    sparkEffect = null;
                }
            }
        }

        if (this.getPosition().y < -15) {
            loseHealth();
            this.setPosition(new Vec2(3, -9));
            this.setLinearVelocity(new Vec2(0, 0));
        }

        if (vel.y < -15) this.setLinearVelocity(new Vec2(vel.x, -15));
        if (Math.abs(vel.x) > 15) this.setLinearVelocity(new Vec2(Math.signum(vel.x) * 15, vel.y));
    }

    @Override
    public void postStep(StepEvent e) {}
}
