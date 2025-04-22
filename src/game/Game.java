package game;

import city.cs.engine.SoundClip;

import javax.swing.JFrame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;


public class Game {
    private GameWorld world;
    private GameView view;
    private JFrame frame;
    private Controller controller;
    private SoundClip gameMusic;

    /** Initialise a new Game. */
    public Game() {
        // Create game world
        GameWorld world = new GameWorld();
        try {
            gameMusic = new SoundClip("data/gametheme.wav");   // Open an audio input stream
            gameMusic.loop();                              // Set it to continous playback (looping)
        } catch (UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            //code in here will deal with any errors
            //that might occur while loading/playing sound
            System.out.println(e);
        }



        // Create game view
        view = new GameView(world, 1000, 800);

        // Create controller and attach it to the player
        controller = new Controller(world.getPlayer(), world);

        // Set up the main game window
        frame = new JFrame("Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.setTitle("Forest Escape");
        frame.pack();
        frame.setLocationRelativeTo(null);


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
