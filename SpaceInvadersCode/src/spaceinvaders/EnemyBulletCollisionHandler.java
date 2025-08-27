package spaceinvaders;

public class EnemyBulletCollisionHandler extends CollisionHandler {
    @Override
    public void handleCollision(GameObject obj1, GameObject obj2) {
        if (obj1 instanceof Player && obj2 instanceof EnemyBullet) {
            Player player = (Player) obj1;

            //for collision detection
            System.out.println("Player hit by EnemyBullet");
            //explosion at players location
            Game.getInstance().addExplosion(new Explosion(player.getX(), player.getY()));
            //lower players life
            player.loseLife();
            System.out.println("lives remaining: " + player.getLives());
            //remove the enemy bullet after collision
            Game.getInstance().removeGameObject(obj2);

            if (player.getLives() > 0) {
                //reset aliens
                Game.getInstance().resetAliensOnCollision();
            } else {
                //end the game if lives = 0
                System.out.println("Game Over");
                System.out.println("final Score: " + Game.getInstance().getScoreboard().getScore());

                System.exit(0);
            }
        } else if (nextHandler != null) {
            nextHandler.handleCollision(obj1, obj2);
        }
    }
}
