package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker implements StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1.png", 2f);


    private float baseSpeed = 5;
    private float money=0;
    private float currentSpeed = baseSpeed;
    private static int score = 0;
    private static int lives = 3;
    private boolean isJumping = false;
    private int jumpCooldown = 0;
    private boolean levelCompleted = false;
    private int boost = 0;
    private boolean boostActive = false;
    private int boostDuration = 0;
    private int bullets = 5;
    private boolean facingRight = true;
    private int powerups =0;




    private World world;


    public Player(World world) {
        super(world, playerShape);
        this.world = world;
        world.addStepListener(this);

        for (Fixture fixture : this.getFixtureList()) {
            fixture.setDensity(1.5f);
        }

        this.setGravityScale(1.2f);
        updatePlayerImage();
    }



    private void updatePlayerImage() {
    }

    public void jump(float force) {
        if (canJump()) {
            Vec2 vel = this.getLinearVelocity();
            if (vel.y <= 0) {
                this.setLinearVelocity(new Vec2(vel.x, 0));
                this.applyImpulse(new Vec2(0, force));
                isJumping = true;
                jumpCooldown = 30;
            }
        }
    }

    public boolean canJump() {
        return jumpCooldown <= 0;
    }
    

    public void addboost() {
        boost++;
    }

    public void activateBoost() {
        if (boost > 0) {
            boost--;
            boostActive = true;
            boostDuration = 300;
            currentSpeed = baseSpeed * 1.5f;
        }
    }

    public void addBullets() {
        bullets++;
    }

    public int getBullets() {
        return bullets;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (jumpCooldown > 0) jumpCooldown--;

        if (this.getPosition().y < -15) {
            loseLives();
            this.setPosition(new Vec2(3, -9f));
            this.setLinearVelocity(new Vec2(0, 0));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }

    public void addMoney() {
        money++;
    }

    public int getMoney() {
        return (int) money;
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


    public void addPowerups() {
        powerups++;
    }





    public void flipImage(boolean flipped){
        this.removeAllImages();
        if (flipped) {this.addImage(imageRight).flipHorizontal();}
        else {this.addImage(imageRight);}
    }



    public int addScore(int i) {
        return score++;
    }


        public void shoot() {
            Vec2 BulletPosition = this.getPosition().add(new Vec2(1, 0));
            Vec2 velocity = new Vec2(6, 0);

            Bullet b = new Bullet(world, BulletPosition, velocity);
        }


    public int getScore() {
        return score;
    }

    public int getBoost() {
        return boost;
    }

    public float getSpeed() {
        return baseSpeed;
    }


}



