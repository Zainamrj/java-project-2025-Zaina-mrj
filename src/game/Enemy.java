package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Enemy extends Walker implements StepListener, CollisionListener {
    private static final BodyImage imageRight = new BodyImage("data/enemy.png", 2f);
    private static final BodyImage imageLeft = new BodyImage("data/enemy.png", 2f);
    private static final Shape enemyShape = new BoxShape(0.8f, 1.2f);
    private final int SPEED = 3;
    private float left, right;
    private final int RANGE = 5;
    private int health = 2;
    private boolean facingRight = true;
    private AttachedImage currentImage = null;
    private int shootCooldown = 0;
    private final int SHOOT_INTERVAL = 100;
    private static final float DETECTION_RANGE = 8.0f;

    public Enemy(World world) {
        super(world, enemyShape);
        world.addStepListener(this);
        this.addCollisionListener(this);
        updateEnemyImage();
        startWalking(SPEED);
    }

    private void updateEnemyImage() {
        this.removeAllImages();
        currentImage = this.addImage(facingRight ? imageRight : imageLeft);
        if (!facingRight) currentImage.flipHorizontal();
    }

    @Override
    public void setPosition(Vec2 position) {
        super.setPosition(position);
        left = position.x - RANGE;
        right = position.x + RANGE;
    }

    private boolean isPlayerInRange(Player player) {
        if (player == null) return false;
        float distance = this.getPosition().sub(player.getPosition()).length();
        return distance <= DETECTION_RANGE && (player.getPosition().x > this.getPosition().x == facingRight);
    }

    public void shoot() {
        Vec2 bulletPosition = this.getPosition().add(new Vec2(facingRight ? 1 : -1, 0));
        Vec2 velocity = new Vec2(facingRight ? 6 : -6, 0);
        new EnemyShoot(getWorld(), bulletPosition, velocity);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        if (getPosition().x > right) { facingRight = false; updateEnemyImage(); startWalking(-SPEED); }
        if (getPosition().x < left) { facingRight = true; updateEnemyImage(); startWalking(SPEED); }
        shootCooldown--;
        if (shootCooldown <= 0) {
            Player player = getWorld() instanceof GameWorld ? ((GameWorld) getWorld()).getPlayer() : null;
            if (isPlayerInRange(player)) { shoot(); shootCooldown = SHOOT_INTERVAL; }
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {}
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) { player.loseLives(); }
        else if (e.getOtherBody() instanceof Bullet) {
            health--;
            if (health <= 0) { this.destroy(); e.getOtherBody().destroy(); }
            else { e.getOtherBody().destroy(); }
        }
    }
}