package ap.project.view;
import ap.project.model.Paddle;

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


    public GameCanvas(GCanvas canvas , Paddle paddle) {
        this.canvas = canvas;
        this.paddle = paddle;
        this.paddleShape = new GRect(paddle.getWidth() , paddle.getHeight());
        addBackground();
        addPaddle();
        render();
    }
    private void addBackground() {
        GRect background = new GRect(0, 0, GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HIGHT);
        background.setFilled(true);
        background.setColor(BACKGROUND_COLOR);
        canvas.add(background);
    }

    private void addPaddle() {
        GRect paddle = new GRect(0, 0, GameConfig.PADDLE_WIDTH, GameConfig.PADDLE_HIGHT);
        paddle.setFilled(true);
        paddle.setColor(Color.ORANGE);
        canvas.add(paddle);
    }

    private void render() {
        paddleShape.setLocation(paddleShape.getHeight(), paddleShape.getWidth());
    }

}
