package game;

import java.awt.event.*;

public class Controller implements KeyListener {

    private static final float WALKING_SPEED = 4;
    private static final float JUMP_FORCE = 90;
    private static final float SPRINT_MULTIPLIER = 2.0f;

    private Player player;
    private Gamelevel level;

    private boolean isShiftPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;

    private boolean debug = false;
    private String controlScheme = "Arrow Keys"; // default

    public String getControlScheme() {
        return controlScheme;
    }

    public void setControlScheme(String scheme) {
        this.controlScheme = scheme;
        // You’ll also need to rebind your keyListener logic here,
        // e.g. if(scheme.equals("WASD")) use W/A/S/D instead of arrow codes.
    }



    public Controller(Player player, Gamelevel level) {
        this.player = player;
        this.level = level;
        if (debug) System.out.println("Controller initialized.");
        float speed = player.getMoveSpeed();
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (debug) System.out.println("Key pressed: " + KeyEvent.getKeyText(code));

        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : player.getSpeed();

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = true;
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_ESCAPE:
                System.exit(0); // Exit game on escape
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                upPressed = true;
                player.jump(JUMP_FORCE);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = true;
                rightPressed = false;
                player.flipHorizontal(false);
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                rightPressed = true;
                leftPressed = false;
                player.flipHorizontal(true);
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_CONTROL:
                player.shoot();
                break;
            case KeyEvent.VK_B:
                player.activateBoost();
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_P:
                if (level.isRunning()) {
                    level.stop();
                } else {
                    level.start();
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (debug) System.out.println("Key released: " + KeyEvent.getKeyText(code));

        switch (code) {
            case KeyEvent.VK_SHIFT:
                isShiftPressed = false;
                updatePlayerSpeed();
                break;
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                upPressed = false;
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                leftPressed = false;
                if (rightPressed) {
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
                    player.flipHorizontal(false);
                    updatePlayerSpeed();
                } else {
                    player.stopWalking();
                }
                break;
        }
    }

    private void updatePlayerSpeed() {
        float speed = isShiftPressed ? WALKING_SPEED * SPRINT_MULTIPLIER : player.getSpeed();

        if (leftPressed) {
            player.startWalking(-speed);
        } else if (rightPressed) {
            player.startWalking(speed);
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setLevel(Gamelevel level) {
        this.level = level;
    }
}
