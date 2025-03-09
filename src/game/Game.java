package game;

import javax.swing.JFrame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Your main game entry point
 */
public class Game {
    private GameWorld world;
    private GameView view;
    private JFrame frame;
    private Controller controller;

    /** Initialise a new Game. */
    public Game() {
        // Create game world
        world = new GameWorld();

        // Create game view
        view = new GameView(world, 1000, 800);

        // Create controller and attach it to the player
        controller = new Controller(world.getPlayer(), world);

        // Set up the main game window
        frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();

        // Add key listener to both the view and the frame
        view.addKeyListener(controller);
        frame.addKeyListener(controller);

        // Ensure proper focus management
        view.setFocusable(true);
        frame.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                view.requestFocusInWindow();
            }
        });

        // Add mouse listener to regain focus when clicked
        view.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                view.requestFocusInWindow();
            }
        });

        // Make the window visible
        frame.setVisible(true);

        // Start game simulation
        world.start();

        // Ensure focus is on the game view
        view.requestFocusInWindow();

        // Note: Debug viewer is commented out as it steals focus
        // If you need the debug viewer, uncomment these lines
        /*
        JFrame debugFrame = new DebugViewer(world, 500, 500);
        debugFrame.setVisible(true);
        */
    }

    /** Run the game. */
    public static void main(String[] args) {
        new Game();
    }
}