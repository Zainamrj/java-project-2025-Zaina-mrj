package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.event.*;

public class Controller implements KeyListener, MouseListener, StepListener {
    private static final float WALKING_SPEED = GameWorld.CELL_SIZE * 2;
    private static final float RUNNING_SPEED = WALKING_SPEED * 1.5f;
    private Player1 player;
    private WorldView view;
    private Vec2 mousePosition;
    private boolean isRunning;

    public Controller(Player1 player, WorldView view) {
        this.player = player;
        this.view = view;
        this.mousePosition = new Vec2(-1000, -1000);
        this.isRunning = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        float speed = isRunning ? RUNNING_SPEED : WALKING_SPEED;
        if (code == KeyEvent.VK_LEFT) {
            player.startWalking(-speed);
        } else if (code == KeyEvent.VK_RIGHT) {
            player.startWalking(speed);
        } else if (code == KeyEvent.VK_UP) {
            player.jump(10);
        } else if (code == KeyEvent.VK_SHIFT) {
            isRunning = true;
            if (player.getLinearVelocity().x != 0) {
                player.setLinearVelocity(new Vec2(
                        Math.signum(player.getLinearVelocity().x) * RUNNING_SPEED,
                        player.getLinearVelocity().y
                ));
            }
        } else if (code == KeyEvent.VK_SPACE) {
            // Implement special ability
            System.out.println("Special ability activated!");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT) {
            player.stopWalking();
        } else if (code == KeyEvent.VK_SHIFT) {
            isRunning = false;
            if (player.getLinearVelocity().x != 0) {
                player.setLinearVelocity(new Vec2(
                        Math.signum(player.getLinearVelocity().x) * WALKING_SPEED,
                        player.getLinearVelocity().y
                ));
            }
        }
    }

    // ... existing mouse methods ...

    @Override
    public void preStep(StepEvent stepEvent) {
        if (mousePosition.x != -1000 && mousePosition.y != -1000) {
            Vec2 playerPosition = player.getPosition();
            Vec2 direction = mousePosition.sub(playerPosition);
            direction.normalize();
            float speed = isRunning ? RUNNING_SPEED : WALKING_SPEED;
            player.setLinearVelocity(direction.mul(speed));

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

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    // ... existing postStep method ...
}
