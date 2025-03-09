package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

public class EnemyShoot extends DynamicBody implements StepListener {

    private static final Shape CircleShape = new CircleShape(0.2f);
    private final int speed = 15;
    private int lifetime;

    public EnemyShoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        this.setPosition(pos);
        this.setLinearVelocity(velocity);
        addImage(new BodyImage(("data/EnemyBullet.png"), 2.5f));
        world.addStepListener(this);

        // Add collision listener to handle player hits
        this.addCollisionListener(new CollisionListener() {
            @Override
            public void collide(CollisionEvent e) {
                if (e.getOtherBody() instanceof Player player) {
                    player.loseLives();
                    destroy(); // Destroy bullet after hitting player
                }
            }
        });
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;

        if (lifetime > 400) {
            this.destroy();
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }
}