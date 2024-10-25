
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;
import panels.*;

public class GameScene extends Application {
    private int width = 1000;
    private int height = 500;

    @Override
    public void start(Stage primaryStage) {
        GamePanel rootpanel = new GamePanel();
        Scene scene = new Scene(rootpanel, width, height);
        rootpanel.requestFocus();
        primaryStage.setScene(scene);
        primaryStage.setTitle("Casse-briques");
        primaryStage.centerOnScreen();
        primaryStage.setResizable(false);

        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);

    }
}