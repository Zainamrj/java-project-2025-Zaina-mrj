package game;

import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.UserView;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

public class GameView extends UserView implements StepListener {

    private Gamelevel currentLevel;
    private int viewWidth;
    private int viewHeight;

    private Image level1Background;
    private Image level2Background;



    public GameView(Gamelevel level, game.Game game, int width, int height) {
        super(level, width, height);
        this.currentLevel = level;
        this.viewWidth = width;
        this.viewHeight = height;

        // Load level-specific backgrounds
        level1Background = new ImageIcon("data/background.jpg").getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);
        level2Background = new ImageIcon("data/bg2.jpg").getImage()
                .getScaledInstance(width, height, Image.SCALE_SMOOTH);
    }


    public void setLevel(Gamelevel level) {
        this.currentLevel = level;
        this.setWorld(level);
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        if (currentLevel instanceof Level1) {
            g.drawImage(level1Background, 0, 0, viewWidth, viewHeight, this);
        } else if (currentLevel instanceof Level2) {
            g.drawImage(level2Background, 0, 0, viewWidth, viewHeight, this);
        } else {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, viewWidth, viewHeight);
        }
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        Player player = currentLevel.getPlayer();
        if (player != null) {
            // Draw player health bar
            HealthBar playerBar = currentLevel.getPlayerHealthBar();
            if (playerBar != null) {
                Point2D.Float screenPos = worldToView(player.getPosition());
                playerBar.draw(g, screenPos.x - 20, screenPos.y - 40, 40, 5);
            }

            // Draw enemy health bars
            for (int i = 0; i < currentLevel.getEnemies().size(); i++) {
                Enemy enemy = currentLevel.getEnemies().get(i);
                HealthBar enemyBar = currentLevel.getEnemyHealthBars().get(i);
                if (enemy != null && enemyBar != null) {
                    Point2D.Float screenPos = worldToView(enemy.getPosition());
                    enemyBar.draw(g, screenPos.x - 15, screenPos.y - 30, 30, 4);
                }
            }

            // HUD
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Score: " + player.getScore(), 20, 30);
            g.drawString("Bullets: " + player.getBullets(), 20, 55);
            g.drawString("Boosts: " + player.getBoost(), 20, 80);
        }
    }
    @Override
    public void preStep(StepEvent stepEvent) {
        Player player = currentLevel.getPlayer();
        if (player != null) {
            float y = Math.max(-5, Math.min(5, player.getPosition().y));
            System.out.println("Camera moving to: " + player.getPosition());
            this.setCentre(new Vec2(player.getPosition().x, player.getPosition().y));
        }
    }


    @Override
    public void postStep(StepEvent stepEvent) {
        // Unused for now
    }

}
