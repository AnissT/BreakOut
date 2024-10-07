package panels;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.image.*;

public class Welcome extends SuperClassPanel {
    protected Image backgroundImage = new Image("../../ressources graphiques/WelcomeImage");

    public Welcome(Image backgroundImage) {
        super(backgroundImage);
        this.backgroundImage = backgroundImage;
    }

}
