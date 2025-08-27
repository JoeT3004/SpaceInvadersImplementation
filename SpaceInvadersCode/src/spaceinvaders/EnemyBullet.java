package spaceinvaders;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class EnemyBullet extends GameObject {
    private static final int SPEED = 3; //Slower speed for easier gameplay
    //enemy bullet size
    private static final int WIDTH = 20; 
    private static final int HEIGHT = 40; 

    public EnemyBullet(int x, int y, BufferedImage image) {
        super(x, y, image);
    }

    @Override
    public void update() {
        y += SPEED; //Move the bullet down the screen
    }

    @Override
    public void render(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, WIDTH, HEIGHT, null);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT); //bounding box for collision detection
    }
}
