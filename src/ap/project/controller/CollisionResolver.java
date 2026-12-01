package ap.project.controller;

import ap.project.model.Ball;
import ap.project.model.Brick;
import ap.project.model.BrickGrid;
import ap.project.model.GameConfig;
import ap.project.model.Paddle;


public class CollisionResolver {


    public boolean isBelowFloor(Ball ball) {
        return ball.getY() + 2 * ball.getRadius() > GameConfig.CANVAS_HIGHT;
    }

    public void resolveWalls(Ball ball) {
        double maxX = GameConfig.CANVAS_WIDTH - 2 * ball.getRadius();

        if (ball.getX() < 0) {
            ball.setX(0);
            ball.reverseX();
        }

        if (ball.getX() > maxX) {
            ball.setX(maxX);
            ball.reverseX();
        }
        if (ball.getY() < 0) {
            ball.setY(0);
            ball.reverseY();
        }
    }

    public void resolvePaddle(Ball ball, Paddle paddle) {
        if (ball.getVY() > 0 && overlaps(ball, paddle)) {
            bounceOffPaddle(ball, paddle);
        }
        
    }

    private boolean overlaps(Ball ball, Paddle paddle) {
        double diameter = 2 * ball.getRadius();
        return ball.getX() < paddle.getPADDLE_LOC_X() + paddle.getWidth()
                && ball.getX() + diameter > paddle.getPADDLE_LOC_X() &&
                ball.getY() < paddle.getPADDLE_LOC_Y() + paddle.getHeight()
                && ball.getY() + diameter > paddle.getPADDLE_LOC_Y();
    }

    private void bounceOffPaddle(Ball ball, Paddle paddle) {
        double halfWidth = paddle.getWidth() / 2.0;
        double paddleCenter = paddle.getPADDLE_LOC_X() + halfWidth;
        double ballCenter = ball.getX() + ball.getRadius();
        double offset = (ballCenter - paddleCenter) / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset * Math.toRadians(GameConfig.MAX_BOUNCE_ANGLE_DEGREES);
        double speed = Math.hypot(ball.getVX(), ball.getVY());
        ball.setVX(speed * Math.sin(angle));
        ball.setVY(-Math.abs(speed * Math.cos(angle)));
        ball.setY(paddle.getPADDLE_LOC_Y() - 2 * ball.getRadius());

    }

    public boolean resolveBricks(Ball ball, BrickGrid grid) {
        for (Brick brick : grid.getBricks()) {
            if (!brick.isDestroyed() && resolveBrick(ball, brick)) {
                return true;
            }
        }
        return false;
    }

    private boolean resolveBrick(Ball ball, Brick brick) {
        double diameter = 2 * ball.getRadius();
        double overlapX = Math.min(ball.getX() + diameter, brick.getX() + brick.getWidth())
                - Math.max(ball.getX(), brick.getX());
        double overlapY = Math.min(ball.getY() + diameter, brick.getY() + brick.getHeight())
                - Math.max(ball.getY(), brick.getY());

        if (overlapX <= 0 || overlapY <= 0) {
            return false;
        }

        brick.hit();

        if (overlapX < overlapY) {
            if (ball.getX() < brick.getX()) {
                ball.setX(ball.getX() - overlapX);
            } else {
                ball.setX(ball.getX() + overlapX);
            }
            ball.reverseX();
        } else {
            if (ball.getY() < brick.getY()) {
                ball.setY(ball.getY() - overlapY);
            } else {
                ball.setY(ball.getY() + overlapY);
            }
            ball.reverseY();
        }
        return true;
    }
}