package panels;

import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

public class SuperClassPanel extends BorderPane {
    protected Image background;

    public SuperClassPanel(Image image) {
        this.background = image;
        this.setStyle("-fx-background-image: url('" + background.getUrl() + "'); " +
                "-fx-background-repeat: no-repeat;" +
                "-fx-background-position: center;" +
                "-fx-background-size: cover;");

        this.setOnKeyPressed(event -> Keypressed(event));
        System.out.println(background.toString());
    }

    public void changePanel(BorderPane newPane) {
        this.getChildren().clear();
        this.setCenter(newPane);

    }

    public int Keypressed(KeyEvent event) {
        if (event.getCode() == KeyCode.RIGHT)
            return 1;
        if (event.getCode() == KeyCode.LEFT)
            return -1;
        return 0;

    }
}
