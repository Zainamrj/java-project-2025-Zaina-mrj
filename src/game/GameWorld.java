package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Player1 player1;

    public GameWorld() {
        super();

        // World world = new World(); // Redundant line

        // make the ground
        Shape shape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));

        // make the character
        player1 = new Player1(this);
        player1.setPosition(new Vec2(-10, -10)); //Start the player at the purple square

        // Add Platforms based on the maze image
        float platformWidth = 1.0f; // Width of each platform block
        float platformHeight = 0.5f; // Height of each platform block
        float startX = -10; // Starting x position
        float startY = -9;  // Starting y position, just above the ground

        //Outer Walls of the maze
        createPlatform(startX, startY, 21, platformHeight); // Bottom
        createPlatform(startX, startY+17, 21, platformHeight); // Top
        createPlatform(startX, startY+8, platformWidth, 9); // Left
        createPlatform(startX+20, startY+8, platformWidth, 9); //Right

        //Maze Wall
        createPlatform(startX+1, startY+1, 6, platformHeight);
        createPlatform(startX+8, startY+1, 12, platformHeight);

        createPlatform(startX+1, startY+3, 6, platformHeight);
        createPlatform(startX+8, startY+3, 6, platformHeight);
        createPlatform(startX+15, startY+3, 5, platformHeight);

        createPlatform(startX+1, startY+5, 6, platformHeight);
        createPlatform(startX+8, startY+5, 6, platformHeight);
        createPlatform(startX+15, startY+5, 5, platformHeight);

        createPlatform(startX+1, startY+7, 12, platformHeight);
        createPlatform(startX+14, startY+7, 6, platformHeight);

        createPlatform(startX+1, startY+9, 6, platformHeight);
        createPlatform(startX+8, startY+9, 6, platformHeight);
        createPlatform(startX+15, startY+9, 5, platformHeight);

        createPlatform(startX+1, startY+11, 6, platformHeight);
        createPlatform(startX+8, startY+11, 6, platformHeight);
        createPlatform(startX+15, startY+11, 5, platformHeight);

        createPlatform(startX+1, startY+13, 12, platformHeight);
        createPlatform(startX+14, startY+13, 6, platformHeight);

        createPlatform(startX+1, startY+15, 6, platformHeight);
        createPlatform(startX+8, startY+15, 12, platformHeight);
    }

    private void createPlatform(float x, float y, float width, float height) {
        Shape shape = new BoxShape(width/2, height/2);
        StaticBody platform = new StaticBody(this, shape);
        platform.setPosition(new Vec2(x + width/2, y));
    }

    public Player1 getPlayer() {
        return player1;
    }
}

