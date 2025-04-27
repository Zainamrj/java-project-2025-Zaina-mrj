package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MainMenuPanel extends JPanel {
    private static final Color BACKGROUND_COLOR = new Color(30, 30, 30);
    private static final Color TITLE_COLOR = new Color(100, 255, 100); // Brighter Green
    private static final Color BUTTON_COLOR = new Color(50, 50, 50);    // Darker Buttons
    private static final Color BUTTON_TEXT_COLOR = Color.WHITE;
    private static final Font TITLE_FONT = new Font("Arial Black", Font.BOLD, 62); // Larger Title
    private static final Font BUTTON_FONT = new Font("Arial", Font.PLAIN, 28);     // Larger Buttons

    public MainMenuPanel(Runnable onStart, Runnable onSettings, Runnable onExit) {
        // Set Panel Properties
        setBackground(BACKGROUND_COLOR);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50)); // Add Padding

        // Title Label
        JLabel title = new JLabel("FOREST ESCAPE");
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setFont(TITLE_FONT);
        title.setForeground(TITLE_COLOR);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 60, 0)); // Spacing Below Title
        add(title);

        // Button Style Configuration
        ButtonUI buttonUI = new ButtonUI();

        // Start Button
        JButton startBtn = createStyledButton("Start Game", onStart, buttonUI);
        add(startBtn);
        add(Box.createVerticalStrut(10)); // Increased Spacing

        // Settings Button
        JButton settingsBtn = createStyledButton("Settings", onSettings, buttonUI);
        add(settingsBtn);
        add(Box.createVerticalStrut(10)); // Increased Spacing

        // Exit Button
        JButton exitBtn = createStyledButton("Exit", onExit, buttonUI);
        add(exitBtn);

        // Add glue to center buttons vertically
        add(Box.createVerticalGlue());
    }

    private JButton createStyledButton(String text, Runnable action, ButtonUI ui) {
        JButton button = new JButton(text);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setFont(BUTTON_FONT);
        button.setForeground(BUTTON_TEXT_COLOR);
        button.setBackground(BUTTON_COLOR);
        button.setUI(ui);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setMaximumSize(new Dimension(250, 60));
        button.addActionListener(e -> action.run());
        return button;
    }

    // Custom ButtonUI for enhanced aesthetics
    private static class ButtonUI extends javax.swing.plaf.basic.BasicButtonUI {
        @Override
        public void installUI(JComponent c) {
            super.installUI(c);
            AbstractButton button = (AbstractButton) c;
            button.setOpaque(false);
            button.setContentAreaFilled(false);
            button.setFocusable(false);
        }

        @Override
        public void paint(Graphics g, JComponent c) {
            AbstractButton button = (AbstractButton) c;
            paintBackground(g, button);
            super.paint(g, c);
        }

        private void paintBackground(Graphics g, AbstractButton b) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (b.getModel().isPressed()) {
                g2d.setColor(b.getBackground().darker());
            } else if (b.getModel().isRollover()) {
                g2d.setColor(b.getBackground().brighter());
            } else {
                g2d.setColor(b.getBackground());
            }

            int width = b.getWidth();
            int height = b.getHeight();
            g2d.fillRoundRect(0, 0, width, height, 20, 20);
            g2d.dispose();
        }
    }
}
