package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.util.Random;


/**
 * Coin is a collectible object that gives the player score points when collected.
 * It floats in the world and plays a sound upon pickup.
 */

public class Coin extends DynamicBody implements CollisionListener {


    // Shape and appearance
    private static final Shape shape = new CircleShape(0.3f);
    private Player player;
    private static final BodyImage image = new BodyImage("data/moneybag.png", 1.2f);

    // Sound effect when the coin is picked up
    private static SoundClip pickupSound;


    // Static block to load the pickup sound once
    static {
        try {
            pickupSound = new SoundClip("data/pickup.wav");
            System.out.println("Loading books sound");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.out.println(e);
        }
    }

    /**
     * Creates a new Coin object in the world.
     * @param world the world in which the coin exists
     * @param player the player who can collect the coin
     */
    public Coin(World world, Player player) {
        super(world, shape);
        addImage(image);
        this.player = player;
        this.addCollisionListener(this);
        setGravityScale(0); // Coins should float
    }


    /**
     * Handles collision with the player.
     * If the player collects the coin, it adds to their score and destroys the coin.
     * @param e the collision event
     */

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() == player) {
            player.addScore(10);
            this.destroy();
        }
    }


    /**
     * Utility method to get a random position slightly above a given platform.
     * @param platformPositions array of available platform positions
     * @return a new Vec2 position slightly above a random platform
     */
    public static Vec2 getRandomPlatformPosition(Vec2[] platformPositions) {
        Random rand = new Random();
        Vec2 platform = platformPositions[rand.nextInt(platformPositions.length)];
        return new Vec2(platform.x, platform.y + 0.8f); // Slightly above platform
    }

    /**
     * Override the destroy method to also play a pickup sound effect.
     */

    @Override
    public void destroy()
    {
        pickupSound.play();
        super.destroy();
    }
}
