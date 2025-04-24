package game;

import city.cs.engine.SoundClip;
import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;

import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Game {
    private Gamelevel world;
    private GameView view;
    private JFrame frame;
    private Controller controller;
    private SoundClip gameMusic;

    public GameView getView() {
        return view;
    }

    /** Initialise a new Game. */
    public Game() {

        // Create level 1
        world = new Level1();
        world.setGame(this);


        // Load background music
        try {
            gameMusic = new SoundClip("data/gametheme.wav");
            gameMusic.loop();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Sound error: " + e);
        }

        // Create view
        view = new GameView(world, this, 1000, 800);

        // ✅ Register view as StepListener to make setCentre() work
        world.addStepListener(view);



        // Create controller
        controller = new Controller(world.getPlayer(), world);

        // Set up frame
        frame = new JFrame("Forest Escape");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setLocationRelativeTo(null);

        view.addKeyListener(controller);
        frame.addKeyListener(controller);

        view.setFocusable(true);
        frame.addWindowFocusListener(new WindowAdapter() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                view.requestFocusInWindow();
            }
        });


        view.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                view.requestFocusInWindow();
            }
        });

        frame.setVisible(true);

        world.start();
        view.requestFocusInWindow();
    }


    /** Transition to the next level (e.g. Level2) */
    public void goToNextLevel() {
        System.out.println("Loading next level...");

        // Stop and clean up current world
        world.stop();

        // Load Level2
        world = new Level2();
        world.setGame(this);
        view.setLevel(world);
        world.populateLevel();

        // Update controller to control new player
        controller.setPlayer(world.getPlayer());

        // Update camera to follow new player
        world.addStepListener(new StepListener() {
            public void preStep(StepEvent e) {}
            public void postStep(StepEvent e) {
                view.setCentre(world.getPlayer().getPosition()); // ✅ get the position (Vec2) of the player

            }
        });

        // Start new level
        world.start();
        view.requestFocusInWindow();
    }

    public static void main(String[] args) {
        new Game();
    }
}
