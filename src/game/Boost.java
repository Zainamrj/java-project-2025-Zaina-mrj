package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Boost extends DynamicBody implements CollisionListener, StepListener {

    public Boost(World world) {
        super(world);

        Shape shape = new CircleShape(0.4f);
        SolidFixture fixture = new SolidFixture(this, shape);
        fixture.setFriction(0.2f);
        fixture.setRestitution(0.1f);
        fixture.setDensity(0.3f);

        addImage(new BodyImage("data/boost.png", 1.8f));
        addCollisionListener(this);

        world.addStepListener(this);
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.activateBoost();  // boosts the player's speed
            this.destroy();          // remove the boost item
        }
    }


    @Override
    public void preStep(StepEvent stepEvent) {
        // Apply floating animation
        this.applyForce(new Vec2(0, 0.4f));
    }

    @Override
    public void postStep(StepEvent stepEvent) {
        // No need to handle anything here
    }
}
