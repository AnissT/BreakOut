package panels;

import javafx.util.*;
import javafx.animation.KeyFrame;
import javafx.animation.RotateTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.transform.Translate;

public class GameOver extends SuperClassPanel {

    public GameOver() {
        super(new Image("/graphics/GameOverImage.jpeg"), "GameOver");

        Text label = new Text("Game Over");
        label.setId("GameOver");

        RotateTransition rotate = new RotateTransition(Duration.seconds(1), label);
        rotate.setByAngle(360);
        rotate.play();
        Button btn = new Button("Restart the Game");
        btn.setId("Restart");
        VBox vbox = new VBox(30);
        vbox.getChildren().addAll(label, btn);
        vbox.setPadding(new Insets(100, 100, 100, 200));
        vbox.setMargin(btn, new Insets(0, 0, 0, 150));
        this.setCenter(vbox);

    }

}
