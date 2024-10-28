package panels;

import javafx.scene.control.Button;
import javafx.scene.image.Image;

public class WelcomePanel extends SuperClassPanel {

    public WelcomePanel() {
        super(new Image(WelcomePanel.class.getResourceAsStream("/graphics/WelcomeImage.jpeg")), "Welcome");
        Button btn = new Button("Start the game");
        btn.setId("Start_the_game");
        btn.setLayoutX(400);
        btn.setLayoutY(250);
        btn.setDefaultButton(true);
        btn.setOnAction(event->{
            this.getStackPane().changeWelcomeTogame();
        });
        this.getChildren().add(btn);

    }

}
