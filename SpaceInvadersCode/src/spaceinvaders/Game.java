package spaceinvaders;


import javax.swing.JPanel; 
import java.awt.Color; // Used to set the background
import java.awt.Graphics; 
import java.util.ArrayList; //Manages dynamic lists of game objects.
import java.util.List; // managing collections for enemies and bullets.
import java.util.Random; //used for alien bullet firing.

public class Game extends JPanel implements Runnable {
    private static Game instance; //Singleton instance of the game.
    private Player player; //player object
    private List<GameObject> enemies; // list of enemies.
    private List<GameObject> bullets; //list of bullets
    private List<GameObject> explosions; //list of explosions
    private CollisionHandler collisionChain; //
    private Scoreboard scoreboard; 
    private long lastBulletTime = 0; //last bullet that was fired
    private static final long BULLET_DELAY = 100; //delay between bullet fires
    private Random random; //random bullet fire for alien

    //Initialiser
    private Game() {
    	//place player in correct position to start game
        this.player = GameFactory.createPlayer(100, 600); 
        this.enemies = new ArrayList<>(); 
        this.bullets = new ArrayList<>(); 
        this.explosions = new ArrayList<>(); 
        this.scoreboard = new Scoreboard(); 
        this.collisionChain = setupCollisionChain(); //Set up the collision handling chain.
        this.random = new Random(); 

        resetAliens(); 
        new Thread(this).start(); //start the game loop
    }

    //only one Game.class instance exists
    //singleton
    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }

    //input handling for the player.
    public void initializeInputHandler() {
        new InputHandler(player);
    }

    //Creates the collision handling chain of responsibility
    //2 Chain responsibility due to the bullet handler of both enemy and player
    private CollisionHandler setupCollisionChain() {
        CollisionHandler bulletHandler = new BulletCollisionHandler();
        CollisionHandler enemyBulletHandler = new EnemyBulletCollisionHandler();
        CollisionHandler playerHandler = new PlayerCollisionHandler();

        bulletHandler.setNextHandler(enemyBulletHandler);
        enemyBulletHandler.setNextHandler(playerHandler);

        return bulletHandler;
    }

    //bullet delay
    public void addBullet(GameObject bullet) {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastBulletTime >= BULLET_DELAY) {
            bullets.add(bullet);
            lastBulletTime = currentTime;
        }
    }

  
    public void addEnemyBullet(GameObject bullet) {
        bullets.add(bullet);
    }

    public void addExplosion(GameObject explosion) {
        explosions.add(explosion);
    }

    public void removeGameObject(GameObject object) {
        bullets.remove(object);
        enemies.remove(object);
        explosions.remove(object);
    }

    //return lists
    public List<GameObject> getEnemies() {
        return enemies;
    }

    public List<GameObject> getBullets() {
        return bullets;
    }

    public Scoreboard getScoreboard() {
        return scoreboard;
    }

    // repaints the game at regular intervals
    @Override
    public void run() {
        while (true) {
            updateGameObjects(); // Update all game objects
            repaint(); //redraw the screen
            try {
                Thread.sleep(16); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    
    private void updateGameObjects() {
        player.update(); 

        List<GameObject> toRemove = new ArrayList<>();

        for (GameObject enemy : new ArrayList<>(enemies)) {
            enemy.update();

            //random enemy bullets
            if (random.nextInt(3000) < 5) {
                ((Enemy) enemy).shootBullet();
            }

            //checks enemies position in relation to player position
            if (enemy.getY() >= player.getY() - 80) { //adjusted so player loses life in correst position
                player.loseLife(); 
                resetAliens(); //reset aliens after enemy reaches player position.
                if (player.getLives() <= 0) {
                    System.out.println("Game Over!"); 
                    System.out.println("Final Score: " + scoreboard.getScore()); 
                    System.exit(0); //exit
                }
                break;
            }
        }

        //removes bullet off screen to reduce computer load
        for (GameObject bullet : new ArrayList<>(bullets)) {
            bullet.update();
            if (bullet.getY() < 0 || bullet.getY() > getHeight()) {
                toRemove.add(bullet);
            }
        }

        //remove explosions after existing longer than needed
        for (GameObject explosion : new ArrayList<>(explosions)) {
            explosion.update();
            if (explosion instanceof Explosion && ((Explosion) explosion).isExpired()) {
                toRemove.add(explosion);
            }
        }

        //remvoe objects when needed
        for (GameObject obj : toRemove) {
            removeGameObject(obj);
        }

        checkCollisions(); // Handle all collisions.

        if (enemies.isEmpty()) {
            scoreboard.increaseScore(1000); //bonus if all enemies have been defeated
            resetAliens(); //respawn invaders
        }
    }

    //checks all collisions in game
    private void checkCollisions() {
        List<GameObject> toRemove = new ArrayList<>();
        List<GameObject> allObjects = new ArrayList<>();
        allObjects.addAll(bullets); //include both player and enemy bullets.
        allObjects.addAll(enemies);
        allObjects.add(player); //player for collision checks.

        for (GameObject obj1 : new ArrayList<>(allObjects)) {
            for (GameObject obj2 : new ArrayList<>(allObjects)) {
                if (obj1 != obj2 && obj1.getBounds().intersects(obj2.getBounds())) {
                    collisionChain.handleCollision(obj1, obj2);

                    //player bullet and invader collision
                    if (obj1 instanceof Bullet && obj2 instanceof Enemy) {
                        scoreboard.increaseScore(((Enemy) obj2).getPoints());
                        toRemove.add(obj2);
                    } else if (obj2 instanceof Bullet && obj1 instanceof Enemy) {
                        scoreboard.increaseScore(((Enemy) obj1).getPoints());
                        toRemove.add(obj1);
                    }

                    //remove bullet after collision
                    if (obj1 instanceof Bullet || obj2 instanceof Bullet) {
                        toRemove.add(obj1);
                        toRemove.add(obj2);
                    }
                }
            }
        }

        for (GameObject obj : toRemove) {
            removeGameObject(obj);
        }
    }


    public void resetAliensOnCollision() {
        resetAliens();
    }

    //Respawns aliens and clears bullets
    private void resetAliens() {
        AlienSpawner spawner = new AlienSpawner();
        enemies = spawner.spawnAliens(50, 50, 3, 5);
        bullets.clear(); // Clear all bullets.
    }

    //rendering of all objects
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK); //background colour
        g.fillRect(0, 0, getWidth(), getHeight());

        //enforce screen boundaries.
        if (player.getX() < 0) player.setX(0);
        if (player.getX() > getWidth() - 50) player.setX(getWidth() - 50);
        player.render(g);

        
        for (GameObject enemy : enemies) enemy.render(g);
        for (GameObject bullet : bullets) bullet.render(g);
        for (GameObject explosion : explosions) explosion.render(g);

        
        scoreboard.render(g);
        g.setColor(Color.WHITE);
        g.drawString("Lives: " + player.getLives(), 10, getHeight() - 10);
    }
}
