package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Level3 extends Gamelevel {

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

    @Override
    public void checkWinCondition() {
        boolean allEnemiesDead = enemies.stream().allMatch(enemy -> enemy.isDestroyed());

        if (player.getScore() >= 300 && allEnemiesDead) {
            setGameOver(true);
            System.out.println("Level 3 complete!");
        }
    }

    // Ensure to call this from a proper location where it continuously checks the condition
    public void update() {
        checkWinCondition();
        if (isGameOver()) {
            setGameOver(true);
        }
    }

}
