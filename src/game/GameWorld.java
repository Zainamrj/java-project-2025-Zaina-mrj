package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;
import city.cs.engine.World;

import java.awt.*;
import java.util.List;


public class GameWorld extends World {
    private Player1 player1;
    private Maze maze;

    public static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int SCREEN_WIDTH = (int) SCREEN_SIZE.getWidth();
    public static final int SCREEN_HEIGHT = (int) SCREEN_SIZE.getHeight();
    public static final int GRID_WIDTH = 25;
    public static final int GRID_HEIGHT = 20;
    public static final float CELL_SIZE = SCREEN_WIDTH / GRID_WIDTH;

    public GameWorld() {
        super();
        this.setGravity(10);

        World world = new World();

        // make the ground
        Shape shape = new BoxShape(24.5f, 1f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -18.7f));

        // make the character
        player1 = new Player1(this);
        player1.setPosition(new Vec2(0, 0));
        this.getDynamicBodies();

        maze = new Maze(this); // Initialize maze
        maze.createMaze();  // call the create maze to display
        this.getDynamicBodies();

    }
    // In GameWorld.java
    public Player1 getPlayer1() {
        return player1;
    }


}
