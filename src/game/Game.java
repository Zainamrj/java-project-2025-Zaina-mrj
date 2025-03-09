package game;

import javax.swing.JFrame;
import city.cs.engine.DebugViewer;

/**
 * Your main game entry point
 */
public class Game {
    private GameWorld world;

    /** Initialise a new Game. */
    public Game() {
        // Create game world
        world = new GameWorld();

        // Create game view
        GameView view = new GameView(world, 1000, 800);

        // Create controller and attach it to the player
        Controller controller = new Controller(world.getPlayer1());
        view.addKeyListener(controller);
        view.setFocusable(true);
        view.requestFocusInWindow();

        // Create the maze
        //new Maze(world);

        // Set up the main game window
        final JFrame frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        // Start game simulation
        world.start();

        // Create and show the debug view
        JFrame debugFrame = new DebugViewer(world, 500, 500);  // Use the correct constructor
        debugFrame.setVisible(true); // important to make it visible
    }

    /** Run the game. */
    public static void main(String[] args) {
        new Game();
    }
}
