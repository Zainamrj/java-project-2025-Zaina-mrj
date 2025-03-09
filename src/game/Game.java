package game;

import javax.swing.JFrame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Game {
    private GameWorld world;
    private GameView view;
    private JFrame frame;
    private Controller controller;

    public Game() {
        world = new GameWorld();
        view = new GameView(world, 1000, 800);
        controller = new Controller(world.getPlayer(), world);

        frame = new JFrame("Maze Game");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();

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

    public static void main(String[] args) {
        new Game();
    }
}