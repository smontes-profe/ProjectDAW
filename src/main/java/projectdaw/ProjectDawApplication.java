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

    private static final double MOVEMENT_STEP = 8;
    private static final double FRAME_DURATION_NANOSECONDS = 1_000_000_000.0 / 60.0;

    private final Set<KeyCode> pressedKeys = new HashSet<>();
    private long previousMovementFrame;

    @Override
    public void start(Stage primaryStage) {
        Mecha mecha = new Mecha(400, 300, 800, 600);
        MechaView mechaView = new MechaView(mecha);
        Scene scene = new Scene(mechaView.getRoot(), 800, 600);
        scene.setOnKeyPressed(event -> pressedKeys.add(event.getCode()));
        scene.setOnKeyReleased(event -> pressedKeys.remove(event.getCode()));
        startMovementLoop(mecha);
        primaryStage.setTitle("ProjectDAW");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Reads all currently pressed movement keys once per target frame.
     */
    private void startMovementLoop(Mecha mecha) {
        AnimationTimer movementTimer = new AnimationTimer() {
            @Override
            public void handle(long currentFrameTime) {
                if (previousMovementFrame == 0
                        || currentFrameTime - previousMovementFrame >= FRAME_DURATION_NANOSECONDS) {
                    moveMecha(mecha);
                    previousMovementFrame = currentFrameTime;
                }
            }
        };
        movementTimer.start();
    }

    private void moveMecha(Mecha mecha) {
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

    private boolean isPressed(KeyCode... keyCodes) {
        for (KeyCode keyCode : keyCodes) {
            if (pressedKeys.contains(keyCode)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
