package ap.project;

import acm.program.GraphicsProgram;
import ap.project.model.GameConfig;
import ap.project.model.Paddle;
import ap.project.view.GameCanvas;

public class Main extends GraphicsProgram {

    public static void main(String[] args) {
        new Main().start(args);
    }

    @Override
    public void init() {
        setSize(GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HIGHT);

    }

    @Override
    public void run() {
        fixCanvasSize();
        Paddle paddle = new Paddle();
        new GameCanvas(getGCanvas() , paddle);
    }

    private void fixCanvasSize() {
        int missingWidth = GameConfig.CANVAS_WIDTH - getGCanvas().getWidth();
        int missingHeight = GameConfig.CANVAS_HIGHT - getGCanvas().getHeight();
        setSize(GameConfig.CANVAS_WIDTH + missingWidth, GameConfig.CANVAS_HIGHT + missingHeight);
    }
}
