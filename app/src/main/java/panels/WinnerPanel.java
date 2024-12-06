package panels;

import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class WinnerPanel extends SuperClassPanel {

    public WinnerPanel() {
        super(new Image(WinnerPanel.class.getResourceAsStream("/graphics/WinnerImage.png")), "WinnerPanel");
        Text text = new Text("You win");
        Text text1 = new Text("Score:");
        text.setId("YouWin");
        text1.setId("Score");
        RotateTransition rotate = new RotateTransition(Duration.seconds(2), text);// code pour la rotation
        rotate.setByAngle(360);
        rotate.playFrom(Duration.seconds(1));
        Button btn = new Button("Next level");
        btn.setId("NextLevel");
        Button returnTowelcome = new Button("Retour a l'accueil");
        returnTowelcome.setId("Retour");
        HBox hbox = new HBox(returnTowelcome, btn);
        hbox.setSpacing(100);

        this.getChildren().addAll(text, text1, hbox);
        btn.setOnAction(event -> {
            btn.requestFocus();
            this.getStackPanel().changeWinnerOrLoserToWelcome();
        });
        returnTowelcome.setOnAction(event -> {
            returnTowelcome.requestFocus();
            getStackPanel().changeWinnerOrLoserToWelcome();
        });
        hbox.setLayoutX(200);
        hbox.setLayoutY(300);
        text.setLayoutX(270);
        text.setLayoutY(200);
        text1.setLayoutX(300);
        text1.setLayoutY(250);
    }

}
