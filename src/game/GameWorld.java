package game;

import city.cs.engine.*;

import javax.swing.Timer;
import org.jbox2d.common.Vec2;



public class GameWorld extends World {
    private Player player;
    public GameWorld() {
        super();

        //Ground
        Shape shape = new BoxShape(2000,0.5f);
        StaticBody ground = new StaticBody(this,shape);
        ground.setPosition(new Vec2(0f,-12f));

        //Platform
        Shape platformShape = new BoxShape(3.5f, 0.5f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(0, -5f));


        //Platform 2
        StaticBody platform2 = new StaticBody(this, platformShape);
        platform2.setPosition(new Vec2(8, 0f));

        //Platform 3
        StaticBody platform3 = new StaticBody(this, platformShape);
        platform3.setPosition(new Vec2(16, -5f));

        StaticBody platform4 = new StaticBody(this, platformShape);
        platform4.setPosition(new Vec2(40, -6f));

        StaticBody platform5 = new StaticBody(this, platformShape);
        platform5.setPosition(new Vec2(50, -1f));

        StaticBody platform6 = new StaticBody(this, platformShape);
        platform6.setPosition(new Vec2(60, 0f));




        //Player
        this.player = new Player(this);
        player.setPosition(new Vec2(3,-9f));



        //Coins
        float playerX = 3;
        float coinY = -10f;
        float[] berryOffsets = {-6, 20, 60, 80, 90, 100};

        for (float offset : berryOffsets) {
            Pickup berry = new Pickup(this);
            berry.setPosition(new Vec2(playerX + offset, coinY));
            berry.setGravityScale(0);
        }


        //Recover
        Recovery live1 = new Recovery(this);
        live1.setPosition(new Vec2(1,-4f));
        live1.setGravityScale(0);

        //Enemy
        Enemy enemy = new Enemy(this);
        enemy.setPosition(new Vec2(10, -9));

        Enemy enemy2 = new Enemy(this);
        enemy2.setPosition(new Vec2(40, -9));

        //Timer timer = new Timer(10000, new TimerHandler(this));
        //timer.setInitialDelay(100);
        //timer.start();

        //Lift lift = new Lift(this,59 );
        //lift.setPosition(new Vec2(10, -2));


    }
    public Player getPlayer() {
        return player;
    }
}