package panels;

import javafx.scene.image.Image;

public class WelcomePanel extends SuperClassPanel {
    public WelcomePanel() {
        super(new Image(WelcomePanel.class.getResource("/WelcomeImage.png").toExternalForm()));
    }

}
