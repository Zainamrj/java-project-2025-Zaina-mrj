package game;

import city.cs.engine.DynamicBody;
import city.cs.engine.UserView;

import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image to cover the entire panel
        ImageIcon background = new ImageIcon("data/background.png");
        g.drawImage(background.getImage(), 0, 0, getWidth(), getHeight(), null);

        // Draw all dynamic bodies (including the player)
        for (DynamicBody body : getWorld().getDynamicBodies()) {
            if (body instanceof Player1) {
                Player1 player = (Player1) body; // Safe cast after instanceof check

                // Get player position and scale it for rendering
                int playerX = (int) (player.getPosition().x * 20); // Scale position for rendering
                int playerY = (int) (player.getPosition().y * 20); // Scale position for rendering

                // Assuming the original player image size is known
                int playerWidth = 40;  // Adjust based on actual player image size
                int playerHeight = 80; // Adjust based on actual player image size

                // Debugging player position
                //System.out.println("Player Position: " + player.getPosition());

                // Draw the player image
                g.drawImage(new ImageIcon("data/player1.png").getImage(),
                        playerX - playerWidth / 2, // Center the player image
                        playerY - playerHeight,      // Adjust based on height
                        playerWidth,                 // Set width
                        playerHeight,                // Set height
                        null);
            }
        }
    }

}





// Debugging: Fill the screen with black g.setColor(Color.BLACK); g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Draw the background image if it exists
        //if (background != null) {
            //g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);}




