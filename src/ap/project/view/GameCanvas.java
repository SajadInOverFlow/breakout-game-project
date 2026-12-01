package ap.project.view;
import ap.project.model.Paddle;
import acm.graphics.GOval;
import ap.project.model.Ball;

import java.awt.Color;
import acm.graphics.GCanvas;
import acm.graphics.GRect;
import ap.project.model.GameConfig;

public class GameCanvas {
    private static final Color BACKGROUND_COLOR = new Color(18, 24, 38);
    private final GCanvas canvas;
    
    private static final Color PADDLE_COLOR = new Color(240, 180, 60);
    private final Paddle paddle;
    private final GRect paddleShape;

    private static final Color BALL_COLOR = new Color(235, 240, 250);
    private final Ball ball;
    private final GOval ballShape;

    public GameCanvas(GCanvas canvas , Paddle paddle , Ball ball) {
        this.canvas = canvas;
        this.paddle = paddle;
        this.ball = ball;
        this.paddleShape = new GRect(paddle.getWidth() , paddle.getHeight());
        this.ballShape = new GOval(2 * ball.getRadius(), 2 * ball.getRadius());
        addBackground();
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

    public void render() {
        paddleShape.setLocation(paddle.getPADDLE_LOC_X(), paddle.getPADDLE_LOC_Y());
        ballShape.setLocation(ball.getX(), ball.getY());    
    }

}
