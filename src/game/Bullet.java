package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Timer;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class Bullet extends DynamicBody implements  StepListener{

    private static final Shape CircleShape = new CircleShape(0.2f);;
    private final int speed = 20;
    private int lifetime;


    public Bullet(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        this.setPosition(pos);
        this.setLinearVelocity(velocity);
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

    }
}