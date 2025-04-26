package game;

import city.cs.engine.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Pickup extends StaticBody implements CollisionListener {
    private static SoundClip pickupSound;

    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav");
            System.out.println("Loading pickup sound");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public Pickup(World world) {
        super(world);

        Shape shape = new CircleShape(0.2f);
        SolidFixture fixture = new SolidFixture(this, shape);

        addImage(new BodyImage("data/moneybag.png", 1.8f));
        addCollisionListener(this);
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addScore(10);
            if (getWorld() instanceof Gamelevel) {
                ((Gamelevel) getWorld()).checkWinCondition();
            }
            destroy();
        }
    }

    @Override
    public void destroy() {
        pickupSound.play();
        super.destroy();
    }
}
