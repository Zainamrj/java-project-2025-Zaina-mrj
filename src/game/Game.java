package game;

import city.cs.engine.*;
import javax.swing.*;

public class Game {
    private GameWorld world;
    private GameView view;
    private Controller controller;

    public Game() {
        world = new GameWorld();
        view = new GameView(world, GameWorld.SCREEN_WIDTH, GameWorld.SCREEN_HEIGHT);
        controller = new Controller(world.getPlayer(), view);

        view.addKeyListener(controller);
        view.addMouseListener(controller);
        world.addStepListener(controller);

        JFrame frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        JFrame debugView = new DebugViewer(world, 500, 500);

        world.start();
    }

    public static void main(String[] args) {
        new Game();
    }
}
