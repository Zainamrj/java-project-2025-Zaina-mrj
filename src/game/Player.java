package game;

import city.cs.engine.*;

public class Player extends Walker {
    private static final Shape playerShape = new BoxShape(1, 1);
    private static final BodyImage playerImage = new BodyImage("data/player.png", 2);

    public Player(World world) {
        super(world, playerShape);
        addImage(playerImage);
    }
}

