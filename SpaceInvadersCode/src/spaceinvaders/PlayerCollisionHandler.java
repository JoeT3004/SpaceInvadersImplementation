package spaceinvaders;

public class PlayerCollisionHandler extends CollisionHandler {
    @Override
    //collision detection specifc to the player
    public void handleCollision(GameObject obj1, GameObject obj2) {
        if (obj1 instanceof Player && obj2 instanceof EnemyBullet) {
            Player player = (Player) obj1;
            Game.getInstance().addExplosion(new Explosion(player.getX(), player.getY())); //explosion on player death
            player.loseLife();
            Game.getInstance().removeGameObject(obj2); 
            if (player.getLives() > 0) {
                Game.getInstance().resetAliensOnCollision();
            } else {
                System.out.println("Game Over!");
                System.out.println("Final Score: " + Game.getInstance().getScoreboard().getScore());

                System.exit(0);
            }
        } else if (nextHandler != null) {
            nextHandler.handleCollision(obj1, obj2);
        }
    }
}