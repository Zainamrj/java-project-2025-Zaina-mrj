package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.event.*;

public class Controller implements KeyListener {
    private static final float WALKING_SPEED = 4;
    private static final float JUMP_FORCE = 100;
    private boolean isShiftPressed = false;
    private final float SPRINT_MULTIPLIER = 2.0f;
    private final Player player;
    private final GameWorld gameWorld;

    // Track movement keys to handle diagonal movement properly
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;

    // For debugging
    private boolean debug = false;

    public Controller(Player player, GameWorld gameWorld) {
        this.player = player;
        this.gameWorld = gameWorld;
        if (debug) System.out.println("Controller initialized for player");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but required by KeyListener
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (debug) System.out.println("Key pressed: " + KeyEvent.getKeyText(e.getKeyCode()) + " (code: " + e.getKeyCode() + ")");

        int code = e.getKeyCode();
        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : player.getSpeed();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = true;
                // Update speed in real-time when shift is pressed
                updatePlayerSpeed();
                if (debug) System.out.println("Shift pressed - sprint enabled");
                break;
            case KeyEvent.VK_ESCAPE:
                if (debug) System.out.println("Escape pressed - ending game");
                gameWorld.endGame(false); // End game on escape
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                upPressed = true;
                // Only jump if player is on ground
                /*if (player.canJump()) {
                    System.out.println("Jump key pressed - jumping");
                    player.jump(JUMP_FORCE);
                } */
                player.jump(80);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = true;
                rightPressed = false; // Prioritize latest direction
                if (debug) System.out.println("Left key pressed - walking left");
                player.flipHorizontal(false); // Face left
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = true;
                leftPressed = false; // Prioritize latest direction
                if (debug) System.out.println("Right key pressed - walking right");
                player.flipHorizontal(true); // Face right
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_CONTROL:
                if (debug) System.out.println("Shoot key pressed - shooting");
                player.shoot();
                break;
            case KeyEvent.VK_B:
                if (debug) System.out.println("Boost key pressed - activating boost");
                player.activateBoost(); // Use a speed boost if available
                updatePlayerSpeed(); // Update speed immediately after boost
                break;
            case KeyEvent.VK_P:
                if (debug) System.out.println("Pause key pressed");
                // Pause/unpause game
                if (gameWorld.isRunning()) {
                    gameWorld.stop();
                } else {
                    gameWorld.start();
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (debug) System.out.println("Key released: " + KeyEvent.getKeyText(e.getKeyCode()));

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = false;
                updatePlayerSpeed(); // Update speed when shift is released
                if (debug) System.out.println("Shift released - sprint disabled");
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
            case KeyEvent.VK_SPACE:
                upPressed = false;
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = false;
                if (rightPressed) {
                    // If right is still pressed, keep moving right
                    player.flipHorizontal(true);
                    updatePlayerSpeed();
                } else {
                    player.stopWalking();
                }
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = false;
                if (leftPressed) {
                    // If left is still pressed, keep moving left
                    player.flipHorizontal(false);
                    updatePlayerSpeed();
                } else {
                    player.stopWalking();
                }
                break;
        }
    }

    // Update player speed based on current state
    private void updatePlayerSpeed() {
        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : player.getSpeed();

        if (leftPressed) {
            player.startWalking(-speed);
        } else if (rightPressed) {
            player.startWalking(speed);
        }
    }
}