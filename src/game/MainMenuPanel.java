package game;

import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    public MainMenuPanel(Runnable onStart, Runnable onSettings, Runnable onExit) {
        setBackground(new Color(30,30,30));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(Box.createVerticalGlue());

        JLabel title = new JLabel("FOREST ESCAPE");
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setFont(new Font("Arial Black", Font.BOLD, 48));
        title.setForeground(Color.GREEN);
        add(title);
        add(Box.createVerticalStrut(50));

        JButton startBtn = new JButton("Start Game");
        startBtn.setAlignmentX(CENTER_ALIGNMENT);
        startBtn.setFont(new Font("Arial", Font.PLAIN, 24));
        startBtn.addActionListener(e -> onStart.run());
        add(startBtn);
        add(Box.createVerticalStrut(20));

        JButton settingsBtn = new JButton("Settings");
        settingsBtn.setAlignmentX(CENTER_ALIGNMENT);
        settingsBtn.setFont(new Font("Arial", Font.PLAIN, 24));
        settingsBtn.addActionListener(e -> onSettings.run());
        add(settingsBtn);
        add(Box.createVerticalStrut(20));

        JButton exitBtn = new JButton("Exit");
        exitBtn.setAlignmentX(CENTER_ALIGNMENT);
        exitBtn.setFont(new Font("Arial", Font.PLAIN, 24));
        exitBtn.addActionListener(e -> onExit.run());
        add(exitBtn);

        add(Box.createVerticalGlue());
    }
}
