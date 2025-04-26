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
            player.addPowerup();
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
}
