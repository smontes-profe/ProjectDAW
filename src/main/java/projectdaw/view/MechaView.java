package projectdaw.view;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import projectdaw.model.Mecha;

/**
 * Renders a framework-independent Mecha model on a JavaFX Canvas.
 */
public class MechaView {

    private static final double TARGET_FRAME_DURATION_NANOSECONDS = 1_000_000_000.0 / 60.0;
    private static final double MECHA_SIZE = 40;

    private final StackPane root;
    private final Canvas canvas;
    private final GraphicsContext graphics;
    private final Mecha mecha;

    private long previousFrameTime;

    public MechaView(Mecha mecha) {
        this.mecha = mecha;
        canvas = new Canvas(800, 600);
        graphics = canvas.getGraphicsContext2D();
        root = new StackPane(canvas);
        startRenderLoop();
    }

    public StackPane getRoot() {
        return root;
    }

    /**
     * Runs the Canvas rendering loop and targets 60 frames per second.
     */
    private void startRenderLoop() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long currentFrameTime) {
                if (previousFrameTime == 0
                        || currentFrameTime - previousFrameTime >= TARGET_FRAME_DURATION_NANOSECONDS) {
                    render();
                    previousFrameTime = currentFrameTime;
                }
            }
        };
        timer.start();
    }

    private void render() {
        graphics.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        graphics.setFill(Color.DODGERBLUE);
        graphics.fillRect(
                mecha.getX() - MECHA_SIZE / 2,
                mecha.getY() - MECHA_SIZE / 2,
                MECHA_SIZE,
                MECHA_SIZE);
    }
}
