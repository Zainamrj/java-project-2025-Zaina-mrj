package game;

import city.cs.engine.*;

public class Recovery extends Pickup{
    public Recovery(World world) {
        super(world);
        addImage(new BodyImage("data/heart.png", 1));
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addHealth();
            this.destroy();

        }
    }

}