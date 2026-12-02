package ap.project.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** All the bricks of the game. */
public class BrickGrid {

    private final List<Brick> bricks = new ArrayList<>();

    public BrickGrid() {
        for (int row = 0; row < GameConfig.BRICK_ROWS; row++) {
            for (int column = 0; column < GameConfig.BRICK_COLUMNS; column++) {
                int x = GameConfig.BRICK_LEFT + column * (GameConfig.BRICK_WIDTH + GameConfig.BRICK_GAP);
                int y = GameConfig.BRICK_TOP + row * (GameConfig.BRICK_HEIGHT + GameConfig.BRICK_GAP);
                bricks.add(new Brick(x, y, strengthFor(row)));
            }
        }
    }

    private int strengthFor(int row) {
        if (row < GameConfig.STRONG_BRICK_ROWS) {
            return GameConfig.STRONG_BRICK_HITS;
        }
        return 1;
    }

    public List<Brick> getBricks() {
        return Collections.unmodifiableList(bricks);
    }

    public boolean isCleared() {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                return false;
            }
        }
        return true;
    }

    public void restoreAll() {
        for (Brick brick : bricks) {
            brick.restore();
        }
    }
}
