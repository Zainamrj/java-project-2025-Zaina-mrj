package game;

import city.cs.engine.*;

public class Player1 extends DynamicBody {
    private static final Shape playerShape = new BoxShape(1, 2);

    private static final BodyImage image =
            new BodyImage("data/player1.png", 2f);

    public Player1 (World world) {
        super(world, playerShape);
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

