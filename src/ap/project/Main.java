package ap.project;

import acm.program.GraphicsProgram;
import ap.project.controller.GameEngine;
import ap.project.controller.InputState;
import ap.project.model.Ball;
import ap.project.model.BrickGrid;
import ap.project.model.GameConfig;
import ap.project.model.Paddle;
import ap.project.storage.FileScoreStorage;
import ap.project.storage.InMemoryScoreStorage;
import ap.project.storage.SwitchableScoreStorage;
import ap.project.view.GameCanvas;
import java.awt.event.KeyEvent;

/** Entry point. Opens the window, creates the game objects and forwards keys. */
public class Main extends GraphicsProgram {

    private final InputState input = new InputState();
    private final SwitchableScoreStorage storage = new SwitchableScoreStorage(
            new InMemoryScoreStorage(), new FileScoreStorage(GameConfig.HIGH_SCORE_FILE));

    public static void main(String[] args) {
        new Main().start(args);
    }

    @Override
    public void init() {
        setSize(GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HEIGHT);
        addKeyListeners();
    }

    @Override
    public void run() {
        fixCanvasSize();
        Paddle paddle = new Paddle();
        Ball ball = new Ball();
        ball.placeOn(paddle);
        BrickGrid grid = new BrickGrid();
        GameCanvas view = new GameCanvas(getGCanvas(), paddle, ball, grid);
        GameEngine engine = new GameEngine(paddle, ball, grid, input, view, storage);
        getGCanvas().requestFocus();
        try {
            engine.runLoop();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            input.setLeftHeld(true);
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            input.setRightHeld(true);
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            input.requestLaunch();
        } else if (e.getKeyCode() == KeyEvent.VK_P) {
            input.pressPause();
        } else if (e.getKeyCode() == KeyEvent.VK_S) {
            storage.switchStorage();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            input.setLeftHeld(false);
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            input.setRightHeld(false);
        } else if (e.getKeyCode() == KeyEvent.VK_P) {
            input.releasePause();
        } else if (e.getKeyCode() == KeyEvent.VK_R) {
            input.requestRestart();
        }
    }

    /** Enlarges the window by the space its borders and menu bar take. */
    private void fixCanvasSize() {
        int missingWidth = GameConfig.CANVAS_WIDTH - getGCanvas().getWidth();
        int missingHeight = GameConfig.CANVAS_HEIGHT - getGCanvas().getHeight();
        setSize(GameConfig.CANVAS_WIDTH + missingWidth, GameConfig.CANVAS_HEIGHT + missingHeight);
    }
}
