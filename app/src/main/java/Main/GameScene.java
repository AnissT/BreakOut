package Main;

import Level.LevelEditor;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import panels.*;

public class GameScene extends Application {
    private int width = 960;
    private int height = 500;

    @Override
    public void start(Stage primaryStage) {
        StackPanel rootpanel = new StackPanel();
        Scene scene = new Scene(rootpanel, width, height);
        rootpanel.requestFocus();
        primaryStage.setScene(scene);
        primaryStage.setTitle("Casse-briques");
        primaryStage.centerOnScreen();
        primaryStage.setResizable(false);
        primaryStage.show();

    }

    public static void launchLevelEditor() {
        try {
            LevelEditor levelEditor = new LevelEditor();
            Stage LevelEditorStage = new Stage();
            levelEditor.start(LevelEditorStage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);

    }
}