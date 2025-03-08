package game;

import city.cs.engine.*;
import city.cs.engine.Shape;

import java.awt.*;

public class Enemy extends GameObject {
    private static final Shape enemyShape = new CircleShape(0.5f);
    private static final BodyImage image = new BodyImage("data/enemy1.gif", 1f);

    public Enemy(World world) {
        super(world, enemyShape);
        addImage(image);
    }

    @Override
    public void handleCollision(GameObject other) {
        if (other instanceof Player1) {
            // Enemy collision logic with player
            ((Player1) other).handleCollision(this);
        }
    }

    public void draw(Graphics2D g) {
    }
}
