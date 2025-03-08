package game;

import city.cs.engine.*;

import city.cs.engine.Shape;

import org.jbox2d.common.Vec2;

import javax.swing.JFrame;

import java.awt.*;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;

import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Your main game entry point
 */
public class Game {

    private GameWorld world;

    /** Initialise a new Game. */
    public Game() {

        //1. make an empty game world
        //World world = new World();
        world = new GameWorld();

<<<<<<< HEAD
<<<<<<< HEAD
        //3. make a view to look into the game world
        // UserView view = new UserView(world, 500, 500);
        GameView view = new GameView(world, 500, 500);
=======
        // Create a view of the world (1000x800 pixels)
        view = new GameView(world, 1000, 800);
>>>>>>> parent of 35bec1a (controller updated)
=======
        //3. make a view to look into the game world
        // UserView view = new UserView(world, 500, 500);
        GameView view = new GameView(world, 500, 500);
>>>>>>> parent of d13129d (added player controls)

        //optional: draw a 1-metre grid over the view
        //view.setGridResolution(1);

<<<<<<< HEAD
<<<<<<< HEAD
        //4. create a Java window (frame) and add the game
=======
        // Add the controller as listeners
        view.addKeyListener(controller);
        view.addMouseListener(controller);
        world.addStepListener(controller);

        // Create a Java window (frame) and add the game
>>>>>>> parent of 35bec1a (controller updated)
=======
        //4. create a Java window (frame) and add the game
>>>>>>> parent of d13129d (added player controls)
        // view to it
        final JFrame frame = new JFrame("City Game");
        frame.add(view);

<<<<<<< HEAD
<<<<<<< HEAD
        // enable the frame to quit the application
=======
        // Enable the frame to quit the application
>>>>>>> parent of 35bec1a (controller updated)
=======
        // enable the frame to quit the application
>>>>>>> parent of d13129d (added player controls)
        // when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);

        // don't let the frame be resized
        frame.setResizable(false);

        // size the frame to fit the world view
        frame.pack();

        // finally, make the frame visible
        frame.setVisible(true);

        //optional: uncomment this to make a debugging view
        JFrame debugView = new DebugViewer(world, 500, 500);

        //add controller to control the character
        view.addKeyListener(new Controller(world.getPlayer()));

        // start our game world simulation!
        world.start();
    }

    /** Run the game. */
    public static void main(String[] args) {
        new Game();
    }
}
