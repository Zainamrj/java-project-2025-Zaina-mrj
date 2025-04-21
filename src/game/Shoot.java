package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;

public class Shoot extends DynamicBody implements StepListener {

    private static final Shape BULLET_SHAPE = new CircleShape(0.1f);
    private static final int MAX_LIFETIME = 500;
    private int lifetime;

    private static SoundClip shootSound;

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public Shoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, BULLET_SHAPE);

        setPosition(pos);
        setLinearVelocity(velocity);
        setGravityScale(0);

        for (Fixture fixture : getFixtureList()) {
            fixture.setDensity(0.1f);
        }

        addImage(new BodyImage("data/Bullet.png", 1.0f));
        world.addStepListener(this);

        addCollisionListener(new CollisionListener() {
            @Override
            public void collide(CollisionEvent e) {
                if (!(e.getOtherBody() instanceof Player)) {
                    destroy();
                }
            }
        });
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;
        if (lifetime > MAX_LIFETIME) {
            destroy();
        }
    }

    @Override
    public void postStep(StepEvent stepEvent){}

    public void destroy()
    {
        shootSound.play();
        super.destroy();
    }
}
