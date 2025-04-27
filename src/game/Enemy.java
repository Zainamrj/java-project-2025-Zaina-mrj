package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 * Enemy class represents a basic enemy in the game.
 * It moves towards the player, shoots when in range, and has health management.
 */

public class Enemy extends Walker implements StepListener, CollisionListener {
    private static final float SPEED = 2f;
    private static final int MAX_HEALTH = 2;

    private int currentHealth = MAX_HEALTH;
    private boolean movingRight = true;
    private boolean alive = true;
    private int bullets = 50;
    private static final BodyImage imageRight = new BodyImage("data/enemy.png", 3f);
    private static final BodyImage imageLeft = new BodyImage("data/enemy.png", 3f);

    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private EnemyShoot activeShoot=null;

    public boolean isDestroyed() {
        return destroyed;
    }


    public void flipHorizontal(boolean right) {
        if (right != facingRight) {
            facingRight = right;
            if (currentImage != null) {
                removeAttachedImage(currentImage);
            }
            currentImage = addImage(facingRight ? imageRight : imageLeft);
            if (!facingRight) {
                currentImage.flipHorizontal();
            }
        }
    }

    private HealthBar healthBar;
    private Gamelevel world;
    private Game game;
    private Player player;

    private float leftBound;
    private float rightBound;
    private boolean destroyed = false;

    public Enemy(Gamelevel world, Vec2 position, float leftBound, float rightBound) {
        super(world, normalShape());
        this.world = world;
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        setPosition(position);
        currentImage = addImage(imageRight);

        world.addStepListener(this);
        addCollisionListener(this);
        //System.out.println("Enemy created at: " + position);
    }

    private static Shape normalShape() {
        return new BoxShape(1.5f, 1.5f);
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

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getHealth() {
        return currentHealth;
    }

    public void loseHealth() {
        currentHealth--;
        if (healthBar != null) healthBar.setHealth(currentHealth);
        if (currentHealth <= 0) eliminate();
    }

    public void takeDamage() {
        if (!alive) return;

        currentHealth--;
        if (healthBar != null) {
            healthBar.setHealth(currentHealth);
        }

        if (currentHealth <= 0) {
            eliminate();
        } else {
            removeAllImages();
            addImage(imageLeft); // Optional: hurt frame
        }
    }

    public void eliminate() {
        if (!alive) return;

        alive = false;
        destroyed = true;

        if (healthBar != null) {
            healthBar.destroy();
        }

        world.removeEnemy(this);
        world.removeStepListener(this);
        destroy();


    }

    public EnemyShoot shoot() {
        System.out.println("Alive: " + alive);
        System.out.println("Player: " + player);
        if (!alive || player == null) {
            //System.out.println("Enemy cannot shoot: player is null or enemy is dead.");
            return null;
        }

        Vec2 enemyPos = getPosition();
        float shootRange = 100f;
        float distance = enemyPos.sub(player.getPosition()).length();

        System.out.println("EnemyPos: " + enemyPos);
        System.out.println("Distance: " + distance);
        boolean var = distance <= shootRange;

        System.out.println("Condition: " + var);
        if (distance <= shootRange) {
            Vec2 direction = player.getPosition().sub(enemyPos);
            System.out.println("Direction: " + direction);
            float speed = 25;
            double hyp = Math.sqrt(direction.x * direction.x+direction.y* direction.y);
            double angle = direction.y/direction.x;
            Vec2 directionVector = new Vec2((float)(direction.x/hyp*speed), (float)(direction.y/hyp*speed));
            Vec2 shootPos = new Vec2((float)(direction.x/hyp*2), (float)(direction.y/hyp*2));
//            if (Math.abs(direction.x)>0.01 && Math.abs(direction.y)>0.01) {
                return new EnemyShoot(world, new Vec2(enemyPos.x+shootPos.x, enemyPos.y+shootPos.y), directionVector);
//            }
            //System.out.println("Enemy shooting at player. Distance: " + distance);
        }
        return null;
    }


    @Override
    public void preStep(StepEvent e) {
        if (!alive || player == null) return;

        Vec2 enemyPos = getPosition();
        Vec2 playerPos = player.getPosition();

        float shootRange = 100f;
        float distance = enemyPos.sub(playerPos).length();
        //System.out.println("Enemy to player distance: " + distance);

        // Movement logic
        if (playerPos.x > enemyPos.x + 0.5f) {
            setLinearVelocity(new Vec2(SPEED, 0));
            movingRight = false;
        } else if (playerPos.x < enemyPos.x - 0.5f) {
            setLinearVelocity(new Vec2(-SPEED, 0));
            movingRight = true;
        } else {
            setLinearVelocity(new Vec2(0, 0)); // Pause if very close
        }


        if (healthBar != null) {
            healthBar.updatePosition();
        }
        flipHorizontal(movingRight);

        // SHOOT EVERY STEP IF IN RANGE (no cooldown)
        if (distance <= 15f) { // only shoot if within 15 units
            if (activeShoot == null || !activeShoot.isBullet()) {
                if (Math.random() < 0.02) { // smaller chance to shoot
                    activeShoot = shoot();
                }
            }
        }

    }

    // StepListener Methods
    @Override
    public void postStep(StepEvent e) {
        // Not used
    }

    // CollisionListener Method
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Shoot) {
            takeDamage();
            e.getOtherBody().destroy();
            System.out.println("bullet collision " );
        }
    }
}
