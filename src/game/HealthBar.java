package game;

import java.awt.*;

public class HealthBar {
    private int maxHealth;
    private int currentHealth;

    public HealthBar(int maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
    }


    public void setHealth(int newHealth) {
        this.currentHealth = Math.max(0, Math.min(maxHealth, newHealth));
    }

    public void draw(Graphics2D g, float x, float y, float width, float height) {
        float healthPercent = (float) currentHealth / maxHealth;
        Color barColor = healthPercent > 0.6f ? Color.GREEN :
                healthPercent > 0.3f ? Color.YELLOW : Color.RED;

        g.setColor(Color.GRAY);
        g.fillRect((int)x, (int)y, (int)width, (int)height);

        g.setColor(barColor);
        g.fillRect((int)x, (int)y, (int)(width * healthPercent), (int)height);

        g.setColor(Color.BLACK);
        g.drawRect((int)x, (int)y, (int)width, (int)height);
    }
}
