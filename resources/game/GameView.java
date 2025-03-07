package game;
import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    private Image background;

    public GameView(MazeGame world, int width, int height) {
        super(world, width, height);
        background = new ImageIcon(getClass().getResource("/data/mazebg.png")).getImage();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);
    }
}
