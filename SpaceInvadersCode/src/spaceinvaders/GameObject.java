package spaceinvaders;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public abstract class GameObject {
    protected int x, y;
    protected BufferedImage image;

    public GameObject(int x, int y, BufferedImage image) {
        this.x = x;
        this.y = y;
        this.image = image;
    }

    public abstract void update();

    public void render(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, null);
        }
    }

    //getBounds method for collision detection
    public Rectangle getBounds() {
        if (image != null) {
            return new Rectangle(x, y, image.getWidth(), image.getHeight());
        } else {
            //created bounding box if no image is found
            return new Rectangle(x, y, 50, 50); 
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}
