
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import panels.*;

public class GameScene extends Application {
    private int width = 960;
    private int height = 500;

    @Override
    public void start(Stage primaryStage) {
        // StackPane rootpanel = new StackPane();
        GamePanel rootpanel = new GamePanel();
        GameOver gameOver = new GameOver();
        WelcomePanel welcomePanel = new WelcomePanel();
        welcomePanel.setVisible(true);
        // gamePanel.setVisible(false);
        gameOver.setVisible(false);
        // rootpanel.getChildren().addAll(welcomePanel, gamePanel, gameOver);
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