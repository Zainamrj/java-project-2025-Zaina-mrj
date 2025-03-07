package game;

import city.cs.engine.*;

public class Player extends DynamicBody {
    private static final Shape studentShape = new BoxShape(1, 2);

    private static final BodyImage image =
            new BodyImage("/data/character1.png", 4f);
    public Player(World world) {
        super(world, studentShape);
        addImage(image);
    }

    private int credits;

    {
        this.credits = 0; //Initialize credits to 0
    }


    // Getter for credits
    public int getCredits() {
        return credits;
    }

    // Setter for credits
    public void addCredits(int amount) {
        this.credits += amount;
    }
}
