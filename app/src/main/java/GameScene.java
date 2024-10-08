
import javafx.application.Application;
import javafx.stage.Stage;
import panels.WelcomePanel;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class GameScene extends Application {
    private int width = 1000;
    private int height = 500;

    @Override
    public void start(Stage primaryStage) throws Exception {
        WelcomePanel rootpanel = new WelcomePanel();
        Scene scene = new Scene(rootpanel, width, height);
        rootpanel.requestFocus();
        primaryStage.setScene(scene);
        primaryStage.setTitle("Casse-briques");
        primaryStage.centerOnScreen();
        
        primaryStage.show();

        // throw new UnsupportedOperationException("Unimplemented method 'start'");
    }

    public static void main(String[] args) {
        launch(args);
    }
}