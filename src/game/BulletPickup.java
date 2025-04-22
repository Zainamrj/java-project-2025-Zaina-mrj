


package game;

import city.cs.engine.*;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class BulletPickup extends DynamicBody implements CollisionListener {
    public BulletPickup(World world) {
        super(world);

        Shape shape = new CircleShape(0.2f);
        SolidFixture fixture = new SolidFixture(this, shape);

        fixture.setFriction(1.0f);
        fixture.setRestitution(0.2f);
        fixture.setDensity(1.0f);

        addImage(new BodyImage("data/bullet.png", 1.2f));

        addCollisionListener(this);
    }
    private static SoundClip pickupSound;

    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException|IOException|LineUnavailableException e) {
            System.out.println(e);
        }
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addBullet();
            this.destroy();
        }
    }
    @Override
    public void destroy()
    {
        pickupSound.play();
        super.destroy();
    }
}




