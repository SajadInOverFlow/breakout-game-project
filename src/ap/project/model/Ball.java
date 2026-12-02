package ap.project.model;

/** The ball. Its position is the top-left corner of its bounding box. */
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

    /** Puts the ball on the middle of the paddle, not moving. */
    public void placeOn(Paddle paddle) {
        x = paddle.getX() + paddle.getWidth() / 2.0 - GameConfig.BALL_RADIUS;
        y = paddle.getY() - 2 * GameConfig.BALL_RADIUS;
        vx = 0;
        vy = 0;
    }

    /** Starts the ball moving upward at the launch angle. */
    public void launch() {
        double angle = Math.toRadians(GameConfig.LAUNCH_ANGLE_DEGREES);
        vx = GameConfig.BALL_SPEED * Math.sin(angle);
        vy = -GameConfig.BALL_SPEED * Math.cos(angle);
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

    public double getVx() {
        return vx;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public double getVy() {
        return vy;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public int getRadius() {
        return GameConfig.BALL_RADIUS;
    }
}
