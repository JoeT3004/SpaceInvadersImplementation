package spaceinvaders;

import java.awt.image.BufferedImage;

public class GameFactory {
    public static Player createPlayer(int x, int y) {
        BufferedImage image = ResourceLoader.loadImage("images/player.png");
        return new Player(x, y, image);
    }

    public static Enemy createEnemy(int x, int y, String type) {
        BufferedImage image = null;
        BufferedImage alternateImage = null;
        int points = 0;

        //3 rows of different type aliens in a switch statement
        switch (type) {
            case "top":
                image = ResourceLoader.loadImage("images/alien10.png");
                points = 50;
                alternateImage = ResourceLoader.loadImage("images/alien10.1.png");
                
                break;
            case "middle":
                image = ResourceLoader.loadImage("images/alien12.png");
                points = 20;
                alternateImage = ResourceLoader.loadImage("images/alien12.1.png");
                
                break;
            case "bottom":
                image = ResourceLoader.loadImage("images/alien20.png");
                points = 10;
                alternateImage = ResourceLoader.loadImage("images/alien20.1.png");
                
                break;
        }

        return new Enemy(x, y, image, alternateImage, points);
    }

    public static EnemyBullet createEnemyBullet(int x, int y) {
        BufferedImage image = ResourceLoader.loadImage("images/bullet.png");
        return new EnemyBullet(x, y, image);
    }

    public static Bullet createPlayerBullet(int x, int y) {
        BufferedImage image = ResourceLoader.loadImage("images/playerbullet.png");
        return new Bullet(x, y, image);
    }
} 