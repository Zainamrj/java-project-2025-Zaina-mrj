package game;

import javax.swing.*;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;



public class GameTest {
    private static GameWorld world; // Declare world as a static variable
    protected static Player1 player;   // Declare player as a static variable

    public static void main(String[] args) {
        // Initialize the game world
        world = new GameWorld();

        // Create the player and add it to the world
        player = new Player1(world);
        player.setPosition(new Vec2(0, 0)); // Set a visible position
        world.addBody(player);

        // Create the game view
        GameView view = new GameView(world, 800, 600);

        // Create the frame
        JFrame frame = new JFrame("Game Test");
        frame.add(view);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Game loop (simplified)
        while (true) {
            world.stop(); // Update the world
            view.repaint();     // Repaint the view
            try {
                Thread.sleep(20); // Control the frame rate
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
