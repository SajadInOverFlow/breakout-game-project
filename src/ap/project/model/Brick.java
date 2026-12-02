package ap.project.model;

/** One brick. It never moves, and one hit destroys it. */
public class Brick {

    private final int x;
    private final int y;
    private boolean destroyed;

    private final int strength;
    private int hitsLeft;

    public Brick(int x, int y, int strength) {
        this.x = x;
        this.y = y;
        this.strength = strength;
        this.hitsLeft = strength;
    }

    public void hit() {
        if (hitsLeft == 1) {
            hitsLeft--;
            destroyed = true;
        } else if (hitsLeft > 1) {
            hitsLeft--;
            destroyed = false;
        } else {
            destroyed = true;
        }
    }

    public void restore() {
        hitsLeft = strength;
        destroyed = false;
    }

    public boolean isDestroyed() {
        return destroyed;
    }

    public boolean isDamaged() {
        return hitsLeft > 0 && hitsLeft < strength;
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
