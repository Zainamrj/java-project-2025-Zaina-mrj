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

    public Controller(Player player) {
        this.player = player;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used but required by KeyListener
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : WALKING_SPEED;

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = true;
                break;
            case KeyEvent.VK_ESCAPE:
                System.exit(0);
                break;
            case KeyEvent.VK_UP:
                if (player.getLinearVelocity().y == 0) { // Prevent mid-air jumping
                    player.jump(JUMP_FORCE);
                }
                break;
            case KeyEvent.VK_LEFT:
                player.startWalking(-speed);
                break;
            case KeyEvent.VK_RIGHT:
                player.startWalking(speed);
                break;
            case KeyEvent.VK_S:
                player.shoot();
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
                player.stopWalking();
                break;
        }
    }
}
