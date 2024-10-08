package panels;

import javafx.scene.image.Image;

public class GamePanel extends SuperClassPanel {

  public GamePanel() {
    super(new Image(GamePanel.class.getResourceAsStream("/GameImage.png")));
  }
}
