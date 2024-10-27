package panels;

import javafx.scene.control.Button;
import javafx.scene.image.Image;

public class WelcomePanel extends SuperClassPanel {
    public WelcomePanel() {
        super(new Image(WelcomePanel.class.getResourceAsStream("/graphics/WelcomeImage.jpeg")), "Welcome");
        Button btn = new Button("Start the game");
        btn.setId("Start_the_game");
        btn.setLayoutX(300);
        btn.setLayoutY(300);
        this.getChildren().add(btn);

    }

}
