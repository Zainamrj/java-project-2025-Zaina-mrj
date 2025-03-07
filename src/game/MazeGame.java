package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class MazeGame extends World {
    private Player player;
    private int hearts = 3;

    public MazeGame() {
        // Create the ground (maze walls)
        Shape groundShape = new BoxShape(10, 0.5f);
        StaticBody ground = new StaticBody(this, groundShape);
        ground.setPosition(new Vec2(0, -10));

        // Create player with initial position
        player = new Player(this, new Vec2(0, 0));

        // Add collectibles
        new Collectible(this, new Vec2(5, 5));
        new Collectible(this, new Vec2(-5, 5));

        // Add ghosts (assuming class name is `Ghost`, not `Ghosts`)
        // new Ghost(this, new Vec2(10, 0));
       // new Ghost(this, new Vec2(5, 0));
    }

    public Player getPlayer() {
        return player;
    }
}





