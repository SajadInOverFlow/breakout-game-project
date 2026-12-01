package ap.project.controller;

import ap.project.model.Ball;
import ap.project.model.GameConfig;

public class CollisionResolver {

    public void resolveWalls(Ball ball) {
        double maxX = GameConfig.CANVAS_WIDTH - 2 * ball.getRadius();
        double minY = 2 * ball.getRadius();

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
}