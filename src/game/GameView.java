package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.List;

public class GameView extends UserView implements StepListener {

    private final Player player;
    private final GameWorld gameWorld;
    private final int width, height;

    private final Image background;
    private final Image heartIcon = new ImageIcon("data/heart.png").getImage();
    private final Image coinIcon = new ImageIcon("data/moneybag.png").getImage(); // Optional: not used yet
    private final Image bulletIcon = new ImageIcon("data/bullet.png").getImage();

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.gameWorld = world;
        this.player = world.getPlayer();
        this.width = width;
        this.height = height;

        // Load and scale background to fit screen
        ImageIcon bgIcon = new ImageIcon("data/background.jpg");
        Image bgImage = bgIcon.getImage();
        this.background = bgImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);

        // Add step listener to track player camera
        world.addStepListener(this);
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        if (player != null) {
            int bgOffset = (int) (-player.getPosition().x * 0.5f) % width;
            g.drawImage(background, bgOffset, 0, width, height, this);
            g.drawImage(background, bgOffset + width, 0, width, height, this);
            g.drawImage(background, bgOffset - width, 0, width, height, this);
        }
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        if (player == null || gameWorld == null) return;

        // Semi-transparent black UI panel
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(10, 10, 200, 180);

        // Score and UI text
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + player.getScore(), 20, 40);
        g.drawString("Lives: " + player.getLives(), 20, 70);
        g.drawString("Boost: " + player.getBoost(), 20, 100);
        g.drawString("Bullets: " + player.getBullets(), 20, 130);

        // Bullet icons
        int bulletSize = 20;
        for (int i = 0; i < Math.min(player.getBullets(), 10); i++) {
            g.drawImage(bulletIcon, 100 + (i * (bulletSize - 10)), 120, bulletSize, bulletSize, this);
        }

        // Heart icons
        int heartSize = 30;
        for (int i = 0; i < player.getLives(); i++) {
            g.drawImage(heartIcon, 100 + (i * (heartSize - 5)), 60, heartSize, heartSize, this);
        }

        // Draw player health bar
        HealthBar playerHB = player.getHealthBar();
        if (playerHB != null) {
            Point2D.Float screenPos = worldToView(player.getPosition());
            playerHB.draw(g, screenPos.x - 20, screenPos.y - 40, 40, 5);
        }

        // Draw enemy health bars
        List<Enemy> enemies = gameWorld.getEnemies();
        List<HealthBar> enemyBars = gameWorld.getEnemyHealthBars();

        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            HealthBar hb = enemyBars.get(i);
            Point2D.Float enemyScreen = worldToView(enemy.getPosition());
            hb.draw(g, enemyScreen.x - 15, enemyScreen.y - 30, 30, 4);
        }

        // Game over screen
        if (gameWorld.isGameOver()) {
            drawOverlay(g, "GAME OVER", Color.RED);
        }

        // Level complete screen
        if (gameWorld.isLevelCompleted()) {
            drawOverlay(g, "LEVEL COMPLETED!", Color.GREEN);
        }
    }

    private void drawOverlay(Graphics2D g, String message, Color color) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, width, height);

        g.setColor(color);
        g.setFont(new Font("Arial", Font.BOLD, 60));
        drawCenteredString(g, message, width / 2, height / 2 - 50);

        g.setFont(new Font("Arial", Font.BOLD, 30));
        drawCenteredString(g, "Final Score: " + player.getScore(), width / 2, height / 2 + 20);

        g.setFont(new Font("Arial", Font.PLAIN, 20));
        drawCenteredString(g, "Press ESC to exit", width / 2, height / 2 + 80);
    }

    private void drawCenteredString(Graphics2D g, String text, int centerX, int centerY) {
        FontMetrics metrics = g.getFontMetrics();
        int x = centerX - metrics.stringWidth(text) / 2;
        int y = centerY - metrics.getHeight() / 2 + metrics.getAscent();
        g.drawString(text, x, y);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (player != null) {
            float y = Math.max(-5, Math.min(5, player.getPosition().y));
            setCentre(new Vec2(player.getPosition().x, y));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // Unused for now
    }
}
