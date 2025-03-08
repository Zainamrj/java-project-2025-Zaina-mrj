package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {

    private Player1 player1;

    public GameWorld() {
        super();

        // make the ground
        Shape shape = new BoxShape(11, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));

        // make the character
        player1 = new Player1(this);
        player1.setPosition(new Vec2(0, 0));

        // Add Platforms
        Platform platform1 = new Platform(this, -5, -5);
        Platform platform2 = new Platform(this, 3, -2);
        Platform platform3 = new Platform(this, -8, 1);

    }

    // Add a getter method for the player
    public Player1 getPlayer() {
        return player1;
    }
}

