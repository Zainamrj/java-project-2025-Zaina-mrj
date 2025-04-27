/*package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;


public class Powerups extends DynamicBody implements CollisionListener, StepListener {

    private int lifetime;

    public Powerups(World world) {
        super(world);

        Shape shape = new CircleShape(0.4f);
        SolidFixture fixture = new SolidFixture(this, shape);

        fixture.setFriction(0.2f);
        fixture.setRestitution(0.1f);
        fixture.setDensity(0.3f);


        addImage(new BodyImage("data/health.png", 1.8f));
        addCollisionListener(this);



        lifetime = 0;
        world.addStepListener(this);
    }
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addpowerup();
            this.destroy();

        }
    }


    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;

        if (lifetime > 500) {
            this.destroy();

        }

        this.applyForce(new Vec2(0, 0.4f));



    }

    @Override
    public void postStep(StepEvent stepEvent) {

    }
}*/

package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 * Represents a Powerup pickup item in the Forest Escape game.
 *
 * <p>Powerups float gently upwards and disappear after a limited time if not collected.
 * When the player collects a Powerup, it grants a boost to the player
 * (by calling {@code addPowerup()} on the player).</p>
 *
 * <p>Powerups are represented visually by a health icon image and are physics-enabled.</p>
 *
 * <p>This class implements both {@link CollisionListener} and {@link StepListener}
 * to handle collision events and continuous movement/lifetime updates.</p>
 *
 * <p>Extends {@link DynamicBody} to allow floating and physical interactions.</p>
 *
 * @author
 */


public class Powerups extends DynamicBody implements CollisionListener, StepListener {

    /**
     * Constructs a Powerups object in the given world, initializes its shape,
     * physics properties, image, and adds listeners for collision and stepping.
     *
     * @param world the World in which to create the Powerup
     */

    private int lifetime;

    public Powerups(World world) {
        super(world);

        Shape shape = new CircleShape(0.4f);
        SolidFixture fixture = new SolidFixture(this, shape);

        fixture.setFriction(0.2f);
        fixture.setRestitution(0.1f);
        fixture.setDensity(0.3f);


        addImage(new BodyImage("data/health.png", 1.8f));
        addCollisionListener(this);



        lifetime = 0;
        world.addStepListener(this);
    }

    /**
     * Defines the behavior when the player collides with the Powerup.
     * <p>The player gains a power-up effect and the Powerup object is destroyed.</p>
     *
     * @param e the CollisionEvent containing details of the collision
     */
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addPowerup();
            this.destroy();

        }
    }



    /**
     * Called before each physics step to apply floating motion and track lifetime.
     * <p>Powerup floats upward slightly and destroys itself after a certain number of steps.</p>
     *
     * @param stepEvent the event triggered before a physics step
     */
    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;

        if (lifetime > 500) {
            this.destroy();

        }

        this.applyForce(new Vec2(0, 0.4f));



    }


    /**
     * Called after each physics step.
     * <p>Not used in this class.</p>
     *
     * @param stepEvent the event triggered after a physics step
     */
    @Override
    public void postStep(StepEvent stepEvent) {

    }
}
