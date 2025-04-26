package game;

import org.jbox2d.common.Vec2;
import java.util.ArrayList;
import java.util.List;

public class Level1 extends Gamelevel {

    //private final List<Vec2> platformPositions = new ArrayList<>();


    public Level1() {
        super();
        populateLevel();
    }

    @Override
    protected void populateLevel() {
        // Add extra platforms if needed
        addPlatform(new Vec2(-10, -5), new Vec2(6, 0.5f));
        addPlatform(new Vec2(10, 0), new Vec2(8, 0.5f));

        // Create a working copy to randomly pick from
        List<Vec2> availablePositions = new ArrayList<>(getPlatformPositions());

        for (int i = 0; i < 20 && !availablePositions.isEmpty(); i++) {
            Vec2 pos = getRandomAndRemove(availablePositions);
            Coin coin = new Coin(this, player);
            coin.setPosition(new Vec2(pos.x, pos.y + 1f)); // coin floats above the platform
        }

        // No enemies in Level 1
    }

    private void addPlatform(Vec2 position, Vec2 size) {
        new Platform(this, position, size);
        platformPositions.add(position); // use inherited field
    }

    private Vec2 getRandomAndRemove(List<Vec2> positions) {
        int index = (int) (Math.random() * positions.size());
        return positions.remove(index);
    }

    @Override
    public void checkWinCondition() {
        if (getPlayer().getScore() >= 10) {
            setGameOver(true);
            System.out.println("Level 1 complete!");
        }
    }
}
