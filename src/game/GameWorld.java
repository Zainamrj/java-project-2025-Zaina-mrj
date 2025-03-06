package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

class GameWorld extends World {

    private Player student;

    public GameWorld() {
        super();

        // Add the player at the start position
        Player player = new Player(this);
        Player.setPosition(new Vec2(-8, -5)); // Set player’s start position
    }

    public Player getPlayer() {
        return student;
    }
}

