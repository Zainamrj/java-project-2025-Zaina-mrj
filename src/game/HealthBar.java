package game;

import city.cs.engine.Body;
import city.cs.engine.World;
import org.jbox2d.common.Vec2;

import java.awt.*;

/**
 * Represents a health bar that visually tracks the health of a player or enemy in the game.
 *
 * <p>The HealthBar class provides methods to update, draw, and manage health status,
 * and triggers owner elimination when health depletes.</p>
 *
 * <p>The health bar changes color based on remaining health:
 * green for healthy, yellow for medium health, and red for low health.</p>
 *
 * @author
 */

public class HealthBar {

    private float maxHealth;
    private float currentHealth;
    private Body attachedTo;
    private Object owner;

    public HealthBar(World world, Object owner, boolean isPlayer) {
        this.owner = owner;
        this.maxHealth = isPlayer ? 3f : 4f;  // Example logic
        this.currentHealth = maxHealth;
    }

    public void setHealth(float health) {
        this.currentHealth = Math.max(0, Math.min(health, maxHealth));
        if (currentHealth <= 0) {
            destroyOwner();
        }
    }

    public void updatePosition() {
        if (attachedTo != null) {
            Vec2 pos = attachedTo.getPosition();
        }
    }


    public float getHealth() {
        return currentHealth;
    }

    public void draw(Graphics2D g, float x, float y, float width, float height) {
        float healthRatio = currentHealth / maxHealth;

        g.setColor(new Color(50, 50, 50, 180));
        g.fillRect((int) x, (int) y, (int) width, (int) height);

        Color barColor;
        if (healthRatio > 0.6f) {
            barColor = Color.GREEN;
        } else if (healthRatio > 0.3f) {
            barColor = Color.YELLOW;
        } else {
            barColor = Color.RED;
        }

        g.setColor(barColor);
        g.fillRect((int) x, (int) y, (int) (width * healthRatio), (int) height);

        g.setColor(Color.BLACK);
        g.drawRect((int) x, (int) y, (int) width, (int) height);
    }

    public void setAttachedTo(Body attachedTo) {
        this.attachedTo = attachedTo;
    }

    public void destroy() {
        attachedTo = null;
        owner = null;
    }

    private void destroyOwner() {
        if (owner instanceof Enemy) {
            ((Enemy) owner).eliminate();
        } else if (owner instanceof Player) {
            ((Player) owner).eliminate();
        }
    }
}
