package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class Platform extends StaticBody {

    private static final Shape SHAPE = new BoxShape(0.7f, 0.5f);

    public Platform(Gamelevel level, Vec2 position, Vec2 size) {
        super(level, new BoxShape(size.x, size.y));
        setPosition(position);

        setFillColor(PlatformBody.PLATFORM_COLOR);
    }
}
