package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents the second level (Level 2) of the Forest Escape game.
 *
 * <p>In Level 2, additional platforms are added, coins are scattered across platforms,
 * and ground-based patrolling enemies are introduced to increase difficulty.
 * The win condition requires collecting enough coins and defeating all enemies.</p>
 *
 * <p>Extends {@link Gamelevel} to inherit basic level functionality.</p>
 *
 * @author
 */

public class Level2 extends Gamelevel {

    /**
     * Populates Level 2 by adding platforms, coins, and ground enemies with patrol ranges.
     */
    @Override
    protected void populateLevel() {

        addPlatform(new Vec2(-10, -5), new Vec2(6, 0.5f));
        addPlatform(new Vec2(10, 0), new Vec2(8, 0.5f));
        addPlatform(new Vec2(45, 5), new Vec2(5, 0.5f));
        addPlatform(new Vec2(60, 7), new Vec2(5, 0.5f));
        addPlatform(new Vec2(70, 9), new Vec2(5, 0.5f));
        addPlatform(new Vec2(-30, -5), new Vec2(6, 0.5f));
        addPlatform(new Vec2(65, 0), new Vec2(8, 0.5f));
        addPlatform(new Vec2(5, 5), new Vec2(5, 0.5f));
        addPlatform(new Vec2(100, 7), new Vec2(5, 0.5f));
        addPlatform(new Vec2(120, 9), new Vec2(5, 0.5f));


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
                new Vec2((int)(1+Math.random()*40), -9),
                new Vec2((int)(1+Math.random()*40), -9),
                new Vec2((int)(45+Math.random()*20), -9),
                new Vec2((int)(45+Math.random()*20), -9)
        };

        for (Vec2 pos : groundEnemySpawns) {
            addEnemyWithHealthBar(pos, pos.x - 2f, pos.x + 2f);
        }

   }


    /**
     * Adds a static platform at the specified position and size.
     *
     * @param position the Vec2 position to place the platform
     * @param size the Vec2 size (width, height) of the platform
     */
   private void addPlatform(Vec2 position, Vec2 size) {
        new Platform(this, position, size);
        platformPositions.add(position); // inherited from Gamelevel
    }

    /**
     * Adds a ground enemy with a health bar and sets its patrol boundaries.
     *
     * @param position the spawn position of the enemy
     * @param leftBound the left boundary of enemy patrol
     * @param rightBound the right boundary of enemy patrol
     */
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
     * Checks the win condition for Level 2.
     * <p>The player must have collected at least 100 score points and defeated all enemies to complete the level.</p>
     */
    @Override
    public void checkWinCondition() {
        boolean allEnemiesDead = enemies.stream().allMatch(enemy -> enemy.isDestroyed());

        if (player.getScore() >= 100 && allEnemiesDead) {
            setGameOver(true);
            System.out.println("Level 2 complete!");
        }
    }
}
