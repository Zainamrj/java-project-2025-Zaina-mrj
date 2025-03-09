package game;

import city.cs.engine.UserView;

import javax.swing.*;
import java.awt.*;

<<<<<<< HEAD
public class GameView extends UserView implements StepListener {

    private Player player;
    private GameWorld gameWorld;
    private int width, height;

    private Image background;
    private Image heartIcon = new ImageIcon("data/heart.png").getImage();
    private Image coinIcon = new ImageIcon("data/moneybag.png").getImage();
    private Image bulletIcon = new ImageIcon("data/bullet.png").getImage();

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.gameWorld = world;
        this.player = world.getPlayer();
        this.width = width;
        this.height = height;
        world.addStepListener(this);

        // Load and scale background to fit window dimensions
        ImageIcon originalIcon = new ImageIcon("data/Background.png");
        Image originalImage = originalIcon.getImage();
        background = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
=======
public class GameView extends UserView {
    private Image backgroundImage;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        // Load the background image
        backgroundImage = new ImageIcon("data/background.png").getImage();
>>>>>>> parent of 84fc1aa (Changed the whole concept of game from maze as mazegame was too complex for this engine)
    }

    @Override
    protected void paintBackground(Graphics2D g) {
<<<<<<< HEAD
        // Create a parallax scrolling effect with three copies of the background
        int bgPos = (int)(-player.getPosition().x * 0.5) % width;

        // Draw three copies of the background to ensure smooth scrolling
        g.drawImage(background, bgPos, 0, width, height, this);
        g.drawImage(background, bgPos + width, 0, width, height, this);
        g.drawImage(background, bgPos - width, 0, width, height, this);
=======
        g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
>>>>>>> parent of 84fc1aa (Changed the whole concept of game from maze as mazegame was too complex for this engine)
    }

    @Override
    protected void paintForeground(Graphics2D g) {
<<<<<<< HEAD
        // Create a semi-transparent panel for the UI elements
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(10, 10, 200, 180);

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + player.getScore(), 20, 40);
        g.drawString("Lives: " + player.getLives(), 20, 70);
        g.drawString("Boost: " + player.getBoost(), 20, 100);
        g.drawString("Bullets: " + player.getBullets(), 20, 130);
        g.drawString("Time: " + gameWorld.getTimeRemaining(), 20, 160);

        // Draw bullets icons
        int bulletSize = 20;
        for (int i = 0; i < Math.min(player.getBullets(), 10); i++) {
            g.drawImage(bulletIcon, 100 + (i * (bulletSize - 10)), 120, bulletSize, bulletSize, this);
        }

        // Draw hearts for lives
        int heartSize = 30;
        for (int i = 0; i < player.getLives(); i++) {
            g.drawImage(heartIcon, 100 + (i * (heartSize - 5)), 60, heartSize, heartSize, this);
        }

        // Controls help (only shown for the first 10 seconds)
        if (gameWorld.getTimeRemaining() > 110) {
            g.setColor(new Color(255, 255, 200, 200));
            g.fillRect(width - 220, 10, 210, 180);
            g.setColor(Color.black);
            g.setFont(new Font("Arial", Font.BOLD, 16));
            g.drawString("Controls:", width - 210, 30);
            g.setFont(new Font("Arial", Font.PLAIN, 14));
            g.drawString("WASD/Arrows - Move", width - 210, 50);
            g.drawString("Space/Up - Jump", width - 210, 70);
            g.drawString("Ctrl/S - Shoot", width - 210, 90);
            g.drawString("B - Use Boost", width - 210, 110);
            g.drawString("P - Pause", width - 210, 130);
            g.drawString("Esc - Exit", width - 210, 150);
        }

        // Display game over message with improved styling
        if (gameWorld.isGameOver()) {
            // Semi-transparent overlay
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, width, height);

            // Game over text
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            drawCenteredString(g, "GAME OVER", width/2, height/2 - 50);

            g.setFont(new Font("Arial", Font.BOLD, 30));
            drawCenteredString(g, "Final Score: " + player.getScore(), width/2, height/2 + 20);

            // Restart instructions
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            drawCenteredString(g, "Press ESC to exit", width/2, height/2 + 80);
        }

        // Display level completed message
        if (gameWorld.isLevelCompleted()) {
            // Semi-transparent overlay
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, width, height);

            // Victory text
            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            drawCenteredString(g, "LEVEL COMPLETED!", width/2, height/2 - 50);

            g.setFont(new Font("Arial", Font.BOLD, 30));
            drawCenteredString(g, "Final Score: " + player.getScore(), width/2, height/2 + 20);

            // Restart instructions
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            drawCenteredString(g, "Press ESC to exit", width/2, height/2 + 80);
        }
    }

    // Helper method to draw centered strings
    private void drawCenteredString(Graphics2D g, String text, int centerX, int centerY) {
        FontMetrics metrics = g.getFontMetrics();
        int x = centerX - (metrics.stringWidth(text) / 2);
        int y = centerY - (metrics.getHeight() / 2) + metrics.getAscent();
        g.drawString(text, x, y);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        // Improved camera tracking with vertical movement
        float y = Math.max(-5, Math.min(5, player.getPosition().y));
        this.setCentre(new Vec2(player.getPosition().x, y));
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }
}
=======
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);}
}
>>>>>>> parent of 84fc1aa (Changed the whole concept of game from maze as mazegame was too complex for this engine)
