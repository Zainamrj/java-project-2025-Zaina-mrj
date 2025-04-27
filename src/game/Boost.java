package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 * Boost is a collectible item that increases the player's speed temporarily.
 * It floats upwards slowly and gets destroyed when collected by the player.
 */

public class Boost extends DynamicBody implements CollisionListener, StepListener {

    /**
     * Creates a Boost object in the world.
     * @param world the world in which the boost exists
     */

    public Boost(World world) {
        super(world);

        // Define the shape and fixture properties
        Shape shape = new CircleShape(0.4f);
        SolidFixture fixture = new SolidFixture(this, shape);
        fixture.setFriction(0.2f);
        fixture.setRestitution(0.1f);
        fixture.setDensity(0.3f);

        addImage(new BodyImage("data/boost.png", 1.8f));
        // Listen for collisions
        addCollisionListener(this);

        // Add floating effect each step
        world.addStepListener(this);
    }



    /**
     * Handles collision events with other bodies.
     * If the player collides with the boost, activate boost and destroy this object.
     * @param e the collision event
     */

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.activateBoost();  // boosts the player's speed
            this.destroy();          // remove the boost item
        }
    }


    /**
     * Actions to perform before each physics step.
     * In this case, apply a small upward force to make the boost float.
     * @param e the step event
     */

    @Override
    public void preStep(StepEvent e) {
        // Apply floating animation
        this.applyForce(new Vec2(0, 0.4f));
    }

    /**
     * Actions to perform after each physics step.
     * No post-step actions needed for boost.
     * @param stepEvent the step event
     */

    @Override
    public void postStep(StepEvent stepEvent) {
        // No need to handle anything here
    }
}
