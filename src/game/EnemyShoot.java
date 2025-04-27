
package game;

import city.cs.engine.Body;
import city.cs.engine.BodyImage;
import city.cs.engine.CircleShape;
import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;
import city.cs.engine.DynamicBody;
import city.cs.engine.Fixture;
import city.cs.engine.Shape;
import city.cs.engine.SoundClip;
import city.cs.engine.StepEvent;
import city.cs.engine.StepListener;
import city.cs.engine.World;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.Iterator;

public class EnemyShoot extends DynamicBody implements StepListener {
    private static final Shape CircleShape = new CircleShape(0.2F);
    private final int speed = 15;
    private int lifetime;
    private static SoundClip shootSound;

    private boolean destroyed = false;

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public EnemyShoot(World world, Vec2 pos, Vec2 direction) {
        super(world, CircleShape);
        setBullet(true);
        this.setPosition(pos);
        this.setLinearVelocity(direction);
        Iterator var4 = this.getFixtureList().iterator();

        while(var4.hasNext()) {
            Fixture fixture = (Fixture)var4.next();
            fixture.setDensity(0.1F);
            fixture.getDensity();
        }

        this.setGravityScale(0.0F);
        this.addImage(new BodyImage("data/enemy-bullet.png", 1.0F));
        world.addStepListener(this);
        playShootSound();

        // Add collision listener to handle player hits
        this.addCollisionListener(new CollisionListener() {
            @Override
            public void collide(CollisionEvent e) {
                if (e.getOtherBody() instanceof Player player) {
                    player.loseHealth();
                }
                destroy(); // Destroy bullet after hitting enemy
            }
        });
    }


    public void preStep(StepEvent stepEvent) {
        ++this.lifetime;
        if (this.lifetime > 500) {
            this.setBullet(false);
            this.destroy();
        }

    }
    private void playShootSound() {
        if (shootSound != null) {
            shootSound.play();
        }
    }

    public void postStep(StepEvent stepEvent) {
    }
    @Override
    public void destroy()
    {
        shootSound.play();
        setBullet(false);
        super.destroy();
    }
}
