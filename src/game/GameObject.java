package game;

import city.cs.engine.*;
import city.cs.engine.Shape;

import java.awt.*;

public abstract class GameObject extends Walker {
    public Object stopWalking;
    protected int health ;
    ;

    public GameObject(World world, Shape shape) {
        super(world, shape);
        this.health = 100;
    }



    public abstract void handleCollision(GameObject other);

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void draw(Graphics2D g) {
    }
}
