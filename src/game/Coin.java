package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.Random;

public class Coin extends DynamicBody implements CollisionListener {
    private static final Shape shape = new CircleShape(0.3f);
    private Player player;
    private static final BodyImage image = new BodyImage("data/moneybag.png", 1.2f);

    private static SoundClip pickupSound;

    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    public Coin(World world, Player player) {
        super(world, shape);
        addImage(image);
        this.player = player;
        this.addCollisionListener(this);
        setGravityScale(0); // Coins should float
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() == player) {
            player.addScore(10);
            this.destroy();
        }
    }

    public static Vec2 getRandomPlatformPosition(Vec2[] platformPositions) {
        Random rand = new Random();
        Vec2 platform = platformPositions[rand.nextInt(platformPositions.length)];
        return new Vec2(platform.x, platform.y + 0.8f); // Slightly above platform
    }

    @Override
    public void destroy()
    {
        pickupSound.play();
        super.destroy();
    }
}
