package game;

import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    private GameWorld world;
    private Image backgroundImage;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.world = world;
        backgroundImage = new ImageIcon("data/background.png").getImage();
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + world.getPlayer().getScore(), 20, 30);
        g.drawString("Lives: " + world.getPlayer().getLives(), 20, 60);

        int health = world.getPlayer().getHealth();
        g.setColor(Color.RED);
        g.fillRect(20, 70, 100, 20);
        g.setColor(Color.GREEN);
        g.fillRect(20, 70, health, 20);
        g.setColor(Color.WHITE);
        g.drawRect(20, 70, 100, 20);

        world.getPlayer().draw(g);

        for (Enemy enemy : world.getEnemies()) {
            enemy.draw(g);
        }
        for (Collectible collectible : world.getCollectibles()) {
            collectible.draw(g);
        }
    }
}
