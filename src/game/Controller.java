package game;

import city.cs.engine.UserView;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Key handler to control an Walker.
 */
public class Controller extends KeyAdapter {
<<<<<<< HEAD
    private static final float WALKING_SPEED = 4;
    private Player1 body;

<<<<<<< HEAD
    public Controller(Player1 body) {
        this.body = body;
=======
public class Controller implements KeyListener, MouseListener, StepListener {
=======
>>>>>>> parent of d13129d (added player controls)
    private static final float WALKING_SPEED = 4;
    private Player1 body;

<<<<<<< HEAD
    public Controller(Player1 player, WorldView view) {
        this.player = player;
        this.view = view;
        // Initialize mouse position off-screen
        this.mousePosition = new Vec2(-1000, -1000);
>>>>>>> parent of 35bec1a (controller updated)
=======
    public Controller(Player1 body) {
        this.body = body;
>>>>>>> parent of d13129d (added player controls)
    }

    /**
     * Handle key presses for walking and jumping.
     * @param e description of the key event
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_Q) { // Q = quit
            System.exit(0);
        } else if (code == KeyEvent.VK_LEFT) {
            body.startWalking(-WALKING_SPEED); // move left
        } else if (code == KeyEvent.VK_RIGHT) {
            body.startWalking(WALKING_SPEED); // move right
        }
    }

    /**
     * Handle key releases
     * @param e description of the key event
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            body.stopWalking();
        } else if (code == KeyEvent.VK_RIGHT) {
            body.stopWalking();
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
    public void setBody(Player1 body) {
        this.body = body;
=======
    @Override
    public void keyTyped(KeyEvent e) {
    }

    // MouseListener methods
    @Override
    public void mousePressed(MouseEvent e) {
        mousePosition = view.viewToWorld(e.getPoint());
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        mousePosition = new Vec2(-1000, -1000); // Move off-screen when released
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    // StepListener method
    @Override
    public void preStep(StepEvent stepEvent) {
        if (mousePosition.x != -1000 && mousePosition.y != -1000) {
            Vec2 playerPosition = player.getPosition();
            Vec2 direction = mousePosition.sub(playerPosition);
            direction.normalize();
            player.setLinearVelocity(direction.mul(WALKING_SPEED));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
>>>>>>> parent of 35bec1a (controller updated)
=======
    public void setBody(Player1 body) {
        this.body = body;
>>>>>>> parent of d13129d (added player controls)
    }
}
