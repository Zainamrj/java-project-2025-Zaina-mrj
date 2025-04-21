
package game;

import city.cs.engine.BodyImage;
import city.cs.engine.CircleShape;
import city.cs.engine.DynamicBody;
import city.cs.engine.Fixture;
import city.cs.engine.Shape;
import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.World;
import java.util.Iterator;
import org.jbox2d.common.Vec2;

public class Shoot extends DynamicBody implements StepListener {
    private static final Shape CircleShape = new CircleShape(0.2F);
    private final int speed = 20;
    private int lifetime;

    public Shoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        this.setPosition(pos);
        this.setLinearVelocity(velocity);
        Iterator var4 = this.getFixtureList().iterator();

        while(var4.hasNext()) {
            Fixture fixture = (Fixture)var4.next();
            fixture.setDensity(0.1F);
            fixture.setDensity(0.0F);
            fixture.getDensity();
        }

        this.setGravityScale(0.0F);
        this.addImage(new BodyImage("data/Bullet.png", 3.0F));
        world.addStepListener(this);
    }

    public void preStep(StepEvent stepEvent) {
        ++this.lifetime;
        if (this.lifetime > 500) {
            this.destroy();
        }

    }

    public void postStep(StepEvent stepEvent) {
    }
}
