package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.Timer;
import java.util.TimerTask;

public class Enemy extends Walker implements StepListener, CollisionListener {
    private static final float SPEED = 2f;
    private static final int MAX_HEALTH = 4;

    private int currentHealth = MAX_HEALTH;
    private boolean movingRight = true;
    private boolean alive = true;

    private BodyImage normalImage = new BodyImage("data/enemy.png", 4f);

    private HealthBar healthBar;
    private Gamelevel world;
    private Game game;

    private float leftBound;
    private float rightBound;
    private Timer shootTimer;

    public Enemy(Gamelevel world, Vec2 position, float leftBound, float rightBound) {
        super(world, normalShape());
        this.world = world;
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        setPosition(position);
        addImage(normalImage);

        world.addStepListener(this);
        addCollisionListener(this);  // ✅ Essential for bullet collision
        startShooting();
        System.out.println("Enemy created at: " + position);
    }

    private static Shape normalShape() {
        return new BoxShape(1.5f, 2f);
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public void setHealthBar(HealthBar bar) {
        this.healthBar = bar;
    }

    public HealthBar getHealthBar() {
        return healthBar;
    }

    public int getHealth() {
        return currentHealth;
    }

    public void takeDamage() {
        if (!alive) return;

        currentHealth--;
        if (currentHealth <= 0) {
            alive = false;
            eliminate();
        } else {
            removeAllImages();
            addImage(normalImage); // Optional: could add hurt frame
        }
    }

    public void eliminate() {
        if (healthBar != null) {
            healthBar.destroy();
        }

        world.removeEnemy(this);
        destroy();
        world.removeStepListener(this);
        if (shootTimer != null) {
            shootTimer.cancel();
        }
    }

    public void startShooting() {
        shootTimer = new Timer();
        shootTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (alive && world != null && !world.isGameOver()) {
                    shoot();
                }
            }
        }, 1000, 2000); // Start after 1s, repeat every 2s
    }

    private void shoot() {
        world.addStepListener(new StepListener() {
            @Override
            public void preStep(StepEvent e) {
                new EnemyShoot(world, getPosition(), movingRight);
                world.removeStepListener(this); // Run only once
            }

            @Override
            public void postStep(StepEvent e) {}
        });
    }



    @Override
    public void preStep(StepEvent e) {
        if (!alive) return;

        Vec2 pos = getPosition();
        if (movingRight) {
            if (pos.x < rightBound) {
                setLinearVelocity(new Vec2(SPEED, 0));
            } else {
                movingRight = false;
            }
        } else {
            if (pos.x > leftBound) {
                setLinearVelocity(new Vec2(-SPEED, 0));
            } else {
                movingRight = true;
            }
        }

        if (healthBar != null) {
            healthBar.updatePosition();
        }
    }

    @Override
    public void postStep(StepEvent e) {
        // not used
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof EnemyShoot) {
            takeDamage();
            e.getOtherBody().destroy();  // ✅ Destroy bullet on hit
        }
    }
}
