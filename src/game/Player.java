package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;


public class Player extends Walker implements  StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/player1.png", 2f);

    private float baseSpeed = 5;
    private float currentSpeed = baseSpeed;
    private int score = 0;
    private int lives = 4;
    private boolean isJumping = false;
    private int lastJumpTime = 0;
    private int groundContactCount = 0;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 20;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private AttachedImage sparkEffect = null;
    private static final int SPEED = 3;

    private int powerups = 0;
    private int maxHealth = 4;
    private int currentHealth = 4;
    private HealthBar healthBar;

    private World world;

    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        this.currentHealth = maxHealth;
        this.healthBar = new HealthBar(maxHealth);
        world.addStepListener(this);
        updatePlayerImage();
        startWalking(SPEED);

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

    private void addSparkEffect() {
        if (sparkEffect != null) this.removeAttachedImage(sparkEffect);
        sparkEffect = this.addImage(new BodyImage("data/spark.jpg", 1f));
        sparkEffect.setOffset(new Vec2(0, 1.5f));
    }

    public void jump(float force) {
        if (canJump()) {
            this.setLinearVelocity(new Vec2(this.getLinearVelocity().x, 10));
            this.applyImpulse(new Vec2(10, force));
            isJumping = true;
            lastJumpTime = 30;
        }
    }

    public boolean canJump() {
        return groundContactCount > 0 && lastJumpTime <= 0;
    }

    public void addScore(int points) {
        score += points;
        if (world instanceof GameWorld) ((GameWorld) world).checkWinCondition();
    }

    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getBoost() { return boost; }
    public int getBullets() { return bullets; }
    public int getHealth() { return currentHealth; }
    public HealthBar getHealthBar() { return healthBar; }

    public void addBoost() { boost++; }
    public void addBullet() { bullets++; }
    public void addLives() { lives++; }
    public void addPowerup() { powerups++; }

    public void loseLives() {
        lives--;
        if (lives <= 0 && world instanceof GameWorld) {
            ((GameWorld) world).setGameOver(true);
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
        currentHealth = Math.max(0, currentHealth - amount);
        healthBar.setHealth(currentHealth);
        if (currentHealth <= 0)
            destroyPlayer();
    }

    private void destroyPlayer() {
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
            loseLives();
            this.setPosition(new Vec2(3, -9));
            this.setLinearVelocity(new Vec2(0, 0));
        }

        if (vel.y < -15) this.setLinearVelocity(new Vec2(vel.x, -15));
        if (Math.abs(vel.x) > 15) this.setLinearVelocity(new Vec2(Math.signum(vel.x) * 15, vel.y));
    }

    @Override
    public void postStep(StepEvent e) {}

}
