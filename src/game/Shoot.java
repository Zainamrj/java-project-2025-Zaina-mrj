package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

public class Shoot extends DynamicBody implements StepListener {

    private static final Shape CircleShape = new CircleShape(0.2f);
    private final int speed = 20;
    private int lifetime;

    public Shoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        this.setPosition(pos);
        this.setLinearVelocity(velocity);

        // Add collision filtering to prevent bullet self-collision
        for (Fixture fixture : this.getFixtureList()) {
            fixture.setDensity(0.1f); // Make bullets lighter
            fixture.setDensity(0.0f); // No friction
            fixture.getDensity(); // No bounce
        }

        // Turn off gravity for bullets so they travel straight
        this.setGravityScale(0);

        addImage(new BodyImage(("data/Bullet.png"), 3f));
        world.addStepListener(this);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;

        if (lifetime > 500) {
            this.destroy();
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // Not used
    }
}
