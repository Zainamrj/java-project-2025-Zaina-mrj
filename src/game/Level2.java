package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Level2 extends Gamelevel {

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

    private void addPlatform(Vec2 position, Vec2 size) {
        new Platform(this, position, size);
        platformPositions.add(position); // inherited from Gamelevel
    }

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

        if (player.getScore() >= 100 && allEnemiesDead) {
            setGameOver(true);
            System.out.println("Level 2 complete!");
        }
    }
}
