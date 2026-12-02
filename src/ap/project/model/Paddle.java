package ap.project.model;

/** The player's paddle. Moves only horizontally and stays inside the canvas. */
public class Paddle {

    private double x;

    public Paddle() {
        reset();
    }

    /** Puts the paddle back in the center. */
    public void reset() {
        x = (GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH) / 2.0;
    }

    public void moveLeft() {
        x = x - GameConfig.PADDLE_SPEED;
        if (x < 0) {
            x = 0;
        }
    }

    public void moveRight() {
        x = x + GameConfig.PADDLE_SPEED;
        if (x > GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH) {
            x = GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH;
        }
    }

    public double getX() {
        return x;
    }

    public int getY() {
        return GameConfig.PADDLE_Y;
    }

    public int getWidth() {
        return GameConfig.PADDLE_WIDTH;
    }

    public int getHeight() {
        return GameConfig.PADDLE_HEIGHT;
    }
}
