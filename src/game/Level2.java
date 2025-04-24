package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.List;

public class Level2 extends Gamelevel {

    @Override
    protected void populateLevel() {
        // Use the platforms defined in Gamelevel
        List<Vec2> availablePositions = new ArrayList<>(getPlatformPositions());

        for (int i = 0; i < 5 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = getRandomAndRemove(availablePositions);
            Coin coin = new Coin(this, player);
            coin.setPosition(new Vec2(pos.x, pos.y + 1.0f));
        }

        for (int i = 0; i < 3 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = getRandomAndRemove(availablePositions);
            float patrolRange = 2.0f; // enemy will patrol 2 units left/right from spawn point
            Enemy enemy = new Enemy(this, pos, pos.x - patrolRange, pos.x + patrolRange);
            addEnemyWithHealthBar(enemy);
        }

    }

    private Vec2 getRandomAndRemove(List<Vec2> list) {
        int index = (int)(Math.random() * list.size());
        return list.remove(index);
    }

    @Override
    public void checkWinCondition() {
        if (player.getScore() >= 150) {
            setGameOver(true);
            System.out.println("Level 2 complete!");
        }
    }
}
