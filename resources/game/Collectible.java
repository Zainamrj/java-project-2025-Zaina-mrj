package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Collectible extends DynamicBody {
    private static final Shape collectibleShape = new CircleShape(0.5f);

    private static BodyImage collectibleImage = new BodyImage("C:/Users/zaina/OneDrive/Documents/university materials/IN1007/java-project-2025-Zaina-mrj/data/collectible1.webp", 1f);

    static {
        String imagePath = "/data/collectible1.webp";
        if (Collectible.class.getResource(imagePath) == null) {
            throw new RuntimeException("Image not found: " + imagePath);
        }
        collectibleImage = new BodyImage(Collectible.class.getResource(imagePath).toExternalForm(), 1f);



    }

    public Collectible(World world, Vec2 position) {
        super(world, collectibleShape);
        addImage(collectibleImage);
        setPosition(position);
    }
}
