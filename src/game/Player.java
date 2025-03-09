package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends Walker implements StepListener {
    private static final Shape playerShape = new BoxShape(0.5f, 1); // Example: Reduced width and height
    private static final BodyImage image = new BodyImage("data/player1.png", 2f); // Example: Reduced scaling

    private float speed = 5;
    private static int Coins = 0;
    private static int lives = 3;
    private boolean isJumping = false;
    private int jumpindex = 0;
    private boolean levelCompleted = false;
    private int boost =0;

    public Player(World world) {
        super(world);
    }


    public void addCoins() {
        Coins++;
    }

    public int getCoins() {
        return Coins;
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
    public int getBoost() {
        return boost;
    }

    public void addboost() {
        boost++;
    }

    private static final Shape studentShape = new PolygonShape(-0.87f, 0.9f, -1.03f, -1.47f, 0.47f, -1.51f, 0.38f, 0.9f, 0.38f, 0.9f);

    private World world;


    private int fc, ic;




    public float getSpeed() {
        return speed;
    }


    public void shoot() {
        Vec2 BulletPosition = this.getPosition().add(new Vec2(1, 0));
        Vec2 velocity = new Vec2(6, 0);

        Shoot b = new Shoot(world, BulletPosition, velocity);
    }


    @Override
    public void preStep(StepEvent stepEvent) {
        fc++;
        if (this.getLinearVelocity().y != 0) {
            isJumping = true;
            jumpindex = 0;
        }



        }

    @Override
    public void postStep(StepEvent stepEvent) {

    }

}




