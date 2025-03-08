package game;

import city.cs.engine.*;

public class Collectible extends GameObject {
    private static final Shape collectibleShape = new CircleShape(0.3f);
    private static final BodyImage image = new BodyImage("data/collectible1.gif", 0.6f);

    public Collectible(World world) {
        super(world, collectibleShape);
        addImage(image);
    }

    @Override
    public void handleCollision(GameObject other) {
        if (other instanceof Player1) {
            // Collectible collision logic with player
            ((Player1) other).handleCollision(this);
        }
    }
}
   