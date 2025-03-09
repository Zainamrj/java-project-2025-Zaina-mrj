package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker implements StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/player1.png", 2f);

    private final float baseSpeed = 5;
    private float currentSpeed = baseSpeed;
    private int score = 0;
    private static int lives = 3;
    private boolean isJumping = false;
    private boolean facingRight = true;
    private boolean onGround = false;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 5;
    private int money = 0;
    private int powerups = 0;


    private final World world;

    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        world.addStepListener(this);
        updatePlayerImage();
    }

    public void jump(float force) {
        if (onGround) {
            Vec2 velocity = this.getLinearVelocity();
            this.setLinearVelocity(new Vec2(velocity.x, 0)); // Keep movement
            this.applyImpulse(new Vec2(0, force * 1.5f)); // Jump higher
            isJumping = true;
            onGround = false;
        }
    }

    private void updatePlayerImage() {
        this.removeAllImages();
        this.addImage(facingRight ? imageRight : imageLeft);
    }

    public void moveLeft() {
        this.startWalking(-currentSpeed);
        facingRight = false;
        updatePlayerImage();
    }

    public void moveRight() {
        this.startWalking(currentSpeed);
        facingRight = true;
        updatePlayerImage();
    }

    public void stopMoving() {
        this.setLinearVelocity(new Vec2(0, getLinearVelocity().y));
    }

    public void activateBoost() {
        if (boost > 0) {
            boost--;
            boostActive = true;
            boostDuration = 300;
            currentSpeed = baseSpeed * 1.5f;
        }
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (boostActive) {
            boostDuration--;
            if (boostDuration <= 0) {
                boostActive = false;
                currentSpeed = baseSpeed;
            }
        }

        if (this.getPosition().y < -15) {
            lives--;
            this.setPosition(new Vec2(3, -9f));
        }

        onGround = Math.abs(this.getLinearVelocity().y) < 0.1f;
    }

    @Override
    public void postStep(StepEvent stepEvent) {}

    public void shoot() {
        Vec2 BulletPosition = this.getPosition().add(new Vec2(1, 0));
        Vec2 velocity = new Vec2(6, 0);

        Shoot b = new Shoot(world, BulletPosition, velocity);
    }

    public int addboost() {
        return boost++;
    }

    public void addBerries() {
        money++;
    }

    public int getBerries() {
        return money;
    }

    public int getLives() {
        return lives;
    }

    public void addLives() {
        lives++;
    }

    public void loseLives() {
        lives--;
    }
    public int getPowerups() {
        return powerups;
    }

    public int addScore(int i) {
        return score++;
    }

    public int addBullets() {
        return bullets++;
    }


    public int addPowerups() {
        return powerups++;
    }

    public int getScore() {
        return score;
    }

    public int getBoost() {
        return boost;
    }

    public int getBullets() {
        return bullets;
    }


    public boolean isLevelCompleted() {
        return true;
    }
}
