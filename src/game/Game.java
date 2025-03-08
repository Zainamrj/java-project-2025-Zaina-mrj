package game;

import city.cs.engine.*;
import javax.swing.JFrame;

public class Game {
    private GameWorld world;
    private GameView view;
    private Controller controller;

    public Game() {
        // Create the world
        world = new GameWorld();

        // Create a view of the world (size based on the grid dimensions)
        view = new GameView(world,
                (int)(GameWorld.getGridWidth() * GameWorld.getCellSize()),
                (int)(GameWorld.getGridHeight() * GameWorld.getCellSize()));

        // Create a controller
        controller = new Controller(world.getPlayer(), view);

        // Add the controller as listeners
        view.addKeyListener(controller);
        view.addMouseListener(controller);
        world.addStepListener(controller);

        // Create a Java window (frame) and add the game view to it
        final JFrame frame = new JFrame("Maze Game");
        frame.add(view);

        // Enable the frame to quit the application when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        // Don't let the frame be resized
        frame.setResizable(false);
        // Size the frame to fit the world view
        frame.pack();
        // Finally, make the frame visible
        frame.setVisible(true);

        // Optional: uncomment this to make a debugging view
        JFrame debugView = new DebugViewer(world, 500, 500);

        // Start the world simulation
        world.start();

        // Give the view focus so it receives key events
        view.requestFocus();
    }

    public static void main(String[] args) {
        new Game();
    }
}
