package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * Represents the first level (Level 1) of the Forest Escape game.
 *
 * <p>In this level, additional platforms and coins are placed randomly across the stage.
 * The player needs to collect coins to meet the winning condition.</p>
 *
 * <p>The win condition is based on the player achieving a minimum score.</p>
 *
 * <p>Extends {@link Gamelevel} to inherit base level functionality.</p>
 *
 * @author
 */

public class Level1 extends Gamelevel {

    /**
     * Constructs Level 1, initializing the level setup and populating it with objects.
     */

    public Level1() {
        super();
        populateLevel();
    }

    /**
     * Populates the level with platforms and coins.
     *
     * <p>Extra platforms are added at fixed locations, and coins are randomly distributed
     * on available platform positions. Coins are placed slightly above platforms to float visually.</p>
     */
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

    /**
     * Checks if the win condition is met for Level 1.
     * <p>If the player's score reaches or exceeds 100, the level is marked as completed.</p>
     */
    @Override
    public void checkWinCondition() {
        if (getPlayer().getScore() >= 100) {
            setGameOver(true);
            System.out.println("Level 1 complete!");
        }
    }
}
