package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.*;
import java.util.TimerTask;

public class Platform extends StaticBody {

    private static final float WIDTH = 2.5f;  // Half of 5 (target cell width)
    private static final float HEIGHT = 2.0f; // Half of 4 (target cell height)
    private static final Shape SHAPE = new BoxShape(WIDTH, HEIGHT);
    private Timer timer;

    public Platform(World world, Vec2 position, int width) {
        super(world, new BoxShape(width, 0.5f));
        setPosition(position);
        // Optional image
    }
}
