package ap.project.view;

import acm.graphics.GCanvas;
import acm.graphics.GLabel;
import acm.graphics.GOval;
import acm.graphics.GRect;
import ap.project.model.Ball;
import ap.project.model.Brick;
import ap.project.model.BrickGrid;
import ap.project.model.GameConfig;
import ap.project.model.GameState;
import ap.project.model.Paddle;
import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;

/** Draws the game. Contains no game logic and never changes the model. */
public class GameCanvas {

    private static final Color BACKGROUND_COLOR = new Color(18, 24, 38);
    private static final Color PADDLE_COLOR = new Color(240, 180, 60);
    private static final Color BALL_COLOR = new Color(235, 240, 250);
    private static final Color[] BRICK_COLORS = {
        new Color(72, 187, 170),
        new Color(94, 129, 244),
        new Color(160, 120, 220),
        new Color(230, 110, 140),
        new Color(120, 190, 90)
    };
    private static final Color STATUS_BAR_COLOR = new Color(32, 42, 64);
    private static final Color TEXT_COLOR = Color.WHITE;
    private static final String STATUS_FONT = "SansSerif-bold-16";
    private static final String MESSAGE_FONT = "SansSerif-bold-28";
    private static final int STATUS_TEXT_X = 20;
    private static final int STATUS_TEXT_Y = 23;

    private final GCanvas canvas;
    private final Paddle paddle;
    private final Ball ball;
    private final BrickGrid grid;

    private final GRect paddleShape;
    private final GOval ballShape;
    private final Map<Brick, GRect> brickShapes = new LinkedHashMap<>();
    private final GLabel statusLabel = new GLabel("");
    private final GLabel messageLabel = new GLabel("");

    public GameCanvas(GCanvas canvas, Paddle paddle, Ball ball, BrickGrid grid) {
        this.canvas = canvas;
        this.paddle = paddle;
        this.ball = ball;
        this.grid = grid;
        this.paddleShape = new GRect(paddle.getWidth(), paddle.getHeight());
        this.ballShape = new GOval(2 * ball.getRadius(), 2 * ball.getRadius());
        addBackground();
        addStatusBar();
        addBricks();
        addPaddle();
        addBall();
        addMessage();
        render();
    }

    private void addBackground() {
        GRect background = new GRect(0, 0, GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HEIGHT);
        background.setFilled(true);
        background.setColor(BACKGROUND_COLOR);
        canvas.add(background);
    }

    private void addPaddle() {
        paddleShape.setFilled(true);
        paddleShape.setColor(PADDLE_COLOR);
        canvas.add(paddleShape);
    }

    private void addBall() {
        ballShape.setFilled(true);
        ballShape.setColor(BALL_COLOR);
        canvas.add(ballShape);
    }

    private void addBricks() {
        int index = 0;
        for (Brick brick : grid.getBricks()) {
            int row = index / GameConfig.BRICK_COLUMNS;
            GRect shape = new GRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            shape.setFilled(true);
            shape.setColor(BRICK_COLORS[row % BRICK_COLORS.length]);
            canvas.add(shape);
            brickShapes.put(brick, shape);
            index++;
        }
    }

    private void addStatusBar() {
        GRect bar = new GRect(0, 0, GameConfig.CANVAS_WIDTH, GameConfig.STATUS_BAR_HEIGHT);
        bar.setFilled(true);
        bar.setColor(STATUS_BAR_COLOR);
        canvas.add(bar);

        statusLabel.setFont(STATUS_FONT);
        statusLabel.setColor(TEXT_COLOR);
        canvas.add(statusLabel, STATUS_TEXT_X, STATUS_TEXT_Y);
    }

    private void addMessage() {
        messageLabel.setFont(MESSAGE_FONT);
        messageLabel.setColor(TEXT_COLOR);
        canvas.add(messageLabel);
    }

    public void showMessage(GameState state, int score) {
        messageLabel.setLabel(messageFor(state, score));
        double x = (GameConfig.CANVAS_WIDTH - messageLabel.getWidth()) / 2.0;
        double y = (GameConfig.CANVAS_HEIGHT + messageLabel.getAscent()) / 2.0;
        messageLabel.setLocation(x, y);
    }

    public void showStatus(int lives, int score, int record, String storageName) {
        statusLabel.setLabel("Lives: " + lives + "     Score: " + score + "     Record: " + record
                + "     Storage: " + storageName + " (S)");
    }

    private String messageFor(GameState state, int score) {
        switch (state) {
            case READY:
                return "Press SPACE to start";
            case PAUSED:
                return "Paused - press P to continue";
            case GAME_OVER:
                return "Game Over Your Score : " + score;
            case VICTORY:
                return "Victory Is Yours Your Score : " + score;
            default:
                return "";
        }
    }

    /** Moves the shapes to where the model says they are. */
    public void render() {
        paddleShape.setLocation(paddle.getX(), paddle.getY());
        ballShape.setLocation(ball.getX(), ball.getY());
        for (Brick brick : grid.getBricks()) {
            GRect shape = brickShapes.get(brick);
            shape.setVisible(!brick.isDestroyed());
            shape.setFilled(!brick.isDamaged());
        }
    }
}
