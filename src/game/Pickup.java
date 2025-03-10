package game;

import city.cs.engine.*;

public class Pickup extends DynamicBody implements CollisionListener {
    public Pickup(World world) {
        super(world);

        Shape shape = new CircleShape(0.2f);
        SolidFixture fixture = new SolidFixture(this, shape);

        fixture.setFriction(1.0f);
        fixture.setRestitution(0.2f);
        fixture.setDensity(1.0f);

        addImage(new BodyImage("data/moneybag.png", 1.8f));

        addCollisionListener(this);
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addScore(10); // Add 10 points to score instead of just counting coins
            this.destroy();
        }
    }
}
