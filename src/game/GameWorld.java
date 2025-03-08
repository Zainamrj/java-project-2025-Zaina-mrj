package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {
    private static final int GRID_WIDTH = 20;
    private static final int GRID_HEIGHT = 16;
    private static final float CELL_SIZE = 2f;

    public static int getGridWidth() {
        return GRID_WIDTH;
    }

    public static int getGridHeight() {
        return GRID_HEIGHT;
    }

    public static float getCellSize() {
        return CELL_SIZE;
    }

    public GameWorld() {
        super();

        // Create the ground
        Shape groundShape = new BoxShape(GRID_WIDTH * CELL_SIZE / 2, CELL_SIZE / 2);
        StaticBody ground = new StaticBody(this, groundShape);
        ground.setPosition(new Vec2(0, -GRID_HEIGHT * CELL_SIZE / 2));

        // Create the player
        player = new Player1(this);
        player.setPosition(new Vec2(CELL_SIZE, -GRID_HEIGHT * CELL_SIZE / 2 + CELL_SIZE));

        // Create maze walls and platforms
        createMaze();

    }

    private void createMaze() {
        // Example maze layout (1 represents a wall/platform, 0 represents empty space)
        int[][] mazeLayout = {
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
                {1,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,1},
                {1,0,1,1,1,0,1,0,1,1,1,1,1,1,1,0,1,1,0,1},
                {1,0,1,0,0,0,1,0,0,0,0,0,0,0,1,0,0,1,0,1},
                {1,0,1,0,1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1},
                {1,0,1,0,0,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1},
                {1,0,1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1,0,1},
                {1,0,0,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1},
                {1,1,1,1,1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1},
                {1,0,0,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1,0,1},
                {1,0,1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,0,1},
                {1,0,0,0,0,0,1,0,0,1,0,1,0,1,0,1,0,0,0,1},
                {1,1,1,1,1,0,1,1,0,1,0,1,0,1,0,1,1,1,0,1},
                {1,0,0,0,0,0,0,1,0,1,0,0,0,1,0,0,0,0,0,1},
                {1,0,1,1,1,1,0,1,0,1,1,1,1,1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
        };

        for (int y = 0; y < GRID_HEIGHT; y++) {
            for (int x = 0; x < GRID_WIDTH; x++) {
                if (mazeLayout[y][x] == 1) {
                    createPlatform(x, y);
                }
            }
        }
    }

    private void createPlatform(int x, int y) {
        Shape shape = new BoxShape(CELL_SIZE / 2, CELL_SIZE / 2);
        StaticBody platform = new StaticBody(this, shape);
        platform.setPosition(new Vec2(
                x * CELL_SIZE - (GRID_WIDTH * CELL_SIZE / 2) + CELL_SIZE / 2,
                (GRID_HEIGHT / 2 - y) * CELL_SIZE - CELL_SIZE / 2
        ));
        platform.addImage(new BodyImage("data/platform.png", CELL_SIZE));
    }

    public Player1 getPlayer() {
        return player;
    }
}
