package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Level3 extends Gamelevel {

    @Override
    protected void populateLevel() {
        // Boost pickups - placed at different heights and locations
        Boost boost1 = new Boost(this);
        boost1.setPosition(new Vec2(10, 3));

        Boost boost2 = new Boost(this);
        boost2.setPosition(new Vec2(30, 7));

        Boost boost3 = new Boost(this);
        boost3.setPosition(new Vec2(50, 5));

        // Double score pickups - spaced further apart and a little higher
        DoubleScorePickup ds1 = new DoubleScorePickup(this);
        ds1.setPosition(new Vec2(15, 10));

        DoubleScorePickup ds2 = new DoubleScorePickup(this);
        ds2.setPosition(new Vec2(35, 12));

        DoubleScorePickup ds3 = new DoubleScorePickup(this);
        ds3.setPosition(new Vec2(55, 14));

        // 20 coin pickups - spread along a path, slightly varying up and down
        for (int i = 0; i < 20; i++) {
            Pickup coin = new Pickup(this);
            float x = 5 + i * 3; // spread out horizontally
            float y = -4 + (i % 4); // cycle y between -4, -3, -2, -1
            coin.setPosition(new Vec2(x, y));
        }
    }

    @Override
    public void checkWinCondition() {
        if (getPlayer().getScore() >= 400 && !isGameOver()) {
            setGameOver(true);
        }
    }
}
