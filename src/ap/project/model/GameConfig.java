package ap.project.model;

/** Every fixed number of the game, in pixels unless stated otherwise. */
public final class GameConfig {

    public static final int CANVAS_WIDTH = 800;
    public static final int CANVAS_HEIGHT = 600;
    public static final int STATUS_BAR_HEIGHT = 35;

    /** Ticks per second. */
    public static final int FPS = 60;

    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    /** Pixels per tick. */
    public static final int PADDLE_SPEED = 8;

    public static final int BALL_RADIUS = 8;
    /** Pixels per tick. */
    public static final double BALL_SPEED = 6.0;
    /** Measured from straight up; positive is to the right. */
    public static final double LAUNCH_ANGLE_DEGREES = 30.0;
    public static final double MAX_BOUNCE_ANGLE_DEGREES = 60.0;

    public static final int BRICK_ROWS = 5;
    public static final int BRICK_COLUMNS = 8;
    public static final int BRICK_WIDTH = 85;
    public static final int BRICK_HEIGHT = 25;
    public static final int BRICK_GAP = 6;
    public static final int BRICK_LEFT = 39;
    public static final int BRICK_TOP = 60;

    public static final int INITIAL_LIVES = 3;
    public static final int POINTS_PER_BRICK = 100;

    public static final String HIGH_SCORE_FILE = "highscore.txt";

    public static final int STRONG_BRICK_ROWS = 2;
    public static final int STRONG_BRICK_HITS = 2;

    private GameConfig() {
        // no instances
    }
}
