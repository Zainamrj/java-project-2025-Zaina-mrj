package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Player1 player1;

    public GameWorld() {
        super();

<<<<<<< HEAD
<<<<<<< HEAD
        float mazeWidth = 1000; //Desired maze width
        float mazeHeight = 800; //Desired maze height

        // make the ground
        Shape shape = new BoxShape(mazeWidth/22, 0.5f); //Scale the ground to the new size
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -mazeHeight/16)); //Lower the ground to the new y axis

        // make the character
        player1 = new Player1(this);
        player1.setPosition(new Vec2(-mazeWidth/2 + 50, -mazeHeight/2+100)); //Place the player into the purple square, give some offset

        //Scaling based on the image, to fit the height of 800
        float platformWidth = 35.71f; // Width of each platform block (scaled from 1 to fit mazeWidth)
        float platformHeight = 0.5f; // Height of each platform block
        float startX = -mazeWidth/2 + platformWidth/2; // Starting x position, centered
        float startY = -mazeHeight/2 + 100;  // Starting y position

        //Outer Walls of the maze
        createPlatform(startX, startY, mazeWidth/platformWidth, platformHeight); // Bottom
        createPlatform(startX, startY+(17*platformWidth/2), mazeWidth/platformWidth, platformHeight); // Top
        createPlatform(startX, startY+(8*platformWidth/2), platformHeight, (9*platformWidth/2)/platformHeight); // Left
        createPlatform(startX+(20*platformWidth/2), startY+(8*platformWidth/2), platformHeight, (9*platformWidth/2)/platformHeight); //Right

        //Maze Wall
        createPlatform(startX+platformWidth/2, startY+platformWidth/2, 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+platformWidth/2, 12, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(3*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(3*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(3*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(5*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(5*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(5*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(7*platformWidth/2), 12, platformHeight);
        createPlatform(startX+(14*platformWidth/2), startY+(7*platformWidth/2), 6, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(9*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(9*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(9*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(11*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(11*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(11*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(13*platformWidth/2), 12, platformHeight);
        createPlatform(startX+(14*platformWidth/2), startY+(13*platformWidth/2), 6, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(15*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(15*platformWidth/2), 12, platformHeight);

        System.out.println(mazeWidth/platformWidth); //Prints out the width of the maze

    }

    private void createPlatform(float x, float y, float width, float height) {
        Shape shape = new BoxShape(width/2, height/2);
        StaticBody platform = new StaticBody(this, shape);
        platform.setPosition(new Vec2(x + width/2, y));
    }

=======
=======
        float mazeWidth = 1000; //Desired maze width
        float mazeHeight = 800; //Desired maze height

>>>>>>> parent of d13129d (added player controls)
        // make the ground
        Shape shape = new BoxShape(mazeWidth/22, 0.5f); //Scale the ground to the new size
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -mazeHeight/16)); //Lower the ground to the new y axis

        // make the character
        player1 = new Player1(this);
        player1.setPosition(new Vec2(-mazeWidth/2 + 50, -mazeHeight/2+100)); //Place the player into the purple square, give some offset

        //Scaling based on the image, to fit the height of 800
        float platformWidth = 35.71f; // Width of each platform block (scaled from 1 to fit mazeWidth)
        float platformHeight = 0.5f; // Height of each platform block
        float startX = -mazeWidth/2 + platformWidth/2; // Starting x position, centered
        float startY = -mazeHeight/2 + 100;  // Starting y position

        //Outer Walls of the maze
        createPlatform(startX, startY, mazeWidth/platformWidth, platformHeight); // Bottom
        createPlatform(startX, startY+(17*platformWidth/2), mazeWidth/platformWidth, platformHeight); // Top
        createPlatform(startX, startY+(8*platformWidth/2), platformHeight, (9*platformWidth/2)/platformHeight); // Left
        createPlatform(startX+(20*platformWidth/2), startY+(8*platformWidth/2), platformHeight, (9*platformWidth/2)/platformHeight); //Right

        //Maze Wall
        createPlatform(startX+platformWidth/2, startY+platformWidth/2, 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+platformWidth/2, 12, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(3*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(3*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(3*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(5*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(5*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(5*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(7*platformWidth/2), 12, platformHeight);
        createPlatform(startX+(14*platformWidth/2), startY+(7*platformWidth/2), 6, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(9*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(9*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(9*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(11*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(11*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(15*platformWidth/2), startY+(11*platformWidth/2), 5, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(13*platformWidth/2), 12, platformHeight);
        createPlatform(startX+(14*platformWidth/2), startY+(13*platformWidth/2), 6, platformHeight);

        createPlatform(startX+platformWidth/2, startY+(15*platformWidth/2), 6, platformHeight);
        createPlatform(startX+(8*platformWidth/2), startY+(15*platformWidth/2), 12, platformHeight);

        System.out.println(mazeWidth/platformWidth); //Prints out the width of the maze

    }

<<<<<<< HEAD
    // Add a getter method for the player
>>>>>>> parent of 35bec1a (controller updated)
=======
    private void createPlatform(float x, float y, float width, float height) {
        Shape shape = new BoxShape(width/2, height/2);
        StaticBody platform = new StaticBody(this, shape);
        platform.setPosition(new Vec2(x + width/2, y));
    }

>>>>>>> parent of d13129d (added player controls)
    public Player1 getPlayer() {
        return player1;
    }
}
