package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.Graphics2D;

public class Player1 extends GameObject {
    private static final Shape playerShape = new BoxShape(0.5f, 1);


    private int score;
    private int lives;
    private BodyImage currentImage;
    private Vec2 lastDirection;




    @Override
    public void handleCollision(GameObject other) {
        if (other instanceof Collectible) {
            score += 10;
            other.destroy();
        } else if (other instanceof Enemy) {
            lives--;
            if (lives <= 0) {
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

    public void addScore(int amount) {
        this.score += amount;
    }

    @Override
    public void startWalking(float speed) {
        super.startWalking(speed);
        updatePlayerImage(speed > 0 ? new Vec2(1, 0) : new Vec2(-1, 0));
    }

    private void updatePlayerImage(Vec2 vec2) {
    }

    @Override
    public void jump(float speed) {
        super.jump(speed);
        updatePlayerImage(new Vec2(0, 1));
    }

    

    public void draw(Graphics2D g) {
        Vec2 position = getPosition();
        int x = (int) position.x;
        int y = (int) position.y;
        Shape shape = getShape();
        if (shape instanceof BoxShape) {
            BoxShape box = (BoxShape) shape;




        }
    }


    
   

    public void decrementLives() {
        lives--;
        if (lives <= 0) {
            destroy();
        }
    }

    public void resetPosition() {
        setPosition(new Vec2(0, 0));
        setLinearVelocity(new Vec2(0, 0));
    }

    public Shape getShape() {
        return playerShape;
    }
}
