package ap.project.model;

public class Ball {

    private double x;
    private double y;
    private double vx;
    private double vy;

    public void move() {
        x = x + vx;
        y = y + vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public void placeOn(Paddle paddle) {
        x = paddle.getPADDLE_LOC_X() + paddle.getWidth() / 2.0 - GameConfig.BALL_RADIUS;
        y = paddle.getPADDLE_LOC_Y() - 2 * GameConfig.BALL_RADIUS;
        vx = 0;
        vy = 0;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVX() {
        return vx;
    }

    public void setVX(double vx) {
        this.vx = vx;
    }

    public double getVY() {
        return vy;
    }

    public void setVY(double vy) {
        this.vy = vy;
    }

    public int getRadius() {
        return GameConfig.BALL_RADIUS;
    }

        public void launch() {
        double angle = Math.toRadians(GameConfig.LAUNCH_ANGLE_DEGREES);
        vx = GameConfig.BALL_SPEED * Math.sin(angle);
        vy = -GameConfig.BALL_SPEED * Math.cos(angle);
    }
}