package game;

import city.cs.engine.*;
import javax.swing.Timer;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {
    private final Player player;
    private boolean gameOver = false;
    private final Timer timer;

    public GameWorld() {
        super();
        this.setGravity(9.8f);

        Shape shape = new BoxShape(2000, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -12f));

        this.player = new Player(this);
        player.setPosition(new Vec2(3, -9f));

        timer = new Timer(1000, e -> System.out.println("Game running..."));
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
        if (gameOver) timer.stop();
    }


    public Timer getTimeRemaining() {
        return timer;
    }
}

