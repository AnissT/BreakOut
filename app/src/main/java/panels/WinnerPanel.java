package panels;

import javafx.animation.RotateTransition;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class WinnerPanel extends SuperClassPanel {

    public WinnerPanel() {
        super(new Image(WinnerPanel.class.getResourceAsStream("/graphics/WinnerImage.png")), "WinnerPanel");
        Text text = new Text("You win");
        Text text1 = new Text("Score:");
        text.setId("YouWin");
        text1.setId("Score");
        VBox vbox = new VBox();
        RotateTransition rotate = new RotateTransition(Duration.seconds(2), text);
        rotate.setByAngle(360);
        rotate.playFrom(Duration.seconds(1));
        vbox.getChildren().addAll(text, text1);
        Button btn = new Button("Next level");
        vbox.getChildren().add(btn);
        btn.setId("NextLevel");
        btn.setOnAction(e -> super.changePanel(new WelcomePanel()));
        btn.setDefaultButton(true);
        vbox.setPadding(new Insets(100, 100, 100, 200));
        vbox.setMargin(text1, new Insets(0, 0, 0, 150));
        this.setCenter(vbox);
    }

}
