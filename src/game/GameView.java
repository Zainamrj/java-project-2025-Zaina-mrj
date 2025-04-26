package game;

import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.UserView;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;

public class GameView extends UserView implements StepListener {

    private Gamelevel currentLevel;
    private final int viewWidth;
    private final int viewHeight;
    private final Game game;

    private final Image level1Background;
    private final Image level2Background;
    private final Image level3Background;

    private final Image speakerOn;
    private final Image speakerOff;

    public GameView(Gamelevel level, Game game, int width, int height) {
        super(level, width, height);
        this.currentLevel = level;
        this.viewWidth = width;
        this.viewHeight = height;
        this.game = game;

        // Load icons
        speakerOn = new ImageIcon("data/speaker_on.png").getImage();
        speakerOff = new ImageIcon("data/speaker_off.png").getImage();

        // Load level backgrounds
        level1Background = new ImageIcon("data/background.jpg").getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        level2Background = new ImageIcon("data/bg2.jpg").getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        level3Background = new ImageIcon("data/bg3.jpg").getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();

                // Check if click is on the speaker icon
                if (mouseX >= 700 && mouseX <= 750 && mouseY >= 20 && mouseY <= 70) {
                    game.setMuted(!game.isMuted());
                    repaint(); // Refresh speaker icon
                }
            }
        });
    }

    public void setLevel(Gamelevel level) {
        if (currentLevel != null) {
            currentLevel.removeStepListener(this);
        }

        this.currentLevel = level;
        this.setWorld(level);
        level.addStepListener(this);
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        if (currentLevel instanceof Level1) {
            g.drawImage(level1Background, 0, 0, viewWidth, viewHeight, this);
        } else if (currentLevel instanceof Level2) {
            g.drawImage(level2Background, 0, 0, viewWidth, viewHeight, this);
        } else if (currentLevel instanceof Level3) {
            g.drawImage(level3Background, 0, 0, viewWidth, viewHeight, this);
        } else {
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, viewWidth, viewHeight);
        }
    }

    @Override
    protected void paintForeground(Graphics2D g) {

        Player player = currentLevel.getPlayer();
        if (player != null) {
            // Player health bar
            HealthBar playerBar = currentLevel.getPlayerHealthBar();
            if (playerBar != null) {
                Point2D.Float screenPos = worldToView(player.getPosition());
                playerBar.draw(g, screenPos.x - 20, screenPos.y - 40, 40, 5);
            }

            // Enemy health bars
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
            g.drawString("Boost Timer: " + player.getBoost(), 20, 80);
        }
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        Player player = currentLevel.getPlayer();
        if (player != null) {
            this.setCentre(new Vec2(player.getPosition().x, player.getPosition().y));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // Not used
    }
}
