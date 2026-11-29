package projectdaw;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import projectdaw.model.Mecha;
import projectdaw.view.MechaView;

public class ProjectDawApplication extends Application {

    private static final double MOVEMENT_STEP = 8;

    @Override
    public void start(Stage primaryStage) {
        Mecha mecha = new Mecha(400, 300, 800, 600);
        MechaView mechaView = new MechaView(mecha);
        Scene scene = new Scene(mechaView.getRoot(), 800, 600);
        scene.setOnKeyPressed(event -> moveMecha(mecha, event.getCode()));
        primaryStage.setTitle("ProjectDAW");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void moveMecha(Mecha mecha, KeyCode keyCode) {
        switch (keyCode) {
            case LEFT, A -> mecha.move(-MOVEMENT_STEP, 0);
            case RIGHT, D -> mecha.move(MOVEMENT_STEP, 0);
            case UP, W -> mecha.move(0, -MOVEMENT_STEP);
            case DOWN, S -> mecha.move(0, MOVEMENT_STEP);
            default -> {
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
