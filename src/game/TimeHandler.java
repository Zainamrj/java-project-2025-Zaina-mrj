package game;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TimeHandler implements ActionListener {
    private GameWorld world;
    private int timeRemaining = 120; // 120 seconds (2 minutes) game time

    public TimeHandler(GameWorld world) {
        this.world = world;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        timeRemaining--;

        if (timeRemaining <= 0) {
            // Time's up - end the game
            world.setGameOver(true);
        }
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }

    public void addTime(int seconds) {
        timeRemaining += seconds;
    }
}