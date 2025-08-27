package spaceinvaders;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Bullet extends GameObject {
    private static final int SPEED = 4; //speed of player bullet
    //size of player bullet
    private static final int WIDTH = 5;
    private static final int HEIGHT = 10;

    public Bullet(int x, int y, BufferedImage image) {
        super(x, y, image);
    }

    @Override
    public void update() {
        y -= SPEED; //move the bullet up the screen
    }

    @Override
    public void render(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, WIDTH, HEIGHT, null);
        } else {
        	System.out.println("bullet not loaded");
            g.fillRect(x, y, WIDTH, HEIGHT);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }
}
