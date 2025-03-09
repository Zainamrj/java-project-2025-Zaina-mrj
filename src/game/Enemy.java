package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener, CollisionListener {

    private static final BodyImage profImage = new BodyImage("data/enemy.png", 2f);
    private static final Shape profShape = new BoxShape(1, 2);
    private final int SPEED = 3;

    private float left, right;
    private final int RANGE = 5; // Increased from 2 to 5 to make enemy walk farther
    private int health = 2; // Enemy health

    public Enemy(World world) {
        super(world, profShape);
        addImage(profImage);
        world.addStepListener(this);
        this.addCollisionListener(this);
        startWalking(SPEED);
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        left = position.x - RANGE;
        right = position.x + RANGE;
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (getPosition().x > right) {
            startWalking(-SPEED);
        }
        if (getPosition().x < left) {
            startWalking(SPEED);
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
            // Enemy hit by a bullet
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