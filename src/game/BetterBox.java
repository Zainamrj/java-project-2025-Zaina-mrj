package game;

import city.cs.engine.*;

public class BetterBox extends BoxShape {
    private int width;
    private int height;
    public BetterBox(World world, int halfWidth, int halfHeight) {
        super(halfWidth, halfHeight);
        width = 2*halfWidth;
        height = 2*halfHeight;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
}
}