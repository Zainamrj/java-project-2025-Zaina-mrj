package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Platform extends StaticBody {

    private static final float WIDTH = 0.5f;
    private static final float HEIGHT = 0.5f;
    private static final Shape SHAPE = new BoxShape(WIDTH, HEIGHT);

    public Platform(World world, Vec2 position) {
        super(world, SHAPE);
        setPosition(position);
    }


}
