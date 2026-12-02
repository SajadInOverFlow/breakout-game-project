package ap.project.controller;

import ap.project.model.Ball;
import ap.project.model.Brick;
import ap.project.model.BrickGrid;
import ap.project.model.GameConfig;
import ap.project.model.Paddle;
import java.util.ArrayList;
import java.util.List;

public class CollisionResolver {

    public boolean isBelowFloor(Ball ball) {
        return ball.getY() + 2 * ball.getRadius() > GameConfig.CANVAS_HEIGHT;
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
        if (ball.getVy() <= 0 || !overlaps(ball, paddle)) {
            return;
        }
        if (cameFromAbove(ball, paddle)) {
            bounceOffPaddle(ball, paddle);
        } else {
            pushOffPaddleSide(ball, paddle);
        }
    }

    private boolean cameFromAbove(Ball ball, Paddle paddle) {
        double previousBottom = ball.getY() - ball.getVy() + 2 * ball.getRadius();
        return previousBottom <= paddle.getY();
    }

    private void pushOffPaddleSide(Ball ball, Paddle paddle) {
        double diameter = 2 * ball.getRadius();
        double ballCenter = ball.getX() + ball.getRadius();
        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        if (ballCenter < paddleCenter) {
            ball.setX(Math.max(0, paddle.getX() - diameter));
            ball.setVx(-Math.abs(ball.getVx()));
        } else {
            double maxX = GameConfig.CANVAS_WIDTH - diameter;
            ball.setX(Math.min(maxX, paddle.getX() + paddle.getWidth()));
            ball.setVx(Math.abs(ball.getVx()));
        }
    }

    private boolean overlaps(Ball ball, Paddle paddle) {
        double diameter = 2 * ball.getRadius();
        return ball.getX() < paddle.getX() + paddle.getWidth()
                && ball.getX() + diameter > paddle.getX()
                && ball.getY() < paddle.getY() + paddle.getHeight()
                && ball.getY() + diameter > paddle.getY();
    }

    private void bounceOffPaddle(Ball ball, Paddle paddle) {
        double halfWidth = paddle.getWidth() / 2.0;
        double paddleCenter = paddle.getX() + halfWidth;
        double ballCenter = ball.getX() + ball.getRadius();
        double offset = (ballCenter - paddleCenter) / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset * Math.toRadians(GameConfig.MAX_BOUNCE_ANGLE_DEGREES);
        double speed = Math.hypot(ball.getVx(), ball.getVy());
        ball.setVx(speed * Math.sin(angle));
        ball.setVy(-Math.abs(speed * Math.cos(angle)));
        ball.setY(paddle.getY() - 2 * ball.getRadius());
    }

    public int resolveBricks(Ball ball, BrickGrid grid) {
        List<Brick> touched = findTouched(ball, grid);
        if (touched.isEmpty()) {
            return 0;
        }

        Brick target = touched.get(0);
        for (Brick brick : touched) {
            if (overlapArea(ball, brick) > overlapArea(ball, target)) {
                target = brick;
            }
        }

        boolean sideHit = isSideHit(ball, target, touched);
        int destroyed = 0;
        for (Brick brick : touched) {
            brick.hit();
            if (brick.isDestroyed()) {
                destroyed++;
            }
        }
        bounceOffBrick(ball, target, sideHit);
        return destroyed;
    }

    private List<Brick> findTouched(Ball ball, BrickGrid grid) {
        List<Brick> touched = new ArrayList<>();
        for (Brick brick : grid.getBricks()) {
            if (!brick.isDestroyed() && overlapArea(ball, brick) > 0) {
                touched.add(brick);
            }
        }
        return touched;
    }

    private boolean isSideHit(Ball ball, Brick target, List<Brick> touched) {
        for (Brick other : touched) {
            if (other != target) {
                return other.getX() == target.getX();
            }
        }
        return overlapX(ball, target) < overlapY(ball, target);
    }

    private double overlapArea(Ball ball, Brick brick) {
        return Math.max(0, overlapX(ball, brick)) * Math.max(0, overlapY(ball, brick));
    }

    private double overlapX(Ball ball, Brick brick) {
        return Math.min(ball.getX() + 2 * ball.getRadius(), brick.getX() + brick.getWidth())
                - Math.max(ball.getX(), brick.getX());
    }

    private double overlapY(Ball ball, Brick brick) {
        return Math.min(ball.getY() + 2 * ball.getRadius(), brick.getY() + brick.getHeight())
                - Math.max(ball.getY(), brick.getY());
    }

    private void bounceOffBrick(Ball ball, Brick brick, boolean sideHit) {
        double overlapX = overlapX(ball, brick);
        double overlapY = overlapY(ball, brick);

        if (sideHit) {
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
    }
}
