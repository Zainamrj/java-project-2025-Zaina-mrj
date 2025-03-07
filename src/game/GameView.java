package game;
import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;

public  class GameView extends UserView implements override {
    private Image background;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        background = new ImageIcon("/data/maze.png").getImage();

        // Debugging print
        if (background == null) {
            System.out.println("Background image failed to load!");
        } else {
            System.out.println("Background image loaded successfully!");
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); // Ensure correct rendering order


        // Debugging: Fill the screen with black g.setColor(Color.BLACK); g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Draw the background image if it exists
        if (background != null) {
            g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);
        }
    }

    @Override
    public void paintComponent(Graphics2D g) {

    }
}

