package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class EnemyShoot extends DynamicBody implements StepListener {

    private static final Shape bulletShape = new CircleShape(0.2f);
    private final int speed = 15;
    private int lifetime = 0;
    private static SoundClip shootSound;

    //private final Body shooter;  // Reference to the enemy that shot this bullet

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
            System.out.println("Enemy bullet sound loaded.");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println("Error loading bullet sound: " + e);
        }
    }

    public EnemyShoot(World world, Vec2 startPos, boolean goingRight) {
        super(world, bulletShape);
        //this.shooter = shooter;  // Store shooter to prevent self-hit

        setPosition(startPos);

        // Velocity: shoots in direction based on enemy's movement
        float bulletSpeed = goingRight ? speed : -speed;
        setLinearVelocity(new Vec2(bulletSpeed, 0));

        // Visual
        addImage(new BodyImage("data/EnemyBullet.png", 1f));

        // Collision logic
        this.addCollisionListener(e -> {
            Body target = e.getOtherBody();
           /* if (target != shooter && target instanceof Player player) {
                player.loseHealth();
                destroy(); // Bullet self-destructs
            }*/
        });

        world.addStepListener(this);
    }

    @Override
    public void preStep(StepEvent stepEvent) {
        lifetime++;
        if (lifetime > 400) {
            destroy(); // Remove after ~400 frames
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {}

    @Override
    public void destroy() {
        if (shootSound != null) {
            shootSound.play();
        }
        super.destroy();
    }
}
