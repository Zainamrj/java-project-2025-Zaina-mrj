package game;

import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import city.cs.engine.World;

import java.awt.*;

public class PlatformBody extends StaticBody {

    public static Color  PLATFORM_COLOR = new Color(102, 51, 0);
    public PlatformBody(World w, Shape s) {
        super(w, s);
        this.setFillColor(PLATFORM_COLOR);
    }
}
