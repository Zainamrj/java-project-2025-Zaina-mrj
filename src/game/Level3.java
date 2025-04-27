package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents the third and final level (Level 3) of the Forest Escape game.
 *
 * <p>Level 3 introduces more complexity by adding coins, platform enemies, ground enemies,
 * boost pickups, and double-score pickups. The player must collect coins, manage power-ups,
 * and defeat all enemies to complete the level.</p>
 *
 * <p>Extends {@link Gamelevel} to inherit base game level functionality.</p>
 *
 * @author
 */

public class Level3 extends Gamelevel {



    /**
     * Populates Level 3 by placing coins, enemies, boost pickups,
     * double score pickups, and ground pickups across the world.
     */
    @Override
    protected void populateLevel() {



        List<Vec2> availablePositions = new ArrayList<>(getPlatformPositions());
        Collections.shuffle(availablePositions); // Randomize platform order



        // === Coins above platforms ===
        for (int i = 0; i < 20 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = availablePositions.remove(0);
            Coin coin = new Coin(this, player);
            coin.setPosition(new Vec2(pos.x, pos.y + 1.0f));
        }

        // === Ground-based enemies with patrol ranges ===
        Vec2[] groundEnemySpawns = {
                new Vec2(5, -9),
                new Vec2(20, -9),
                new Vec2(40, -9)
        };

        for (Vec2 pos : groundEnemySpawns) {
            addEnemyWithHealthBar(pos, pos.x - 2f, pos.x + 2f);
        }

        // === Platform-based enemies (spawned ON platforms) ===
        for (int i = 0; i < 3 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = availablePositions.remove(0);
            Vec2 groundedPos = new Vec2(pos.x, pos.y + 1.0f); // Sit just on platform
            addEnemyWithHealthBar(groundedPos, pos.x - 1.5f, pos.x + 1.5f);
        }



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

        // 30 coin pickups - spread along a path, slightly varying up and down
        for (int i = 0; i < 30; i++) {
            Pickup coin = new Pickup(this);
            float x = 5 + i * 3; // spread out horizontally
            float y = -4 + (i % 4); // cycle y between -4, -3, -2, -1
            coin.setPosition(new Vec2(x, y));
        }
    }

    /**
     * Adds a new enemy with an attached health bar to the world,
     * and sets patrol range between left and right boundaries.
     *
     * @param position the starting position of the enemy
     * @param leftBound the left boundary of the enemy patrol
     * @param rightBound the right boundary of the enemy patrol
     */
    // ✅ Helper method
    private void addEnemyWithHealthBar(Vec2 position, float leftBound, float rightBound) {
        Enemy enemy = new Enemy(this, position, leftBound, rightBound);
        enemy.setGame(game);
        enemy.setPlayer(player);
        HealthBar enemyBar = new HealthBar(this, enemy, false);
        enemy.setHealthBar(enemyBar);
        enemies.add(enemy);
        enemyHealthBars.add(enemyBar);
    }

    /**
     * Checks the win condition for Level 3.
     * <p>The player must collect at least 300 score points and defeat all enemies to complete the level.</p>
     */
    @Override
    public void checkWinCondition() {
        boolean allEnemiesDead = enemies.stream().allMatch(enemy -> enemy.isDestroyed());

        if (player.getScore() >= 300 && allEnemiesDead) {
            setGameOver(true);
            System.out.println("Level 3 complete!");
        }
    }

    /**
     * Updates the level state, checking for the win condition and setting game over if completed.
     */
    public void update() {
        checkWinCondition();
        if (isGameOver()) {
            setGameOver(true);
        }
    }

}
