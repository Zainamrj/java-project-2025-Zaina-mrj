package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Platform extends StaticBody {
    private static final BodyImage image = new BodyImage("data/platform.png", 1f);
    private static final float CELL_SIZE = GameWorld.CELL_SIZE;

    public Platform(World world, Shape shape) {
        super(world, shape);
        addImage(image);
    }

    public Platform(GameWorld world, int x, int y) {
        super(world, new BoxShape(CELL_SIZE / 2, CELL_SIZE / 2));
        setPosition(new Vec2(
                x * CELL_SIZE - (GameWorld.SCREEN_WIDTH / 2) + CELL_SIZE / 2,
                (GameWorld.SCREEN_HEIGHT / 2) - y * CELL_SIZE - CELL_SIZE / 2
        ));
        addImage(image);
    }
}


