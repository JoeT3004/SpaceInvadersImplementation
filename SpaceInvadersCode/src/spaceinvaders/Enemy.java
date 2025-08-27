package spaceinvaders;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.List;

public class Enemy extends GameObject {
    private static int direction = 4; //direction for all enemies
    private static final int MOVE_DOWN = 30;
    private static final int SCREEN_WIDTH = 1024;

    //size of enemies
    private static final int SCALE_WIDTH = 50; 
    private static final int SCALE_HEIGHT = 50;

    private BufferedImage alternateImage;
    private boolean usingAlternateImage = false;
    private long lastSwitchTime = 0; //last time enemy swich animation image
    private static final long SWITCH_DELAY = 2000; //milliseconds for the image to switch back

    private int points; //points

    public Enemy(int x, int y, BufferedImage image, BufferedImage alternateImage, int points) {
        super(x, y, image);
        this.alternateImage = alternateImage;
        this.points = points;
    }

    @Override
    public void update() {
        x += direction; //horizontal movement

        //check if an enemy hits the screen edge
        if (x >= SCREEN_WIDTH - SCALE_WIDTH || x <= 0) {
            changeDirectionAndMoveDown(Game.getInstance().getEnemies());
        }

        //image switching timer
        if (usingAlternateImage && System.currentTimeMillis() - lastSwitchTime > SWITCH_DELAY) {
            usingAlternateImage = false;
        }
    }

    @Override
    public void render(Graphics g) {
        if (image != null) {
            BufferedImage toRender = usingAlternateImage ? alternateImage : image;
            g.drawImage(toRender, x, y, SCALE_WIDTH, SCALE_HEIGHT, null);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, SCALE_WIDTH, SCALE_HEIGHT); //bounding box for collision detection
    }

    private static void changeDirectionAndMoveDown(List<GameObject> enemies) {
        direction = -direction; // Reverse direction

        for (GameObject enemy : enemies) {
            if (enemy instanceof Enemy) {
                ((Enemy) enemy).y += MOVE_DOWN; //move down the screen
            }
        }
    }

    public void shootBullet() {
        Game.getInstance().addEnemyBullet(GameFactory.createEnemyBullet(x + SCALE_WIDTH / 2, y + SCALE_HEIGHT));
        toggleImage(); //switch to alternate image to animate invaders
    }

    private void toggleImage() {
        usingAlternateImage = true;
        lastSwitchTime = System.currentTimeMillis(); //time of image switch
    }

    public int getPoints() {
        return points; //points for destroying enemy
    }
}