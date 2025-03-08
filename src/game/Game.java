
package game;

import city.cs.engine.*;
import javax.swing.*;

public class Game {
    private GameWorld world;
    private GameView view;
    private Controller controller;

    public Game() {
        // Create the game world
        world = new GameWorld();

        // Create the game view (adjust size to fit your maze background)
        view = new GameView(world, GameWorld.SCREEN_WIDTH, GameWorld.SCREEN_HEIGHT);

        // Create the controller for player movement
        controller = new Controller(world.getPlayer(), view);

        // Add listeners for keyboard and mouse input
        view.addKeyListener(controller);
        view.addMouseListener(controller);
        world.addStepListener(controller);

        // Create a JFrame to display the game
        JFrame frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        // Optional: Debug viewer for development
        JFrame debugView = new DebugViewer(world, 500, 500);

        // Start the simulation
        world.start();
    }

    public static void main(String[] args) {
        new Game();
    }
}
