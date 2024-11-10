package panels;

import javafx.animation.RotateTransition;
import javafx.event.Event;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class WinnerPanel extends SuperClassPanel {

    public WinnerPanel() {
        super(null, "WinnerPanel");
        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant
        try {
            Image background = new Image(WelcomePanel.class.getResourceAsStream("/graphics/WinnerImage.jpeg"));
            setBackground(background);

        } catch (Exception e) {
            System.out.println("l'image du nackground ne peut etre charge");

        }
        Text text = new Text("You win");
        Text text1 = new Text("Score:");
        text.setId("YouWin");
        text1.setId("Score");
        RotateTransition rotate = new RotateTransition(Duration.seconds(2), text);// code pour la rotation
        rotate.setByAngle(360);
        rotate.playFrom(Duration.seconds(1));
        Button btn = new Button("Next level");
        btn.setId("NextLevel");
        this.getChildren().addAll(text, text1, btn);
        btn.setOnAction(event -> {
            this.getStackPane().changeWinnerOrLoserToWelcome();
        });
        btn.setLayoutX(350);
        btn.setLayoutY(300);
        text.setLayoutX(270);
        text.setLayoutY(200);
        text1.setLayoutX(300);
        text1.setLayoutY(250);

    }

}
