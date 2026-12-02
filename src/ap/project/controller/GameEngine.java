package ap.project.controller;

import ap.project.model.Ball;
import ap.project.model.BrickGrid;
import ap.project.model.GameConfig;
import ap.project.model.GameState;
import ap.project.model.Paddle;
import ap.project.storage.HighScoreStorage;
import ap.project.view.GameCanvas;

/** Runs the game: reads input, updates the model, then asks the view to draw. */
public class GameEngine {

    private static final long NANOS_PER_SECOND = 1_000_000_000L;
    private static final long NANOS_PER_MILLI = 1_000_000L;
    private static final long NANOS_PER_TICK = NANOS_PER_SECOND / GameConfig.FPS;

    private final Paddle paddle;
    private final Ball ball;
    private final BrickGrid grid;
    private final InputState input;
    private final GameCanvas view;
    private final HighScoreStorage storage;
    private final CollisionResolver collisions = new CollisionResolver();

    private GameState state = GameState.READY;
    private int lives = GameConfig.INITIAL_LIVES;
    private int score;

    public GameEngine(Paddle paddle, Ball ball, BrickGrid grid, InputState input, GameCanvas view,
            HighScoreStorage storage) {
        this.paddle = paddle;
        this.ball = ball;
        this.grid = grid;
        this.input = input;
        this.view = view;
        this.storage = storage;
    }

    public void runLoop() throws InterruptedException {
        long nextTick = System.nanoTime();
        while (true) {
            tick();
            nextTick += NANOS_PER_TICK;
            long remaining = nextTick - System.nanoTime();
            if (remaining > 0) {
                Thread.sleep(remaining / NANOS_PER_MILLI, (int) (remaining % NANOS_PER_MILLI));
            }
        }
    }

    /** One step of the game, 60 times per second. */
    private void tick() {
        if (input.consumeRestartRequest()) {
            restart();
        }

        if (input.consumePauseRequest()) {
            togglePause();
        }
        if (state == GameState.READY || state == GameState.RUNNING) {
            movePaddle();
        }

        boolean launch = input.consumeLaunchRequest();
        if (state == GameState.READY) {
            ball.placeOn(paddle);
            if (launch) {
                ball.launch();
                state = GameState.RUNNING;
            }
        } else if (state == GameState.RUNNING) {
            ball.move();
            collisions.resolveWalls(ball);
            collisions.resolvePaddle(ball, paddle);
            score += collisions.resolveBricks(ball, grid) * GameConfig.POINTS_PER_BRICK;
            if (grid.isCleared()) {
                win();
            } else if (collisions.isBelowFloor(ball)) {
                loseLife();
            }
        }

        view.showStatus(lives, score, storage.loadHighScore(), storage.getName());
        view.showMessage(state, score);
        view.render();
    }

    private void movePaddle() {
        if (input.isLeftHeld() && !input.isRightHeld()) {
            paddle.moveLeft();
        }

        if (input.isRightHeld() && !input.isLeftHeld()) {
            paddle.moveRight();
        }
    }

    private void togglePause() {
        if (state == GameState.RUNNING) {
            state = GameState.PAUSED;
        } else if (state == GameState.PAUSED) {
            state = GameState.RUNNING;
        }
    }

    private void loseLife() {
        lives--;
        if (lives > 0) {
            state = GameState.READY;
            ball.placeOn(paddle);
        } else {
            state = GameState.GAME_OVER;
            saveRecord();
        }
    }

    private void saveRecord() {
        if (score > storage.loadHighScore()) {
            storage.saveHighScore(score);
        }
    }

    private void win() {
        state = GameState.VICTORY;
        saveRecord();
    }

    private void restart() {
        lives = GameConfig.INITIAL_LIVES;
        score = 0;
        grid.restoreAll();
        paddle.reset();
        ball.placeOn(paddle);
        state = GameState.READY;
    }
}
