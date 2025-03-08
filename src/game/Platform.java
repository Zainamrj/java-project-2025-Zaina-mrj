package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Platform extends StaticBody {

    private static final Shape platformShape = new BoxShape(4, 0.5f); // Adjust size as needed

    public Platform(World world, float x, float y) {
        super(world, platformShape);
        setPosition(new Vec2(x, y));
        addImage(new BodyImage("data/platform.png", 1f)); // Replace with your image
    }
}
