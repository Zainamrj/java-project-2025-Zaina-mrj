package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Level2 extends Gamelevel {

    @Override
    protected void populateLevel() {
        List<Vec2> availablePositions = new ArrayList<>(getPlatformPositions());
        Collections.shuffle(availablePositions); // Randomize platform order

        // === Coins above platforms ===
        for (int i = 0; i < 5 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = availablePositions.remove(0);
            Coin coin = new Coin(this, player);
            coin.setPosition(new Vec2(pos.x, pos.y + 1.0f));
        }

        // === Ground-based enemies with patrol ranges ===
        Vec2[] groundEnemySpawns = {
                new Vec2(5, -9), new Vec2(20, -9), new Vec2(35, -9), new Vec2(55, -9)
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
    }

    // ✅ Add this helper method
    private void addEnemyWithHealthBar(Vec2 position, float leftBound, float rightBound) {
        Enemy enemy = new Enemy(this, position, leftBound, rightBound);
        enemy.setGame(game);
        enemy.setPlayer(player);
        HealthBar enemyBar = new HealthBar(this, enemy, false);
        enemy.setHealthBar(enemyBar);
        enemies.add(enemy);
        enemyHealthBars.add(enemyBar);
    }

    @Override
    public void checkWinCondition() {
        if (player.getScore() >= 10) {
            setGameOver(true);
            System.out.println("Level 2 complete!");
        }
    }
}
