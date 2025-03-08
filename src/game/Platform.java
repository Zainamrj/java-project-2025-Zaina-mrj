package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Platform extends StaticBody {
    private static final BodyImage image = new BodyImage("data/platform.png", 1f);

    public Platform(World world, Shape shape) {
        super(world, shape);
        addImage(image);
    }
}



