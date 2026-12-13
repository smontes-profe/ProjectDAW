package projectdaw;

import javafx.application.Application;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import projectdaw.model.Mecha;
import projectdaw.view.MechaView;

import java.util.HashSet;
import java.util.Set;

public class ProjectDawApplication extends Application {

    /** Distance moved for each active direction on a movement frame. */
    private static final double MOVEMENT_STEP = 8;
    /** Minimum time between movement updates at the target frame rate. */
    private static final double FRAME_DURATION_NANOSECONDS =
            1_000_000_000.0 / 60.0;
    /** Width of the playable scene. */
    private static final int SCENE_WIDTH = 800;
    /** Height of the playable scene. */
    private static final int SCENE_HEIGHT = 600;

    /** Keys currently held down, including simultaneous inputs. */
    private final Set<KeyCode> pressedKeys = new HashSet<>();
    /** Timestamp of the last movement update. */
    private long previousMovementFrame;

    /**
     * Creates the playable scene when the JavaFX runtime starts.
     *
     * @param primaryStage stage supplied by the JavaFX runtime
     */
    @Override
    public void start(final Stage primaryStage) {
        Mecha mecha = new Mecha(SCENE_WIDTH / 2, SCENE_HEIGHT / 2,
                SCENE_WIDTH, SCENE_HEIGHT);
        MechaView mechaView = new MechaView(mecha);
        Scene scene = new Scene(mechaView.getRoot(), SCENE_WIDTH, SCENE_HEIGHT);
        scene.setOnKeyPressed(event -> pressedKeys.add(event.getCode()));
        scene.setOnKeyReleased(event -> pressedKeys.remove(event.getCode()));
        startMovementLoop(mecha);
        primaryStage.setTitle("ProjectDAW");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Reads all currently pressed movement keys once per target frame.
     *
     * @param mecha model to move
     */
    private void startMovementLoop(final Mecha mecha) {
        AnimationTimer movementTimer = new AnimationTimer() {
            @Override
            public void handle(final long currentFrameTime) {
                if (previousMovementFrame == 0
                        || currentFrameTime - previousMovementFrame
                        >= FRAME_DURATION_NANOSECONDS) {
                    moveMecha(mecha);
                    previousMovementFrame = currentFrameTime;
                }
            }
        };
        movementTimer.start();
    }

    private void moveMecha(final Mecha mecha) {
        double deltaX = 0;
        double deltaY = 0;

        if (isPressed(KeyCode.LEFT, KeyCode.A)) {
            deltaX -= MOVEMENT_STEP;
        }
        if (isPressed(KeyCode.RIGHT, KeyCode.D)) {
            deltaX += MOVEMENT_STEP;
        }
        if (isPressed(KeyCode.UP, KeyCode.W)) {
            deltaY -= MOVEMENT_STEP;
        }
        if (isPressed(KeyCode.DOWN, KeyCode.S)) {
            deltaY += MOVEMENT_STEP;
        }

        mecha.move(deltaX, deltaY);
    }

    private boolean isPressed(final KeyCode... keyCodes) {
        for (KeyCode keyCode : keyCodes) {
            if (pressedKeys.contains(keyCode)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command-line arguments passed to JavaFX
     */
    public static void main(final String[] args) {
        launch(args);
    }
}
