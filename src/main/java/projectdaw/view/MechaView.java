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

    /** Minimum time between renders at the target frame rate. */
    private static final double TARGET_FRAME_DURATION_NANOSECONDS =
            1_000_000_000.0 / 60.0;
    /** Width and height of the square mecha placeholder. */
    private static final double MECHA_SIZE = 40;
    /** Width of the drawing area. */
    private static final int CANVAS_WIDTH = 800;
    /** Height of the drawing area. */
    private static final int CANVAS_HEIGHT = 600;

    /** Root node supplied to the scene. */
    private final StackPane root;
    /** Drawing surface for the playable area. */
    private final Canvas canvas;
    /** Drawing operations for the canvas. */
    private final GraphicsContext graphics;
    /** Model whose position is rendered. */
    private final Mecha mecha;

    /** Timestamp of the last rendered frame. */
    private long previousFrameTime;

    /**
     * Creates the canvas and starts rendering the supplied model.
     *
     * @param model mecha to render
     */
    public MechaView(final Mecha model) {
        this.mecha = model;
        canvas = new Canvas(CANVAS_WIDTH, CANVAS_HEIGHT);
        graphics = canvas.getGraphicsContext2D();
        root = new StackPane(canvas);
        startRenderLoop();
    }

    /**
     * Returns the root node containing the canvas.
     *
     * @return view root node
     */
    public StackPane getRoot() {
        return root;
    }

    /**
     * Runs the Canvas rendering loop and targets 60 frames per second.
     */
    private void startRenderLoop() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(final long currentFrameTime) {
                if (previousFrameTime == 0
                        || currentFrameTime - previousFrameTime
                        >= TARGET_FRAME_DURATION_NANOSECONDS) {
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
