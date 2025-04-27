package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Level1 extends Gamelevel {

    public Level1() {
        super();
        populateLevel();
    }

    @Override
    protected void populateLevel() {
        // Add extra platforms if needed
        addPlatform(new Vec2(-10, -5), new Vec2(6, 0.5f));
        addPlatform(new Vec2(10, 0), new Vec2(8, 0.5f));
        addPlatform(new Vec2(35, 5), new Vec2(5, 0.5f));
        addPlatform(new Vec2(60, 7), new Vec2(5, 0.5f));
        addPlatform(new Vec2(50, 9), new Vec2(5, 0.5f));


        // Create a working copy to randomly pick from
        List<Vec2> availablePositions = new ArrayList<>(getPlatformPositions());
        Collections.shuffle(availablePositions); // Randomize to avoid overlap

        int coinsToSpawn = Math.min(40, availablePositions.size());

        for (int i = 0; i < coinsToSpawn; i++) {
            Vec2 pos = availablePositions.remove(0); // Remove after using to prevent overlap
            Coin coin = new Coin(this, player);
            coin.setPosition(new Vec2(pos.x, pos.y + 1f)); // coin floats above the platform
        }
    }

    private void addPlatform(Vec2 position, Vec2 size) {
        new Platform(this, position, size);
        platformPositions.add(position); // inherited from Gamelevel
    }

    @Override
    public void checkWinCondition() {
        if (getPlayer().getScore() >= 100) {
            setGameOver(true);
            System.out.println("Level 1 complete!");
        }
    }
}
