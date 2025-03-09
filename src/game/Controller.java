package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.event.*;

public class Controller implements KeyListener {
    private static final float WALKING_SPEED = 4;
    private static final float JUMP_FORCE = 12;
    private static boolean isShiftPressed = false;
    private final float SPRINT_MULTIPLIER = 2.0f;
    private final Player player;
    private final GameWorld gameWorld;

    public Controller(Player player, GameWorld gameWorld) {
        this.player = player;
        this.gameWorld = gameWorld;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but required by KeyListener
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : player.getSpeed();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = true;
                break;
            case KeyEvent.VK_ESCAPE:
                gameWorld.endGame(false); // End game on escape
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                if (player.getLinearVelocity().y == 0) { // Prevent mid-air jumping
                    player.jump(JUMP_FORCE);
                }
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                player.flipHorizontal(false); // Face left
                player.startWalking(-speed);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                player.flipHorizontal(true); // Face right
                player.startWalking(speed);
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_CONTROL:
                player.shoot();
                break;
            case KeyEvent.VK_B:
                player.activateBoost(); // Use a speed boost if available
                break;
            case KeyEvent.VK_P:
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

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = false;
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_A:
            case KeyEvent.VK_D:
                player.stopWalking();
                break;
        }
    }
}





