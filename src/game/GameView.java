package game;

import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.UserView;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;
import java.util.List;

public class GameView extends UserView implements StepListener {

    private Player player;
    private GameWorld gameWorld;
    private int width, height;

    private Image background;
    private final Image heartIcon = new ImageIcon("data/heart.png").getImage();
    private final Image bulletIcon = new ImageIcon("data/bullet.png").getImage();

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.gameWorld = world;
        this.player = world.getPlayer();
        this.width = width;
        this.height = height;
        world.addStepListener(this);

        ImageIcon originalIcon = new ImageIcon("data/background.jpg");
        Image originalImage = originalIcon.getImage();
        background = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        if (player != null) {
            int bgPos = (int) (-player.getPosition().x * 0.5f) % width;
            g.drawImage(background, bgPos, 0, width, height, this);
            g.drawImage(background, bgPos + width, 0, width, height, this);
            g.drawImage(background, bgPos - width, 0, width, height, this);
        }
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        super.paintForeground(g);

        if (player == null || gameWorld == null) return;

        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(10, 10, 200, 180);

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score:" + player.getScore(), 20, 70);
        //g.drawString("Lives: " + player.getHealth(), 20, 70);
        g.drawString("Boost: " + player.getBoost(), 20, 130);
        g.drawString("Bullets: " + player.getBullets(), 20, 100);

        int bulletSize = 20;
        for (int i = 0; i < Math.min(player.getBullets(), 10); i++) {
            g.drawImage(bulletIcon, 100 + (i * (bulletSize - 10)), 120, bulletSize, bulletSize, this);
        }

        /*int heartSize = 30;
        for (int i = 0; i < player.getLives(); i++) {
            g.drawImage(heartIcon, 100 + (i * (heartSize - 5)), 60, heartSize, heartSize, this);
        }*/

        // Draw player health bar
        HealthBar playerHB = gameWorld.getPlayerHealthBar();
        if (playerHB != null && player != null) {
            Point2D.Float playerScreen = worldToView(player.getPosition());
            playerHB.draw(g, playerScreen.x - 20, playerScreen.y - 40, 40, 5);
        }

        // Draw enemy health bars
        List<Enemy> enemies = gameWorld.getEnemies();
        List<HealthBar> enemyBars = gameWorld.getEnemyHealthBars();

        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            HealthBar hb = enemyBars.get(i);
            Point2D.Float screenPos = worldToView(enemy.getPosition());
            hb.draw(g, screenPos.x - 15, screenPos.y - 30, 30, 4);
        }

        if (gameWorld.isGameOver()) {
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, width, height);

            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            drawCenteredString(g, "GAME OVER", width / 2, height / 2 - 50);

            g.setFont(new Font("Arial", Font.BOLD, 30));
            drawCenteredString(g, "Final Score: " + player.getScore(), width / 2, height / 2 + 20);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            drawCenteredString(g, "Press ESC to exit", width / 2, height / 2 + 80);
        }

        if (gameWorld.isLevelCompleted()) {
            g.setColor(new Color(0, 0, 0, 180));
            g.fillRect(0, 0, width, height);

            g.setColor(Color.GREEN);
            g.setFont(new Font("Arial", Font.BOLD, 60));
            drawCenteredString(g, "LEVEL COMPLETED!", width / 2, height / 2 - 50);

            g.setFont(new Font("Arial", Font.BOLD, 30));
            drawCenteredString(g, "Final Score: " + player.getScore(), width / 2, height / 2 + 20);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            drawCenteredString(g, "Press ESC to exit", width / 2, height / 2 + 80);
        }
    }

    private void drawCenteredString(Graphics2D g, String text, int centerX, int centerY) {
        FontMetrics metrics = g.getFontMetrics();
        int x = centerX - (metrics.stringWidth(text) / 2);
        int y = centerY - (metrics.getHeight() / 2) + metrics.getAscent();
        g.drawString(text, x, y);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (player != null) {
            float y = Math.max(-5, Math.min(5, player.getPosition().y));
            this.setCentre(new Vec2(player.getPosition().x, y));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // Optional post-step logic can be added here
    }
}
