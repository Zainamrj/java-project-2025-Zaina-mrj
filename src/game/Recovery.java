package game;

import city.cs.engine.*;

/**
 * A pickup item that restores player health when collected.
 * This class extends the {@link Pickup} class and represents a health recovery item
 * (e.g., a heart) that disappears upon collision with the player.
 *
 * @author YourName
 * @version 1.0
 */

public class Recovery extends Pickup{

    /**
     * Constructs a health recovery pickup in the specified game world.
     * The pickup is initialized with a heart image (1 unit in size).
     *
     * @param world the game world where this pickup will be placed
     */
    public Recovery(World world) {
        super(world);
        addImage(new BodyImage("data/heart.png", 1));
    }

    /**
     * Handles collision events with other bodies.
     * If the colliding body is a {@link Player}, it increases the player's health
     * and destroys this pickup object.
     *
     * @param e the collision event containing details about the collision
     */
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addHealth();
            this.destroy();

        }
    }

}