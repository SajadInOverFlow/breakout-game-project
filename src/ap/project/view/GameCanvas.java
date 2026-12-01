package ap.project.view;
import ap.project.model.Paddle;
import acm.graphics.GOval;
import ap.project.model.Ball;

import java.awt.Color;
import acm.graphics.GCanvas;
import acm.graphics.GRect;
import ap.project.model.GameConfig;

import ap.project.model.Brick;
import ap.project.model.BrickGrid;
import java.util.LinkedHashMap;
import java.util.Map;

public class GameCanvas {
    private static final Color BACKGROUND_COLOR = new Color(18, 24, 38);
    private final GCanvas canvas;
    
    private static final Color PADDLE_COLOR = new Color(240, 180, 60);
    private final Paddle paddle;
    private final GRect paddleShape;

    private static final Color BALL_COLOR = new Color(235, 240, 250);
    private final Ball ball;
    private final GOval ballShape;

    private static final Color[] BRICK_COLORS = {
        new Color(72, 187, 170),
        new Color(94, 129, 244),
        new Color(160, 120, 220),
        new Color(230, 110, 140),
        new Color(120, 190, 90)
    };
    private final BrickGrid grid;
    private final Map<Brick, GRect> brickShapes = new LinkedHashMap<>();

    public GameCanvas(GCanvas canvas , Paddle paddle , Ball ball , BrickGrid grid) {
        this.canvas = canvas;
        this.paddle = paddle;
        this.ball = ball;
        this.paddleShape = new GRect(paddle.getWidth() , paddle.getHeight());
        this.ballShape = new GOval(2 * ball.getRadius(), 2 * ball.getRadius());
        this.grid = grid;
        addBackground();
        addBricks();
        addPaddle();
        addBall();
        render();
    }
    private void addBackground() {
        GRect background = new GRect(0, 0, GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HIGHT);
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

    public void render() {
        paddleShape.setLocation(paddle.getPADDLE_LOC_X(), paddle.getPADDLE_LOC_Y());
        ballShape.setLocation(ball.getX(), ball.getY());    
        for (Brick brick : grid.getBricks()) {
            brickShapes.get(brick).setVisible(!brick.isDestroyed());

        }
    }

}
