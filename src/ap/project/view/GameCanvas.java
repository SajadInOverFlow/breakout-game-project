package ap.project.view;

import java.awt.Color;
import acm.graphics.GCanvas;
import acm.graphics.GRect;
import ap.project.model.GameConfig;

public class GameCanvas {
    private static final Color BACKGROUND_COLOR = new Color(18, 24, 38);
    private final GCanvas canvas;

    public GameCanvas(GCanvas canvas) {
        this.canvas = canvas;
        addBackground();
    }
    private void addBackground() {
        GRect background = new GRect(0, 0, GameConfig.CANVAS_WIDTH, GameConfig.CANVAS_HIGHT);
        background.setFilled(true);
        background.setColor(BACKGROUND_COLOR);
        canvas.add(background);
    }

}
