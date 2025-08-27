package spaceinvaders;

import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.event.KeyEvent;

public class InputHandler {
    private Player player;

    public InputHandler(Player player) {
        this.player = player;
        
        //Input movement

        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {
            @Override
            public boolean dispatchKeyEvent(KeyEvent ke) {
                if (ke.getID() == KeyEvent.KEY_PRESSED) {
                    switch (ke.getKeyCode()) {
                    //move left and right with arrow keys
                        case KeyEvent.VK_LEFT:
                            player.moveLeft();
                            break;
                        case KeyEvent.VK_RIGHT:
                            player.moveRight();
                            break;
                        //Move left and right with 'a' and 'd'
                        case KeyEvent.VK_A:
                            player.moveLeft();
                            break;
                        case KeyEvent.VK_D:
                            player.moveRight();
                            break;
                        //can shoot with both spacebar and up arrow
                        case KeyEvent.VK_SPACE:
                            shootBullet();
                            break;
                        case KeyEvent.VK_UP:
                            shootBullet();
                            break;
                    }
                }
                return true;
            }
        });
    }
    
    //create bullet after input
    private void shootBullet() {
        Bullet bullet = GameFactory.createPlayerBullet(player.getX() + 20, player.getY() - 10);
        Game.getInstance().addBullet(bullet);
    }
}
