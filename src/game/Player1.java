package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.Graphics2D;

public class Player1 extends GameObject {
    private static final Shape playerShape = new BoxShape(0.5f, 1);
    private static final BodyImage imageRight = new BodyImage("data/player1_right.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/player1_left.png", 2f);
    private static final BodyImage imageUp = new BodyImage("data/player1_up.png", 2f);
    private static final BodyImage imageDown = new BodyImage("data/player1_down.png", 2f);

    private int score;
    private int lives;
    private BodyImage currentImage;
    private Vec2 lastDirection;

    public Player1(World world) {
        super(world, playerShape);
        this.score = 0;
        this.lives = 3;
        this.currentImage = imageRight;
        this.lastDirection = new Vec2(1, 0);
        addImage(currentImage);
    }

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

    @Override
    public void jump(float speed) {
        super.jump(speed);
        updatePlayerImage(new Vec2(0, 1));
    }

    public void updatePlayerImage(Vec2 direction) {
        if (!direction.equals(lastDirection)) {
            if (direction.x > 0) {
                currentImage = imageRight;
            } else if (direction.x < 0) {
                currentImage = imageLeft;
            } else if (direction.y > 0) {
                currentImage = imageUp;
            } else if (direction.y < 0) {
                currentImage = imageDown;
            }
            removeAllImages();
            addImage(currentImage);
            lastDirection = direction;
        }
    }

    public void draw(Graphics2D g) {
        Vec2 position = getPosition();
        int x = (int) position.x;
        int y = (int) position.y;
        Shape shape = getShape();
        if (shape instanceof BoxShape) {
            BoxShape box = (BoxShape) shape;
            float width = ((BoxShape)getShape()).halfWidth * 2;
            float height = ((BoxShape)getShape()).halfHeight * 2;


            g.drawRect(x - (int)(width/2), y - (int)(height/2), (int)width, (int)height);
        }
    }


    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        updatePlayerImage(position.sub(getPosition()));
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
