package game;

import city.cs.engine.*;

/**
 * Represents a Lives pickup item in the Forest Escape game.
 *
 * <p>Lives pickups are collectible hearts that increase the player's health
 * when collected. They extend the behavior of {@link Boost} to inherit
 * general pickup properties but provide a specific effect when collected.</p>
 *
 * <p>Visually represented by a heart icon.</p>
 *
 * @author
 */

public class Lives extends Boost {

    /**
     * Constructs a new Lives pickup in the specified world.
     *
     * @param world the World to add the Lives pickup into
     */
    public Lives(World world) {
        super(world);
        addImage(new BodyImage("data/heart.png", 1));
    }


    /**
     * Defines the behavior when the player collides with the Lives pickup.
     * <p>Increases the player's health and destroys the pickup after collection.</p>
     *
     * @param e the CollisionEvent representing the collision details
     */
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addHealth();
            this.destroy();

        }
    }
}
