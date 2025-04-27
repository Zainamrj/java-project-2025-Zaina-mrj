package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class Gamelevel extends World  {
    protected Player player;
    private HealthBar playerHealthBar;
    protected Game game;
    private boolean gameOver = false;
    private final Queue<Runnable> actionQueue = new ConcurrentLinkedQueue<>();
    protected int requiredScore = 0;

    protected List<Enemy> enemies = new ArrayList<>();
    protected List<HealthBar> enemyHealthBars = new ArrayList<>();
    protected List<Vec2> platformPositions = new ArrayList<>(Arrays.asList(
            new Vec2(0, -5f), new Vec2(8, 0f), new Vec2(16, -5f),
            new Vec2(40, -6f), new Vec2(50, -1f), new Vec2(60, 0f),
            new Vec2(100, -10f)
    ));

    private long startTime;

    public void startLevelTimer() {
        startTime = System.currentTimeMillis();
    }

    public int getLevelTimeInSeconds() {
        long now = System.currentTimeMillis();
        long elapsedMillis = now - startTime;
        return (int) (elapsedMillis / 1000); // convert milliseconds to seconds
    }

    private final List<Runnable> actions = new ArrayList<>();

    public void addAction(Runnable action) {
        actions.add(action);
    }

    private boolean levelCompleted = false;




    public Gamelevel() {
        super();
        this.setGravity(9.8f);

        createGround();
        createPlatforms();

        player = new Player(this);
        player.setPosition(new Vec2(3, -9f));
        playerHealthBar = player.getHealthBar();

        this.addStepListener(healthBarUpdater);
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Player getPlayer() {
        return player;
    }

    public HealthBar getPlayerHealthBar() {
        return playerHealthBar;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<HealthBar> getEnemyHealthBars() {
        return enemyHealthBars;
    }

    public void setGameOver(boolean playerWon) {
        gameOver = true;
        if (playerWon) {
            System.out.println("Level completed! Transitioning to next level...");
            game.goToNextLevel();
        } else {
            System.out.println("Game Over!");
            this.stop();
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public abstract void checkWinCondition();
    protected abstract void populateLevel();

    protected void createGround() {
        Shape shape = new BoxShape(2000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12f));
        for (Fixture fixture : ground.getFixtureList()) {
            fixture.setDensity(0.1f);
        }
    }

    protected void createPlatforms() {
        Shape platformShape = new BoxShape(3.5f, 0.5f);

        for (Vec2 pos : platformPositions) {
            StaticBody platform = new PlatformBody(this, platformShape);
            platform.setPosition(pos);
            setPlatformFriction(platform, 0.8f);
        }

        StaticBody slopedPlatform = new PlatformBody(this, new BoxShape(4f, 0.5f));
        slopedPlatform.setPosition(new Vec2(25, -3f));
        slopedPlatform.setAngle(0.3f);
        setPlatformFriction(slopedPlatform, 1.0f);

        StaticBody wall1 = new PlatformBody(this, new BoxShape(0.5f, 3f));
        wall1.setPosition(new Vec2(32, -8f));
        setPlatformFriction(wall1, 0.2f);


        StaticBody wall2 = new PlatformBody(this, new BoxShape(0.5f, 3f));
        wall2.setPosition(new Vec2(45, -3f));
        setPlatformFriction(wall2, 0.2f);

        StaticBody islandBase = new PlatformBody(this, platformShape);
        islandBase.setPosition(new Vec2(70, 3f));
        setPlatformFriction(islandBase, 0.8f);

        StaticBody islandLeft = new PlatformBody(this, new BoxShape(1f, 0.5f));
        islandLeft.setPosition(new Vec2(66, 2f));
        setPlatformFriction(islandLeft, 0.8f);

        StaticBody islandRight = new PlatformBody(this, new BoxShape(1f, 0.5f));
        islandRight.setPosition(new Vec2(74, 2f));
        setPlatformFriction(islandRight, 0.8f);

        for (int i = 0; i < 5; i++) {
            StaticBody stair = new PlatformBody(this, new BoxShape(1f, 0.5f));
            stair.setPosition(new Vec2(90 + (i * 2), -10 + (i * 2)));
            setPlatformFriction(stair, 0.6f);
        }
    }

    protected void setPlatformFriction(StaticBody platform, float friction) {
        for (Fixture fixture : platform.getFixtureList()) {
            fixture.setDensity(friction);
        }
    }

    public void removeEnemy(Enemy enemy) {
        enemies.remove(enemy);
        if (enemy.getHealthBar() != null) {
            enemyHealthBars.remove(enemy.getHealthBar());
        }
    }

    public List<Vec2> getPlatformPositions() {
        return new ArrayList<>(platformPositions);
    }

    private final StepListener healthBarUpdater = new StepListener() {
        @Override
        public void preStep(StepEvent stepEvent) {
            if (playerHealthBar != null) {
                playerHealthBar.updatePosition();
            }
            for (Enemy e : enemies) {
                if (e.getHealthBar() != null) {
                    e.getHealthBar().updatePosition();
                }
            }
        }

        @Override
        public void postStep(StepEvent e) {
            List<Runnable> copy = new ArrayList<>(actions);
            actions.clear();
            for (Runnable r : copy) {
                r.run(); // ✅ THIS runs the bullet creation
            }
        }
    };
}

