package game;

import city.cs.engine.*;
import javax.swing.Timer;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {
    private Player player;
    private boolean gameOver = false;
    private boolean levelCompleted = false;
    private Timer timer;

    public GameWorld() {
        super();
        this.setGravity(9.8f);
        this.player = new Player(this);
        player.setPosition(new Vec2(3, -9f));

        timer = new Timer(1000, e -> {
            if (!gameOver) {
                System.out.println("Time left: " + getTimeRemaining());
            }
        });
        timer.start();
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
            timer.stop();
        }
    }

    public int getTimeRemaining() {
        return timer.getDelay();
    }

    public void endGame(boolean b) {
    }

    
}