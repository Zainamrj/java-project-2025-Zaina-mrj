package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import city.cs.engine.World;

import java.util.List;


public class GameWorld extends World {


    public GameWorld() {
        super();

        // make the ground
        Shape shape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));

        // make the character
        Player1 player1 = new Player1(this);
        player1.setPosition(new Vec2(7, -9));
        this.getDynamicBodies();

    }

    public List<DynamicBody> getDynamicBodies() {
        return;   }


    public void addBody(Player1 player) {
    }
}
