


package game;

import city.cs.engine.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * BulletPickup is a collectible item that gives the player extra bullets when picked up.
 * It plays a pickup sound and destroys itself upon collection.
 */

public class BulletPickup extends DynamicBody implements CollisionListener {


    /**
     * Creates a BulletPickup item in the world.
     * @param world the world the pickup exists in
     */
    public BulletPickup(World world) {
        super(world);

        // Define the shape and fixture properties
        Shape shape = new CircleShape(0.2f);
        SolidFixture fixture = new SolidFixture(this, shape);

        fixture.setFriction(1.0f);
        fixture.setRestitution(0.2f);
        fixture.setDensity(1.0f);


        // Add visual representation
        addImage(new BodyImage("data/bullet.png", 1.2f));


        // Register this object to listen for collisions
        addCollisionListener(this);
    }

    // Sound that plays when the bullet is picked up
    private static SoundClip pickupSound;


    // Static block to load the pickup sound when the class is first loaded
    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            System.out.println(e);
        }
    }


    /**
     * Handles collision events.
     * If a player collides with this pickup, they gain a bullet and the pickup is destroyed.
     * @param e the collision event
     */

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addBullet(); // Add bullet to player
            this.destroy();    // Destroy the pickup after collection
        }
    }

    /**
     * Override the destroy method to also play a sound when the pickup is destroyed.
     */
    @Override
    public void destroy()
    {
        pickupSound.play();   // Play pickup sound effect
        super.destroy();
    }
}




