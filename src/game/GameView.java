package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.awt.*;
import javax.swing.*;


public class GameView extends UserView implements StepListener {

    private Player player;

    private Image background = new ImageIcon("data/Background.png").getImage();
    private Image heartIcon = new ImageIcon("data/heart.gif").getImage();
    private Image berryIconIcon = new ImageIcon("data/moneybag.pgif").getImage();


    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        this.player = player;
        world.addStepListener(this);
    }

    // ovverides the superclass method to draw a background form an image
    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0 - (int) player.getPosition().x, 0, this);
        g.drawImage(background, background.getWidth(this) - (int) player.getPosition().x, 0, this);
        g.drawImage(background, 2 * background.getWidth(this) - (int) player.getPosition().x, 0, this);

    }

    @Override
    protected void paintForeground(Graphics2D g) {
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Berries:" + player.getCoins(), 20, 40);
        g.drawString("Lives:" + player.getLives(), 20, 60);
        g.drawString(":" + player.getBoost(), 20, 80);


        int heartSize = 30;
        for (int i = 0; i < player.getLives(); i++) {
            g.drawImage(heartIcon, 20 + (i * (heartSize + 5)), 90, heartSize, heartSize, this);
        }

        int CoinSize = 30;
        for (int i = 0; i < player.getCoins(); i++) {
            g.drawImage(berryIconIcon, 30 + (i * (CoinSize + 5)), 120, CoinSize, CoinSize, this);
        }

        if (player.getLives() == 0) {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Game Over", 150, 200);
            getWorld().stop();
        }

        //if (player.isLevelCompleted()) {
            //g.setColor(Color.GREEN);
            //g.setFont(new Font("Arial", Font.BOLD, 30));
           // g.drawString("Congratulations! Level Completed!", 150, 200);
            //getWorld().stop();

        //}

    }


    @Override
    public void preStep(StepEvent stepEvent) {
        float y = this.getCentre().y;
        this.setCentre(new Vec2(player.getPosition().x, y));


    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }
}





