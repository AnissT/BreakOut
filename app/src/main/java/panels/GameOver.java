package panels;

import javafx.util.*;

import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.text.Text;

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
        label.setLayoutX(200);
        label.setLayoutY(220);
        btn.setLayoutX(320);
        btn.setLayoutY(300);
        this.getChildren().addAll(label, btn);

    }

}
