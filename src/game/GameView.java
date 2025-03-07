package game;
import city.cs.engine.UserView;
import javax.swing.*;

import java.awt.*;

public class GameView extends UserView {
    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
    }
    private Image background;{
        background = new ImageIcon("data/university.gif").getImage();
    }
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, 0, 0, this);
    }
}
