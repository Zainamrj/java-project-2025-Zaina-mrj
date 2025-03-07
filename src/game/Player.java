package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Player extends DynamicBody {
    private static final Shape playerShape = new BoxShape(1, 2);
    private static final BodyImage playerImage = new BodyImage("data/character1.png", 4f);

    public Player(World world, Vec2 startPosition) {
        super(world, playerShape);
        addImage(playerImage);
        setPosition(startPosition);
    }
}






