package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;

public class GameWorld extends World {
    private Player player;
    private List<Enemy> enemies;
    private List<HealthBar> enemyHealthBars;
    private boolean gameOver = false;
    private boolean levelCompleted = false;
    private Timer timer;
    private int winScore = 100;
    private String currentMessage = "";
    private int messageTimer = 0;
    private final Random random = new Random();
    private HealthBar playerHealthBar;

    public GameWorld() {
        super();
        this.setGravity(9.8f);

        // Ground
        Shape groundShape = new BoxShape(2000, 0.5f);
        StaticBody ground = new StaticBody(this, groundShape);
        ground.setPosition(new Vec2(0f, -12f));
        for (Fixture fixture : ground.getFixtureList()) {
            fixture.setDensity(0.1f); // density used for effect; not true friction
        }

        // Game setup
        createPlatforms();
        spawnPlayer();
        addEnemies();
        addPickups();

        // StepListener for game-wide checks
        this.addStepListener(new StepListener() {
            @Override
            public void preStep(StepEvent e) {
                updateMessage();
            }

            @Override
            public void postStep(StepEvent e) {}
        });
    }

    private void spawnPlayer() {
        player = new Player(this);
        player.setPosition(new Vec2(3, -9f));
        playerHealthBar = player.getHealthBar();
    }

    private void createPlatforms() {
        // Standard platforms
        Shape platformShape = new BoxShape(3.5f, 0.5f);
        Vec2[] positions = {
                new Vec2(0, -5f), new Vec2(8, 0f), new Vec2(16, -5f),
                new Vec2(40, -6f), new Vec2(50, -1f), new Vec2(60, 0f),
                new Vec2(100, -10f)
        };
        for (Vec2 pos : positions) {
            StaticBody platform = new StaticBody(this, platformShape);
            platform.setPosition(pos);
            setPlatformFriction(platform, 0.8f);
        }

        // Sloped platform
        StaticBody sloped = new StaticBody(this, new BoxShape(4f, 0.5f));
        sloped.setPosition(new Vec2(25, -3f));
        sloped.setAngle(0.3f);
        setPlatformFriction(sloped, 1.0f);

        // Walls
        Shape wallShape = new BoxShape(0.5f, 3f);
        StaticBody wall1 = new StaticBody(this, wallShape);
        wall1.setPosition(new Vec2(32, -8f));
        setPlatformFriction(wall1, 0.2f);
        StaticBody wall2 = new StaticBody(this, wallShape);
        wall2.setPosition(new Vec2(45, -3f));
        setPlatformFriction(wall2, 0.2f);

        // Floating island
        StaticBody islandBase = new StaticBody(this, platformShape);
        islandBase.setPosition(new Vec2(70, 3f));
        setPlatformFriction(islandBase, 0.8f);

        Shape smallPlatform = new BoxShape(1f, 0.5f);
        StaticBody islandLeft = new StaticBody(this, smallPlatform);
        islandLeft.setPosition(new Vec2(66, 2f));
        setPlatformFriction(islandLeft, 0.8f);
        StaticBody islandRight = new StaticBody(this, smallPlatform);
        islandRight.setPosition(new Vec2(74, 2f));
        setPlatformFriction(islandRight, 0.8f);

        // Stairs
        for (int i = 0; i < 5; i++) {
            StaticBody stair = new StaticBody(this, new BoxShape(1.0f, 0.5f));
            stair.setPosition(new Vec2(90 + (i * 2), -10 + (i * 2)));
            setPlatformFriction(stair, 0.6f);
        }
    }

    private void setPlatformFriction(StaticBody platform, float friction) {
        for (Fixture fixture : platform.getFixtureList()) {
            fixture.setDensity(friction); // using density to simulate slipperiness
        }
    }

    private void addPickups() {
        // Coins
        float[] coinData = {
                -6, -10f, 5, -3f, 20, -10f, 32, -10f, 45, -10f,
                60, -10f, 70, 5f, 80, 2f, 90, -10f, 95, -8f, 99, -8f
        };
        for (int i = 0; i < coinData.length; i += 2) {
            Pickup coin = new Pickup(this);
            coin.setPosition(new Vec2(coinData[i], coinData[i + 1]));
            coin.setGravityScale(0);
        }

        // Recovery
        float[][] recoveries = {{1, -4f}, {32, -2f}, {70, 6f}, {95, -5f}};
        for (float[] pos : recoveries) {
            Recovery r = new Recovery(this);
            r.setPosition(new Vec2(pos[0], pos[1]));
            r.setGravityScale(0);
        }

        // Boosts
        float[][] boosts = {{15, -3f}, {45, 2f}, {85, 3f}, {92, -6f}};
        for (float[] pos : boosts) {
            Boost b = new Boost(this);
            b.setPosition(new Vec2(pos[0], pos[1]));
        }

        // Bullets
        float[][] bullets = {{10, -3f}, {38, -4f}, {65, 5f}, {92, -5f}, {98, -8f}};
        for (float[] pos : bullets) {
            BulletPickup b = new BulletPickup(this);
            b.setPosition(new Vec2(pos[0], pos[1]));
            b.setGravityScale(0);
        }
    }

    private void addEnemies() {
        enemies = new ArrayList<>();
        enemyHealthBars = new ArrayList<>();

        float[][] enemyPositions = {
                {10, -9f},
                {40, -9f},
                {95, -9f}
        };

        for (float[] pos : enemyPositions) {
            Enemy enemy = new Enemy(this);
            enemy.setPosition(new Vec2(pos[0], pos[1]));
            enemies.add(enemy);
            enemyHealthBars.add(enemy.getHealthBar());
        }
    }

    // Game state
    public void checkWinCondition() {
        if (player.getScore() >= winScore) {
            showMessage("You have enough points to exit! Find the gate!");
        }
    }

    public void endGame(boolean completed) {
        if (timer != null) timer.cancel();
        this.gameOver = !completed;
        this.levelCompleted = completed;
        this.stop();
    }

    // Messages
    public void showMessage(String message) {
        this.currentMessage = message;
        this.messageTimer = 180;
    }

    public void clearMessage() {
        this.currentMessage = "";
        this.messageTimer = 0;
    }

    public void updateMessage() {
        if (messageTimer > 0) {
            messageTimer--;
            if (messageTimer <= 0) clearMessage();
        }
    }

    // Getters
    public Player getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
        if (gameOver) endGame(false);
    }

    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    public void setLevelCompleted(boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
        if (levelCompleted) endGame(true);
    }

    public int getWinScore() {
        return winScore;
    }

    public String getCurrentMessage() {
        return currentMessage;
    }

    public List<HealthBar> getEnemyHealthBars() {
        return enemyHealthBars;
    }

    public HealthBar getPlayerHealthBar() {
        return playerHealthBar;
    }
}
