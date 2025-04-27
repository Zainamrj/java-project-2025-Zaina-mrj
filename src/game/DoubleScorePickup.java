package game;

import city.cs.engine.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * DoubleScorePickup is a collectible that activates double score mode for the player
 * when collected. It plays a pickup sound and destroys itself after collision.
 */

public class DoubleScorePickup extends StaticBody implements CollisionListener {
    private static SoundClip pickupSound;

    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav"); // You can use a different sound if needed
            System.out.println("DoubleScorePickup sound loaded");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    /**
     * Constructs a DoubleScorePickup object in the given world.
     * @param world the world to add the pickup to
     */
    public DoubleScorePickup(World world) {
        super(world);

        Shape shape = new CircleShape(0.35f);
        SolidFixture fixture = new SolidFixture(this, shape);

        addImage(new BodyImage("data/double_score.png", 1.5f));

        addCollisionListener(this);
    }

    /**
     * Handle collision with the player to activate double score and destroy the pickup.
     * @param e the collision event
     */
    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.activateDoubleScore();  // Activate 10-second double score
            pickupSound.play();
            this.destroy();
        }
    }
}
