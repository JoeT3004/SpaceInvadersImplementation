package spaceinvaders;

public class BulletCollisionHandler extends CollisionHandler {
    @Override
    public void handleCollision(GameObject obj1, GameObject obj2) {
        if (obj1 instanceof Bullet && obj2 instanceof Enemy) {
            Enemy enemy = (Enemy) obj2;
            Game.getInstance().addExplosion(new Explosion(enemy.getX(), enemy.getY()));
            Game.getInstance().removeGameObject(obj1);
            Game.getInstance().removeGameObject(obj2);

            Game.getInstance().getScoreboard().increaseScore(enemy.getPoints());
        } else if (nextHandler != null) {
            nextHandler.handleCollision(obj1, obj2);
        }
    }
}
