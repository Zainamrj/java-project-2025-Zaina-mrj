package game;

import city.cs.engine.UserView;

import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    private Image backgroundImage;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        // Load the background image
        backgroundImage = new ImageIcon("data/background.png").getImage();
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(backgroundImage, 0, 0, this.getWidth(), this.getHeight(), this);
    }

    @Override
    protected void paintForeground(Graphics2D g) {
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);}
}
