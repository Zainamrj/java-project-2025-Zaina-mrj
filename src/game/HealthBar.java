package game;

import java.awt.*;

public class HealthBar {

    private float maxHealth;
    private float currentHealth;

    public HealthBar(float maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
    }

    // Update the current health value
    public void setHealth(float health) {
        this.currentHealth = Math.max(0, Math.min(health, maxHealth));
    }

    public float getHealth() {
        return currentHealth;
    }

    public void draw(Graphics2D g, float x, float y, float width, float height) {
        // Background bar
        g.setColor(new Color(50, 50, 50, 180));
        g.fillRect((int) x, (int) y, (int) width, (int) height);

        // Animated health bar fill
        float healthRatio = currentHealth / maxHealth;
        int healthWidth = (int) (width * healthRatio);

        Color barColor;
        if (healthRatio > 0.6f) {
            barColor = Color.GREEN;
        } else if (healthRatio > 0.3f) {
            barColor = Color.YELLOW;
        } else {
            barColor = Color.RED;
        }

        g.setColor(barColor);
        g.fillRect((int) x, (int) y, healthWidth, (int) height);

        // Border
        g.setColor(Color.BLACK);
        g.drawRect((int) x, (int) y, (int) width, (int) height);
    }

}
