package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class EnemyShootOld extends DynamicBody implements StepListener {
    private static final Shape bulletShape = new CircleShape(0.2f);
    //private static final BodyImage bulletImage = new BodyImage("data/enemybullet.png", 0.6f);
    private static SoundClip shootSound;

    private static final float BULLET_SPEED = 12f;
    private static final float MAX_LIFETIME = 2f; // seconds
    private float age = 0;
    private boolean destroyed = false;

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
            System.out.println("Enemy bullet sound loaded.");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Error loading enemy bullet sound: " + e);
        }
    }

    public EnemyShootOld(World world, Vec2 enemyPosition, Vec2 direction) {
        super(world);

        SolidFixture fixture = new SolidFixture(this, bulletShape);
        fixture.setDensity(1.0f);
        fixture.setRestitution(0f);
        fixture.setFriction(0f);

        //addImage(bulletImage);
        this.setBullet(true);
        this.setPosition(enemyPosition);
        this.setGravityScale(0);

        direction.normalize();
        this.setLinearVelocity(direction.mul(BULLET_SPEED));

        //world.addStepListener(this);
        this.setGravityScale(0.0F);
        this.addImage(new BodyImage("data/bullet.png", 10.0F));
        playShootSound();
        world.addStepListener(this);

        addCollisionListener(new CollisionListener() {
            @Override
            public void collide(CollisionEvent e) {
                if (destroyed) return;
                Body other = e.getOtherBody();
                if (other instanceof Player player && player.isAlive()) {
                    player.loseHealth();
                    System.out.println("Player hit by enemy bullet!");
                    playShootSound(); // TODO play collision sound
                    destroyed = true;
                    destroy();
                } else if (!(other instanceof EnemyShootOld)) {
                    destroyed = true;
                    destroy();
                }
            }
        });
    }

    private void playShootSound() {
        if (shootSound != null) {
            shootSound.play();
        }
    }

    @Override
    public void preStep(StepEvent e) {
        if (age > MAX_LIFETIME) {
            destroy();
        }
    }

    @Override
    public void postStep(StepEvent e) {}

    @Override
    public void destroy() {
        super.destroy();
    }
}
