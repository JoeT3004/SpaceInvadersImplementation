package spaceinvaders;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Explosion extends GameObject {
    private int timer = 30; //how long explosion is shown

    public Explosion(int x, int y) {
        super(x, y, loadImage("images/explode.png"));
    }

    @Override
    //each frame timer is reduced from 30 by 1
    public void update() {
        timer = timer - 1;
    }

    @Override
    public void render(Graphics g) {
        if (image != null && timer > 0) {
            g.drawImage(image, x, y, null);
        }
    }

    //check explosion timer, remove if less than 0
    public boolean isExpired() {
        return timer <= 0;
    }

    // Load explosion image
    private static BufferedImage loadImage(String path) {
        try {
            return ImageIO.read(new File(path));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
