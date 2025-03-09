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

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.gameWorld = world;
        this.player = world.getPlayer();
        this.width = width;
        this.height = height;
        world.addStepListener(this);

        ImageIcon originalIcon = new ImageIcon("data/Background.png");
        background = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
            }
        });
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        int bgPos = (int) (-player.getPosition().x * 0.5) % width;
        g.drawImage(background, bgPos, 0, width, height, this);
        g.drawImage(background, bgPos + width, 0, width, height, this);
        g.drawImage(background, bgPos - width, 0, width, height, this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 150));
        g.fillRect(10, 10, 200, 180);

        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + player.getScore(), 20, 40);
        g.drawString("Lives: " + player.getLives(), 20, 70);
        g.drawString("Boost: " + player.getBoost(), 20, 100);
        g.drawString("Bullets: " + player.getBullets(), 20, 130);
        g.drawString("Time: " + gameWorld.getTimeRemaining(), 20, 160);
    }

    @Override
    public void preStep(StepEvent stepEvent) {}

    @Override
    public void postStep(StepEvent stepEvent) {}
}