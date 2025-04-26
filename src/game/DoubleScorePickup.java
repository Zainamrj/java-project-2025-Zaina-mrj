package game;

import city.cs.engine.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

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

    public DoubleScorePickup(World world) {
        super(world);

        Shape shape = new CircleShape(0.35f);
        SolidFixture fixture = new SolidFixture(this, shape);

        addImage(new BodyImage("data/double_score.png", 1.5f));

        addCollisionListener(this);
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.activateDoubleScore();  // Activate 10-second double score
            pickupSound.play();
            this.destroy();
        }
    }
}
