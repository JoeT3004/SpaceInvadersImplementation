package spaceinvaders;

public abstract class CollisionHandler {
    protected CollisionHandler nextHandler;

    public void setNextHandler(CollisionHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleCollision(GameObject obj1, GameObject obj2);
}