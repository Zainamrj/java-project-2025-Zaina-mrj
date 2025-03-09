package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.*;
import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameView extends UserView implements StepListener {

    private Player player;
    private GameWorld gameWorld;
    private int width, height;

    private Image background;
    private Image heartIcon = new ImageIcon("data/heart.png").getImage();
    private Image coinIcon = new ImageIcon("data/moneybag.png").getImage();
    private Image bulletIcon = new ImageIcon("data/bullet.png").getImage();

    // New resources for enhanced UI
    private Image victoryImage = new ImageIcon("data/victory.png").getImage();
    private Image gameOverImage = new ImageIcon("data/gameover.png").getImage();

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

        // Add mouse listener to ensure focus is maintained when clicked
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
            }
        });

        // Add a focus gained/lost listener that prints debug info
        this.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                System.out.println("GameView gained focus");
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                System.out.println("GameView lost focus");
            }
        });
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        // Create a parallax scrolling effect with three copies of the background
        int bgPos = (int) (-player.getPosition().x * 0.5) % width;

        // Draw three copies of the background to ensure smooth scrolling
        g.drawImage(background, bgPos, 0, width, height, this);
        g.drawImage(background, bgPos + width, 0, width, height, this);
        g.drawImage(background, bgPos - width, 0, width, height, this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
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

        // Display current message from the game world
        String message = gameWorld.getCurrentMessage();
        if (message != null && !message.isEmpty()) {
            // Draw a notification banner at the top center
            FontMetrics metrics = g.getFontMetrics(new Font("Arial", Font.BOLD, 20));
            int messageWidth = metrics.stringWidth(message) + 40;

            g.setColor(new Color(50, 50, 200, 200));
            g.fillRoundRect(width / 2 - messageWidth / 2, 30, messageWidth, 40, 10, 10);
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString(message, width / 2 - metrics.stringWidth(message) / 2, 55);
        }

        // Display game over message with improved styling
        if (gameWorld.isGameOver()) {
            // Semi-transparent overlay
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, width, height);

            // Try to use the game over image if available
            if (gameOverImage != null) {
                g.drawImage(gameOverImage, width / 2 - 200, height / 2 - 150, 400, 300, this);
            } else {
                // Fallback to text
                g.setColor(Color.red);
                g.setFont(new Font("Arial", Font.BOLD, 60));
                drawCenteredString(g, "GAME OVER", width / 2, height / 2 - 50);
            }

            g.setFont(new Font("Arial", Font.BOLD, 30));
            drawCenteredString(g, "Final Score: " + player.getScore(), width / 2, height / 2 + 50);

            // Add additional stats
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            drawCenteredString(g, "Press ESC to exit", width / 2, height / 2 + 100);

            // Restart instructions with button-like appearance
            g.setColor(new Color(200, 50, 50));
            g.fillRoundRect(width / 2 - 100, height / 2 + 150, 200, 40, 10, 10);
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            drawCenteredString(g, "Exit Game", width / 2, height / 2 + 175);
        }

        // Display focus status for debugging
        g.setColor(Color.yellow);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Has Focus: " + this.hasFocus(), width - 100, height - 20);
    }

    // Helper method to draw centered text
    private void drawCenteredString(Graphics g, String text, int x, int y) {
        FontMetrics metrics = g.getFontMetrics();
        int textWidth = metrics.stringWidth(text);
        g.drawString(text, x - textWidth / 2, y);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        // Not used but required by StepListener
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // Not used but required by StepListener
    }
}