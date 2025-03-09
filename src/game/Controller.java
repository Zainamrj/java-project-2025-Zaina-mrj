package game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Controller implements KeyListener {
    private final Player player;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    public Controller(Player player) {
        this.player = player;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> {
                leftPressed = true;
                updateMovement();
            }
            case KeyEvent.VK_RIGHT -> {
                rightPressed = true;
                updateMovement();
            }
            case KeyEvent.VK_SPACE -> {
            }
            case KeyEvent.VK_S -> player.shoot(); // Shooting works instantly
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> {
                leftPressed = false;
                updateMovement();
            }
            case KeyEvent.VK_RIGHT -> {
                rightPressed = false;
                updateMovement();
            }
        }
    }

    private void updateMovement() {
        if (leftPressed && !rightPressed) {
            player.startWalking(-9); // Moves left
        } else if (rightPressed && !leftPressed) {
            player.startWalking(9); // Moves right
        } else {
            player.stopWalking(); // Stops only if no key is pressed
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
