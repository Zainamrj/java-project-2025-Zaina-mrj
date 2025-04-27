
package game;

import city.cs.engine.*;

import java.util.Iterator;
import org.jbox2d.common.Vec2;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * The Shoot class represents a bullet or projectile in the game.
 * It extends {@link DynamicBody} and implements {@link StepListener} to manage the bullet's
 * movement, collision, lifetime, and sound effects.
 * The bullet is created with a circular shape and is given a specific velocity when fired.
 * The class also includes logic to handle collisions with enemy objects, reduce their health,
 * and destroy the bullet after a set lifetime or collision.
 */

public class Shoot extends DynamicBody implements StepListener {
    private static final Shape CircleShape = new CircleShape(0.2F);
    private final int speed = 15;
    private int lifetime;
    private static SoundClip shootSound;

    static {
        try {
            shootSound = new SoundClip("data/shoot.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            System.out.println(e);
        }
    }

    /**
     * Creates a new Shoot object (bullet) in the game world.
     * The bullet is positioned at a specified location and given a velocity.
     * It is also assigned a circular shape and a visual representation (image).
     * A step listener is added to update the bullet's state every game step.
     *
     * @param world The game world where the bullet will exist.
     * @param pos The initial position of the bullet.
     * @param velocity The initial velocity of the bullet.
     */

    public Shoot(World world, Vec2 pos, Vec2 velocity) {
        super(world, CircleShape);
        this.setPosition(pos);
        this.setLinearVelocity(velocity);
        Iterator var4 = this.getFixtureList().iterator();

        while(var4.hasNext()) {
            Fixture fixture = (Fixture)var4.next();
            fixture.setDensity(0.1F);
            fixture.getDensity();
        }

        this.setGravityScale(0.0F);
        this.addImage(new BodyImage("data/Bullet.png", 1.0F));
        world.addStepListener(this);
        playShootSound();

        // Add collision listener to handle player hits
        this.addCollisionListener(new CollisionListener() {
            @Override
            public void collide(CollisionEvent e) {
                if (e.getOtherBody() instanceof Enemy enemy) {
                    enemy.loseHealth();
                }
                destroy(); // Destroy bullet after hitting enemy
            }
        });
    }


    /**
     * Called before each game step. Updates the bullet's lifetime.
     * If the bullet exceeds its lifetime, it is destroyed.
     *
     * @param stepEvent The step event that occurs before each game update.
     */
    public void preStep(StepEvent stepEvent) {
        ++this.lifetime;
        if (this.lifetime > 500) {
            this.destroy();
        }

    }
    private void playShootSound() {
        if (shootSound != null) {
            shootSound.play();
        }
    }

    /**
     * Called after each game step. This method is currently empty and not used.
     *
     * @param stepEvent The step event that occurs after each game update.
     */
    public void postStep(StepEvent stepEvent) {
    }

    /**
     * Destroys the bullet and plays the shooting sound again upon destruction.
     */
    @Override
    public void destroy()
    {
        shootSound.play();
        super.destroy();
    }
}
