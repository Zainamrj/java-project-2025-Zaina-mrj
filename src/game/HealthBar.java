package game;

import city.cs.engine.Body;

import java.awt.*;

public class HealthBar {

    private Body attachedTo;
    private Object owner;

    private int maxHealth;
    private int currentHealth;

    public HealthBar(int maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
    }

    public void setOwner(Object owner) {
        this.owner = owner;
    }

    public void setHealth(int health) {
        this.currentHealth = Math.max(0, Math.min(health, maxHealth));
        if (currentHealth <= 0) {
            destroyOwner();
        }
    }

    public int getHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void draw(Graphics2D g, float x, float y, float width, float height) {
        float healthPercent = (float) currentHealth / maxHealth;

        g.setColor(Color.GRAY);
        g.fillRect((int)x, (int)y, (int)width, (int)height);

        if (healthPercent > 0.6f) {
            g.setColor(Color.GREEN);
        } else if (healthPercent > 0.3f) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.RED);
        }

        g.fillRect((int)x, (int)y, (int)(width * healthPercent), (int)height);

        g.setColor(Color.BLACK);
        g.drawRect((int)x, (int)y, (int)width, (int)height);
    }

    public Body getAttachedTo() {
        return attachedTo;
    }

    public void setAttachedTo(Body attachedTo) {
        this.attachedTo = attachedTo;
    }

    // 👇 NEW: Automatically track an owner and its Body
    public void track(Object owner, Body body) {
        this.owner = owner;
        this.attachedTo = body;
    }

    // 👇 NEW: Update position of the health bar to follow attached body
    public void updatePosition() {
        if (attachedTo != null) {
            // Optional: add logic to update rendering position or flags
            // Example: store position in a float field to be used in draw()
        }
    }

    // 👇 NEW: Cleanup function
    public void destroy() {
        attachedTo = null;
        owner = null;
        // Optional: additional cleanup like removing from rendering list
    }

    public void update() {
        // Optional animations or visuals
    }

    public void destroyOwner() {
        if (owner instanceof Enemy) {
            ((Enemy) owner).eliminate();
        } else if (owner instanceof Player) {
            ((Player) owner).eliminate();
        }
    }
}
