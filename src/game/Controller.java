package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.awt.event.*;

public class Controller implements KeyListener, MouseListener, StepListener {
    private static final float WALKING_SPEED = GameWorld.CELL_SIZE * 2 ;
    private Player1 player;
    private WorldView view;
    private Vec2 mousePosition;

    public Controller(Player1 player, WorldView view) {
        this.player = player;
        this.view = view;
        // Initialize mouse position off-screen
        this.mousePosition = new Vec2(-1000, -1000);
    }

    public Controller(Player1 player) {
    }

    // KeyListener methods
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT) {
            player.startWalking(-WALKING_SPEED);
        } else if (code == KeyEvent.VK_RIGHT) {
            player.startWalking(WALKING_SPEED);
        } else if (code == KeyEvent.VK_UP) {
            player.jump(10);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT) {
            player.stopWalking();
        }
    }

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

            // Snap to grid
            player.setPosition(new Vec2(
                    Math.round(player.getPosition().x / GameWorld.CELL_SIZE) * GameWorld.CELL_SIZE,
                    Math.round(player.getPosition().y / GameWorld.CELL_SIZE) * GameWorld.CELL_SIZE
            ));
        }
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }
}
