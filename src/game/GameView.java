package game;
import city.cs.engine.UserView;
import javax.swing.*;
import java.awt.*;

public  class GameView extends UserView implements game.override {
    private Image background;

    public GameView(GameWorld world, int width, int height) {
        super(world, width, height);
        background = new ImageIcon("data/background.png").getImage();

        // Debugging print
        //if (background == null) {
           // System.out.println("Background image failed to load!");
        //} else {
            //System.out.println("Background image loaded successfully!");
        }

    @Override
    public void paintComponent(Graphics2D g) {

    }
}




        // Debugging: Fill the screen with black g.setColor(Color.BLACK); g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Draw the background image if it exists
        //if (background != null) {
            //g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);}




