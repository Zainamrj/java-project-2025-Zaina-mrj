package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.event.*;

public class Controller implements KeyListener {
    private static final float WALKING_SPEED = 4;
    private static final float JUMP_FORCE = 12;
    private boolean isShiftPressed = false; // Changed from static to instance variable
    private final float SPRINT_MULTIPLIER = 2.0f;
    private final Player player;
    private final GameWorld gameWorld;

    // For debugging
    private boolean debug = true;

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
                if (debug) System.out.println("Shift pressed - sprint enabled");
                break;
            case KeyEvent.VK_ESCAPE:
                if (debug) System.out.println("Escape pressed - ending game");
                gameWorld.endGame(false); // End game on escape
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                if (player.getLinearVelocity().y == 0) { // Prevent mid-air jumping
                    if (debug) System.out.println("Jump key pressed - jumping");
                    player.jump(JUMP_FORCE);
                }
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                if (debug) System.out.println("Left key pressed - walking left");
                player.flipHorizontal(false); // Face left
                player.startWalking(-speed);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                if (debug) System.out.println("Right key pressed - walking right");
                player.flipHorizontal(true); // Face right
                player.startWalking(speed);
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_CONTROL:
                if (debug) System.out.println("Shoot key pressed - shooting");
                player.shoot();
                break;
            case KeyEvent.VK_B:
                if (debug) System.out.println("Boost key pressed - activating boost");
                player.activateBoost(); // Use a speed boost if available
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
                if (debug) System.out.println("Shift released - sprint disabled");
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_A:
            case KeyEvent.VK_D:
                if (debug) System.out.println("Movement key released - stopping");
                player.stopWalking();
                break;
        }
    }
}