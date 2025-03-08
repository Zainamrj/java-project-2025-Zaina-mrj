package game;
import city.cs.engine.*;

public class Player1 extends GameObject {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage image = new BodyImage("data/player1.png", 2f);

    private int score;
    private int lives;

    public Player1(World world) {
        super(world, playerShape);
        addImage(image);
        this.score = 0;
        this.lives = 3;
    }

    @Override
    public void handleCollision(GameObject other) {
        if (other instanceof Collectible) {
            score += 10;
            other.destroy();
        } else if (other instanceof Enemy) {
            lives--;
            if (lives <= 0) {
                // Game over logic
                destroy();
            }
        }
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    // ... other methods remain the same
}
