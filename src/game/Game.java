package game;

import city.cs.engine.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import javax.sound.sampled.*;

/**
 * The main launcher class for the Forest Escape game.
 *
 * <p>This class handles the main menu, settings menu, game initialization,
 * gameplay, level progression, sound management, and end-game handling.</p>
 *
 * <p>It integrates city.cs.engine for game physics and uses Swing components
 * for UI dialogs and settings adjustments.</p>
 *
 * @author
 */
public class Game {

    private Gamelevel world;
    private GameView view;
    private Controller controller;
    private SoundClip gameMusic;
    private JFrame frame;
    private boolean isMuted = false;

    public GameView getView() {
        return view;
    }

    /**
     * Constructs the Game instance and launches the main menu.
     */
    public Game() {
        showMainMenu();
    }

    /**
     * Displays the main menu and handles navigation to start the game,
     * open settings, or exit the game.
     */

    private void showMainMenu() {
        String[] options = {"Start Game", "Settings", "Exit"};
        int choice;
        do {
            choice = JOptionPane.showOptionDialog(
                    null,
                    "Welcome to Forest Escape!",
                    "Main Menu",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );
            if (choice == 1) {
                showSettings();
            } else break;
        } while (true);

        if (choice == 0) {
            initGame();
        } else {
            System.exit(0);
        }
    }

    /**
     * Displays the settings dialog allowing volume control, mute toggle,
     * and control scheme selection.
     */
    private void showSettings() {

        JSlider volumeSlider = new JSlider(0, 100, 50);
        float vol = volumeSlider.getValue() / 100f;
        vol = Math.max(0.05f, vol);
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(true);

        JCheckBox muteCheckbox = new JCheckBox("Mute Music");
        muteCheckbox.setSelected(isMuted);

        String[] schemes = {"Arrow Keys", "WASD"};
        JComboBox<String> controlCombo = new JComboBox<>(schemes);
        if (controller != null) {
            controlCombo.setSelectedItem(controller.getControlScheme());
        }

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Music Volume:"));
        panel.add(volumeSlider);
        panel.add(muteCheckbox);
        panel.add(new JLabel("Control Scheme:"));
        panel.add(controlCombo);

        int result = JOptionPane.showConfirmDialog(
                frame,
                panel,
                "Settings",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {
            setMuted(muteCheckbox.isSelected());

            if (gameMusic != null && !isMuted) {
                gameMusic.loop();
                setClipVolume(gameMusic, vol);
            }

            if (controller != null) {
                String scheme = (String) controlCombo.getSelectedItem();
                controller.setControlScheme(scheme);
            }
        }
    }

    /**
     * Mutes or unmutes the background game music.
     *
     * @param muted true to mute, false to unmute
     */
    public void setMuted(boolean muted) {
        isMuted = muted;
        if (gameMusic != null) {
            if (muted) {
                gameMusic.stop();
            } else {
                gameMusic.loop();
            }
        }
    }

    /**
     * Checks whether the game music is muted.
     *
     * @return true if muted, false otherwise
     */
    public boolean isMuted() {
        return isMuted;
    }


    /**
     * Initializes the game environment, starting the first level, setting
     * up music, and preparing the game window and controls.
     */
    private void initGame() {
        world = new Level1();
        world.startLevelTimer();
        world.setGame(this);

        if (gameMusic == null) {
            try {
                gameMusic = new SoundClip("data/gametheme.wav");
                setClipVolume(gameMusic, 0.5f);
                if (!isMuted) {
                    gameMusic.loop();
                }
            } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                System.err.println("Sound error: " + e);
            }
        } else {
            if (!isMuted) {
                gameMusic.loop();
            } else {
                gameMusic.stop();
            }
        }

        view = new GameView(world, this, 1000, 800);
        ImageIcon soundOnIconOriginal = new ImageIcon("data/speaker_on.png");
        ImageIcon soundOffIconOriginal = new ImageIcon("data/speaker_off.png");

        Image scaledOn = soundOnIconOriginal.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        Image scaledOff = soundOffIconOriginal.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);

        final ImageIcon soundOnIcon = new ImageIcon(scaledOn);
        final ImageIcon soundOffIcon = new ImageIcon(scaledOff);

        JButton soundToggleButton = new JButton(isMuted ? soundOffIcon : soundOnIcon);
        soundToggleButton.setFocusable(false);
        soundToggleButton.setContentAreaFilled(false);
        soundToggleButton.setBorderPainted(false);
        soundToggleButton.setBounds(960, 10, 30, 30);

        soundToggleButton.addActionListener(e -> {
            isMuted = !isMuted;
            soundToggleButton.setIcon(isMuted ? soundOffIcon : soundOnIcon);
            if (gameMusic != null) {
                if (isMuted) {
                    gameMusic.stop();
                } else {
                    gameMusic.loop();
                    setClipVolume(gameMusic, 0.5f); // restore volume when unmuting
                }
            }
        });




// Use layered pane to overlay the button on top of view
        JLayeredPane layeredPane = new JLayeredPane();
        view.setBounds(0, 0, 1000, 800);
        layeredPane.setPreferredSize(new Dimension(1000, 800));
        layeredPane.add(view, JLayeredPane.DEFAULT_LAYER);
        layeredPane.add(soundToggleButton, JLayeredPane.PALETTE_LAYER);

        world.addStepListener(view);
        controller = new Controller(world.getPlayer(), world);

        frame = new JFrame("Forest Escape");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setContentPane(layeredPane);
        frame.pack();
        frame.setLocationRelativeTo(null);

        view.addKeyListener(controller);
        frame.addKeyListener(controller);
        view.setFocusable(true);
        frame.addWindowFocusListener(new WindowAdapter() {
            public void windowGainedFocus(WindowEvent e) {
                view.requestFocusInWindow();
            }
        });
        view.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                view.requestFocusInWindow();
            }
        });

        frame.setVisible(true);
        world.start();
        view.requestFocusInWindow();
    }

    /**
     * Displays the end game screen and prompts the player to restart or exit.
     */
    public void showEndGame() {
        world.stop();
        String[] opts = {"Restart", "Exit"};
        int c = JOptionPane.showOptionDialog(
                frame,
                "Game Over!",
                "End Game",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opts,
                opts[0]
        );
        if (c == 0) {
            frame.dispose();
            showMainMenu();
        } else {
            System.exit(0);
        }
    }
    /**
     * Sets the volume for the given SoundClip.
     *
     * @param clip the SoundClip whose volume to set
     * @param volume a float value between 0.05 and 1.0 representing volume level
     */
    public void setClipVolume(SoundClip clip, float volume) {
        if (clip == null) return;

        try {
            if (isMuted) {
                clip.stop();
                return;
            }

            // Prevent volume = 0.0 (avoids illegal dB)
            volume = Math.max(0.05f, Math.min(volume, 1.0f)); // use 5% as minimum

            float minGain = -80f;
            float maxGain = 0f;
            float gain = minGain + (maxGain - minGain) * volume;

            System.out.println("Setting gain: " + gain + " dB (volume slider = " + volume + ")");
            clip.setVolume(gain);
        } catch (Exception e) {
            System.err.println("Failed to set volume: " + e.getMessage());
        }
    }

    /**
     * Proceeds to the next game level or shows the end game screen if all levels are completed.
     */
    public void goToNextLevel() {
        int timeTaken = world.getLevelTimeInSeconds();
        int m = timeTaken / 60, s = timeTaken % 60;
        String t = m + "m " + s + "s";
        int score = world.getPlayer().getScore();

        world.stop();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {}

        JPanel panel = new JPanel();
        panel.setBackground(new Color(173, 216, 230));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("LEVEL COMPLETE!");
        title.setFont(new Font("Arial Black", Font.BOLD, 42));
        title.setForeground(new Color(50, 205, 50));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(20));
        panel.add(title);
        panel.add(Box.createVerticalStrut(20));
        JLabel timeLbl = new JLabel("TIME:  " + t);
        timeLbl.setFont(new Font("Arial", Font.BOLD, 28));
        timeLbl.setForeground(new Color(0, 191, 255));
        timeLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(timeLbl);
        JLabel scoreLbl = new JLabel("SCORE: " + score);
        scoreLbl.setFont(new Font("Arial", Font.BOLD, 28));
        scoreLbl.setForeground(new Color(255, 215, 0));
        scoreLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(scoreLbl);
        panel.add(Box.createVerticalStrut(20));

        int c = JOptionPane.showOptionDialog(
                frame, panel, "Level Complete",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                new String[]{"Next Level"},
                "Next Level"
        );

        if (c == 0) {
            if (world instanceof Level1) {
                world = new Level2();
            } else if (world instanceof Level2) {
                world = new Level3();
            } else {
                showEndGame();
                return;
            }

            world.startLevelTimer();
            world.setGame(this);
            view.setWorld(world);
            view.setLevel(world);
            world.populateLevel();
            controller.setPlayer(world.getPlayer());
            world.addStepListener(new StepListener() {
                public void preStep(StepEvent e) {}
                public void postStep(StepEvent e) {
                    view.setCentre(world.getPlayer().getPosition());
                }
            });
            world.start();
            view.requestFocusInWindow();
        } else {
            showEndGame();
        }
    }

    /**
     * Main method to launch the game.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Game::new);
    }
}
