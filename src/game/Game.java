package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;

/**
 * Main game entry point
 */
public class Game {
    private MazeGame world;

    /** Initialize a new Game. */
    public Game() throws InstantiationException, IllegalAccessException {
        world = new MazeGame();
        GameView view = new GameView(world, 500, 500);

        // Create the game window
        final JFrame frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        // Start repaint timer (60 FPS)
        Timer timer = new Timer(16, e -> view.repaint());
        timer.start();

        world.start();
    }

    /** Run the game. */
    public static void main(String[] args) throws InstantiationException, IllegalAccessException {
        new Game();
    }
}
