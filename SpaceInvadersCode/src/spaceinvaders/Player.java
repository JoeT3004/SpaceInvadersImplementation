package spaceinvaders;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Player extends GameObject {
    private int speed = 15;
    private int lives = 3; // Add lives property

    public Player(int x, int y, BufferedImage image) {
        super(x, y, image);
    }

    public void moveLeft() {
        x -= speed;
    }

    public void moveRight() {
        x += speed;
    }

    public int getLives() {
        return lives;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--; // Decrement lives only if greater than 0
        }
    }


    public void resetLives() {
        lives = 3;
    }
    
    @Override
    public Rectangle getBounds() {
        if (image != null) {
            return new Rectangle(x, y, image.getWidth(), image.getHeight());
        } else {
            return new Rectangle(x, y, 50, 50); // Default size
        }
    }

    
    @Override
    public void update() {
        // Player-specific update logic, if any
    }
}
