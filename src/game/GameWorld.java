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
    private Random random = new Random();
    private HealthBar playerHealthBar;

    public GameWorld() {
        super();

        this.setGravity(9.8f);

        Shape shape = new BoxShape(2000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12f));
        for (Fixture fixture : ground.getFixtureList()) {
            fixture.setDensity(0.1f);
        }

        createPlatforms();

        player = new Player(this);
        player.setPosition(new Vec2(3, -9f));
        playerHealthBar = player.getHealthBar();

        enemies = new ArrayList<>();
        enemyHealthBars = new ArrayList<>();
        addEnemies(); // ✅ Correct usage

        addPickups();

        this.addStepListener(new StepListener() {
            @Override
            public void preStep(StepEvent stepEvent) {
                updateMessage(); // Removed updateHealthBars()
            }

            @Override
            public void postStep(StepEvent stepEvent) {}
        });
    }


    private void createPlatforms() {
        Shape platformShape = new BoxShape(3.5f, 0.5f);

        StaticBody[] platforms = {
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape),
                new StaticBody(this, platformShape)
        };

        Vec2[] positions = {
                new Vec2(0, -5f), new Vec2(8, 0f), new Vec2(16, -5f),
                new Vec2(40, -6f), new Vec2(50, -1f), new Vec2(60, 0f),
                new Vec2(100, -10f)
        };

        for (int i = 0; i < platforms.length; i++) {
            platforms[i].setPosition(positions[i]);
            setPlatformFriction(platforms[i], 0.8f);
        }

        Shape slopedPlatformShape = new BoxShape(4f, 0.5f);
        StaticBody slopedPlatform = new StaticBody(this, slopedPlatformShape);
        slopedPlatform.setPosition(new Vec2(25, -3f));
        slopedPlatform.setAngle(0.3f);
        setPlatformFriction(slopedPlatform, 1.0f);

        Shape wallShape = new BoxShape(0.5f, 3f);
        StaticBody wall1 = new StaticBody(this, wallShape);
        wall1.setPosition(new Vec2(32, -8f));
        setPlatformFriction(wall1, 0.2f);
        StaticBody wall2 = new StaticBody(this, wallShape);
        wall2.setPosition(new Vec2(45, -3f));
        setPlatformFriction(wall2, 0.2f);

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

        for (int i = 0; i < 5; i++) {
            StaticBody stair = new StaticBody(this, new BoxShape(1.0f, 0.5f));
            stair.setPosition(new Vec2(90 + (i * 2), -10 + (i * 2)));
            setPlatformFriction(stair, 0.6f);
        }
    }

    private void setPlatformFriction(StaticBody platform, float friction) {
        for (Fixture fixture : platform.getFixtureList()) {
            fixture.setDensity(friction); // Friction isn't really set by density, but we'll keep this per original code
        }
    }

    private void addPickups() {
        float[] coinPositions = {
                -6, -10f, 5, -3f, 20, -10f, 32, -10f, 45, -10f,
                60, -10f, 70, 5f, 80, 2f, 90, -10f, 95, -8f, 99, -8f
        };
        for (int i = 0; i < coinPositions.length; i += 2) {
            Pickup coin = new Pickup(this);
            coin.setPosition(new Vec2(coinPositions[i], coinPositions[i + 1]));
            coin.setGravityScale(0);
        }

        float[][] livePositions = {{1, -4f}, {32, -2f}, {70, 6f}, {95, -5f}};
        for (float[] pos : livePositions) {
            Recovery live = new Recovery(this);
            live.setPosition(new Vec2(pos[0], pos[1]));
            live.setGravityScale(0);
        }

        float[][] boostPositions = {{15, -3f}, {45, 2f}, {85, 3f}, {92, -6f}};
        for (float[] pos : boostPositions) {
            Boost speedBoost = new Boost(this);
            speedBoost.setPosition(new Vec2(pos[0], pos[1]));
        }

        float[][] bulletPositions = {{10, -3f}, {38, -4f}, {65, 5f}, {92, -5f}, {98, -8f}};
        for (float[] pos : bulletPositions) {
            BulletPickup bullet = new BulletPickup(this);
            bullet.setPosition(new Vec2(pos[0], pos[1]));
            bullet.setGravityScale(0);
        }
    }

    private void addEnemies() {
        float[][] enemyPositions = {
                {10, -9f},
                {40, -9f},
                {110, -9f}
        };

        for (float[] pos : enemyPositions) {
            Enemy enemy = new Enemy(this);
            enemy.setPosition(new Vec2(pos[0], pos[1]));
            enemies.add(enemy);

            HealthBar enemyHealthBar = enemy.getHealthBar();
            enemyHealthBars.add(enemyHealthBar);
        }
    }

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
        if (gameOver) {
            endGame(false);
        }
    }

    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    public void setLevelCompleted(boolean levelCompleted) {
        this.levelCompleted = levelCompleted;
        if (levelCompleted) {
            endGame(true);
        }
    }

    public int getWinScore() {
        return winScore;
    }

    public String getCurrentMessage() {
        return currentMessage;
    }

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
            if (messageTimer <= 0) {
                clearMessage();
            }
        }
    }
    public void checkWinCondition() {
        if (player.getScore() >= winScore && !levelCompleted) {
            setLevelCompleted(true); // Trigger win
            showMessage("Level Complete!"); // Optional visual message
        }
    }





    public void endGame(boolean completed) {
        if (timer != null) {
            timer.cancel();
        }

        this.gameOver = !completed;
        this.levelCompleted = completed;
        this.stop();
    }

    public List<HealthBar> getEnemyHealthBars() {
        return enemyHealthBars;
    }

    public HealthBar getPlayerHealthBar() {
        return playerHealthBar;
    }



}
