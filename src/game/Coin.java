package game;

import city.cs.engine.*;

/**
 * A simple collectible coin that adds score to the player on collision.
 */
public class Coin extends DynamicBody implements CollisionListener {

    private static final Shape COIN_SHAPE = new CircleShape(0.3f);

    public Coin(World world) {
        super(world, COIN_SHAPE);

        addImage(new BodyImage("data/moneybag.png", 0.6f));
        addCollisionListener(this);

        // Optional: Make it float or rotate, or give it low gravity
        setGravityScale(0.2f);
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addScore(10); // Add 10 points (adjust as needed)
            destroy();
        }
    }
}

