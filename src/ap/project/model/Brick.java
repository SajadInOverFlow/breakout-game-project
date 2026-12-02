package ap.project.model;

/** One brick. It never moves, and one hit destroys it. */
public class Brick {

    private final int x;
    private final int y;
    private boolean destroyed;

    public Brick(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void hit() {
        destroyed = true;
    }

    public void restore() {
        destroyed = false;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return GameConfig.BRICK_WIDTH;
    }

    public int getHeight() {
        return GameConfig.BRICK_HEIGHT;
    }
}
