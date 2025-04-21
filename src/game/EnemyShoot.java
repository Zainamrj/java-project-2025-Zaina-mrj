package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class EnemyShoot extends DynamicBody implements StepListener {

    private static final Shape CircleShape = new CircleShape(0.1f);
    private final int speed = 15;
    private int lifetime;

    private static SoundClip shootSound;

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public EnemyShoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        setPosition(pos);
        setLinearVelocity(velocity);
        setGravityScale(0);

        for (Fixture fixture : getFixtureList()) {
            fixture.setDensity(0.1f);
        }
        addImage(new BodyImage(("data/enemyBullet.png"), 1.0f));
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

    public void destroy()
    {
        shootSound.play();
        super.destroy();
    }
}