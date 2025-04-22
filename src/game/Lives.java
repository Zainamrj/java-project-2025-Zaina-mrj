package game;

import city.cs.engine.*;

public class Lives extends Boost {
    public Lives(World world) {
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
