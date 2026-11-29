package projectdaw;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import projectdaw.model.Mecha;
import projectdaw.view.MechaView;

public class ProjectDawApplication extends Application {

    @Override
    public void start(Stage primaryStage) {
        Mecha mecha = new Mecha(400, 300, 800, 600);
        MechaView mechaView = new MechaView(mecha);
        Scene scene = new Scene(mechaView.getRoot(), 800, 600);
        primaryStage.setTitle("ProjectDAW");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
