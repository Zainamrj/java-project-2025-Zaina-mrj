


package game;

import city.cs.engine.*;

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

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Player player) {
            player.addBullet();
            this.destroy();
        }
    }
}




