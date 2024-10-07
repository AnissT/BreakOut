package org;

import javafx.application.Application;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Scene extends Application {
    private int width;
    private int height;

    @Override
    public void start(Stage primaryStage) throws Exception {
        StackPane rootpanel = new StackPane();
        Scene scene = new Scene();
        scene.height = height;
        scene.width = width;
        scene.setUserAgentStylesheet(STYLESHEET_CASPIAN);
        primaryStage.setTitle("Casse-briques");
        primaryStage.centerOnScreen();
        primaryStage.show();

        throw new UnsupportedOperationException("Unimplemented method 'start'");
    }

    public static void main(String[] args) {
        launch(args);
    }
}