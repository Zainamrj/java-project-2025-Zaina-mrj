package game;
import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;

public  class GameView extends UserView {
    private Image background;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        background = new ImageIcon("data/background.png").getImage();


    }

    @Override
    public void paintComponent(Graphics g) {
        g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);
    }


}
