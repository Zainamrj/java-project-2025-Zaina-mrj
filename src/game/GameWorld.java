package game;

import city.cs.engine.*;
import javax.swing.Timer;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {
    private Player player;
    private boolean gameOver = false;
    private boolean levelCompleted = false;
    private TimeHandler timeHandler;
    private Timer timer;
    private int winScore = 100; // Score needed to win the game
    private String currentMessage = "";
    private int messageTimer = 0;
    private ExitGate exitGate;

    public GameWorld() {
        super();

        // Configure world physics for smoother gameplay
        this.setGravity(9.8f); // Standard gravity

        // Ground with better friction
        Shape shape = new BoxShape(2000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12f));
        // Make ground less slippery
        for (Fixture fixture : ground.getFixtureList()) {
            fixture.setDensity(0.8f);
            fixture.setDensity(0.1f);
        }

        // Create various platform types
        createPlatforms();

        // Player
        this.player = new Player(this);
        player.setPosition(new Vec2(3, -9f));

        // Add collectible items
        addPickups();

        // Add enemies
        addEnemies();

        // Add exit gate at the end of level
        exitGate = new ExitGate(this, new Vec2(100, -8f));

        // Set up game timer (update every second)
        timeHandler = new TimeHandler(this);
        timer = new Timer(1000, timeHandler);
        timer.setInitialDelay(1000);
        timer.start();

        // Show initial controls message
        showMessage("Use WASD/Arrows to move, Space to jump, Ctrl/S to shoot!");
    }

    private void createPlatforms() {
        // Standard horizontal platforms with better friction
        Shape platformShape = new BoxShape(3.5f, 0.5f);

        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(0, -5f));
        setPlatformFriction(platform1, 0.8f);

        StaticBody platform2 = new StaticBody(this, platformShape);
        platform2.setPosition(new Vec2(8, 0f));
        setPlatformFriction(platform2, 0.8f);

        StaticBody platform3 = new StaticBody(this, platformShape);
        platform3.setPosition(new Vec2(16, -5f));
        setPlatformFriction(platform3, 0.8f);

        StaticBody platform4 = new StaticBody(this, platformShape);
        platform4.setPosition(new Vec2(40, -6f));
        setPlatformFriction(platform4, 0.8f);

        StaticBody platform5 = new StaticBody(this, platformShape);
        platform5.setPosition(new Vec2(50, -1f));
        setPlatformFriction(platform5, 0.8f);

        StaticBody platform6 = new StaticBody(this, platformShape);
        platform6.setPosition(new Vec2(60, 0f));
        setPlatformFriction(platform6, 0.8f);

        // Final platform for exit gate
        StaticBody finalPlatform = new StaticBody(this, platformShape);
        finalPlatform.setPosition(new Vec2(100, -10f));
        setPlatformFriction(finalPlatform, 0.8f);

        // Sloped platform (rotated)
        Shape slopedPlatformShape = new BoxShape(4f, 0.5f);
        StaticBody slopedPlatform = new StaticBody(this, slopedPlatformShape);
        slopedPlatform.setPosition(new Vec2(25, -3f));
        slopedPlatform.setAngle(0.3f); // Slightly rotated
        setPlatformFriction(slopedPlatform, 1.0f); // Higher friction for slopes

        // Vertical platforms (walls)
        Shape wallShape = new BoxShape(0.5f, 3f);
        StaticBody wall1 = new StaticBody(this, wallShape);
        wall1.setPosition(new Vec2(32, -8f));
        setPlatformFriction(wall1, 0.2f); // Low friction for walls

        StaticBody wall2 = new StaticBody(this, wallShape);
        wall2.setPosition(new Vec2(45, -3f));
        setPlatformFriction(wall2, 0.2f); // Low friction for walls

        // Floating island (combination of platforms)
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

        // Custom platform using the Platform class
        Platform customPlatform = new Platform(this, new Vec2(85, 0f));

        // Stairs-like platforms
        for (int i = 0; i < 5; i++) {
            StaticBody stair = new StaticBody(this, new BoxShape(1.0f, 0.5f));
            stair.setPosition(new Vec2(90 + (i * 2), -10 + (i * 2)));
            setPlatformFriction(stair, 0.8f);
        }
    }

    // Helper method to set platform friction
    private void setPlatformFriction(StaticBody platform, float friction) {
        for (Fixture fixture : platform.getFixtureList()) {
            fixture.setDensity(friction);
            fixture.setDensity(0.0f); // No bounce
        }
    }

    private void addPickups() {
        // Coins at different locations
        float[] coinPositions = {
                -6, -10f,   // x, y coordinates
                5, -3f,
                20, -10f,
                32, -10f,
                45, -10f,
                60, -10f,
                70, 5f,
                80, 2f,
                90, -10f,
                95, -8f,     // Added near the exit
                99, -8f      // Added near the exit
        };

        for (int i = 0; i < coinPositions.length; i += 2) {
            Pickup coin = new Pickup(this);
            coin.setPosition(new Vec2(coinPositions[i], coinPositions[i+1]));
            coin.setGravityScale(0);
        }

        // Recovery items (hearts)
        float[][] livePositions = {
                {1, -4f},
                {32, -2f},
                {70, 6f},
                {95, -5f}    // Added near end
        };

        for (float[] pos : livePositions) {
            Recovery live = new Recovery(this);
            live.setPosition(new Vec2(pos[0], pos[1]));
            live.setGravityScale(0);
        }

        // Speed boosts
        float[][] boostPositions = {
                {15, -3f},
                {45, 2f},
                {85, 3f},
                {92, -6f}    // Added near end
        };

        for (float[] pos : boostPositions) {
            Boost speedBoost = new Boost(this);
            speedBoost.setPosition(new Vec2(pos[0], pos[1]));
        }

        // Bullet pickups
        float[][] bulletPositions = {
                {10, -3f},
                {38, -4f},
                {65, 5f},
                {92, -5f},
                {98, -8f}    // Added near end
        };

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
                {65, -9f},
                {75, 5f},
                {95, -9f}    // Added near end to guard exit
        };

        for (float[] pos : enemyPositions) {
            Enemy enemy = new Enemy(this);
            enemy.setPosition(new Vec2(pos[0], pos[1]));
        }
    }

    public Player getPlayer() {
        return player;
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

    public int getTimeRemaining() {
        return timeHandler.getTimeRemaining();
    }

    public int getWinScore() {
        return winScore;
    }

    public String getCurrentMessage() {
        return currentMessage;
    }

    public void showMessage(String message) {
        this.currentMessage = message;
        this.messageTimer = 180; // Show message for 3 seconds (60 steps = 1 second)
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

    /**
     * Check if player has enough score to win the level
     */
    public void checkWinCondition() {
        if (player.getScore() >= winScore) {
            // Allow exit gate to be active, but don't complete level yet
            // Player needs to reach the gate
            showMessage("You have enough points to exit! Find the gate!");
        }
    }

    /**
     * End the game - stops timer and world simulation
     * @param completed Whether level was completed successfully
     */
    public void endGame(boolean completed) {
        // Stop the timer
        if (timer != null) {
            timer.stop();
        }

        // Set appropriate game state
        this.gameOver = !completed;
        this.levelCompleted = completed;

        // Stop the physics simulation
        this.stop();
    }
}