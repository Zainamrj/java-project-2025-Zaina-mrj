package game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Controller implements KeyListener {

    private Player player;

    public Controller(Player player) {
        this.player = player;
    }



    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_LEFT: player.startWalking(-9); break;
            case KeyEvent.VK_RIGHT: player.startWalking(9); break;
            case KeyEvent.VK_SPACE: player.jump(15 );   break;
            case KeyEvent.VK_S: player.shoot(); break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT: player.stopWalking(); break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
   }

}