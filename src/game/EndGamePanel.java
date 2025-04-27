package game;

import javax.swing.*;
import java.awt.*;

/**
 * EndGamePanel represents the panel shown when the game is over.
 * It provides "Restart" and "Exit" buttons for the user to choose an action.
 */

public class EndGamePanel extends JPanel {

    /**
     * Constructs an EndGamePanel with options to restart or exit the game.
     * @param onRestart a Runnable action to perform when "Restart" is clicked
     * @param onExit a Runnable action to perform when "Exit" is clicked
     */
    public EndGamePanel(Runnable onRestart, Runnable onExit) {
        setBackground(new Color(50,0,0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());

        // "GAME OVER" label
        JLabel over = new JLabel("GAME OVER");
        over.setAlignmentX(CENTER_ALIGNMENT);
        over.setFont(new Font("Arial Black", Font.BOLD, 48));
        over.setForeground(Color.RED);
        add(over);
        add(Box.createVerticalStrut(50));

        // "Restart" button
        JButton restartBtn = new JButton("Restart");
        restartBtn.setAlignmentX(CENTER_ALIGNMENT);
        restartBtn.setFont(new Font("Arial", Font.PLAIN, 24));
        restartBtn.addActionListener(e -> onRestart.run());
        add(restartBtn);
        add(Box.createVerticalStrut(20));

        // "Exit" button
        JButton exitBtn = new JButton("Exit");
        exitBtn.setAlignmentX(CENTER_ALIGNMENT);
        exitBtn.setFont(new Font("Arial", Font.PLAIN, 24));
        exitBtn.addActionListener(e -> onExit.run());
        add(exitBtn);

        add(Box.createVerticalGlue());
    }
}
