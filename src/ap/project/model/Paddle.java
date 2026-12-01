package ap.project.model;

public class Paddle {

    private double PADDLE_LOC_X;

    public Paddle() {
        reset();
    }

    public void moveLeft() {
        PADDLE_LOC_X = PADDLE_LOC_X - GameConfig.PADDLE_SPEED;
        if (PADDLE_LOC_X < 0) {
            PADDLE_LOC_X = 0;
        }
    }

    public void moveRight() {
        PADDLE_LOC_X = PADDLE_LOC_X + GameConfig.PADDLE_SPEED;
        if (PADDLE_LOC_X > GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH) {
            PADDLE_LOC_X = GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH;
        }
    }

    public double getPADDLE_LOC_X() {

        return PADDLE_LOC_X;
    }

    public int getPADDLE_LOC_Y() {
        return GameConfig.PADDLE_LOC_Y;
    }

    public int getWidth() {
        return GameConfig.PADDLE_WIDTH;
    }

    public int getHeight() {
        return GameConfig.PADDLE_HIGHT;
    }

    public void reset() {
        PADDLE_LOC_X = (GameConfig.CANVAS_WIDTH - GameConfig.PADDLE_WIDTH) / 2;
    }

}