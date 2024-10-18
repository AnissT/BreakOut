package panels;

import java.util.Random;

import Sprite.Brick;
import Sprite.PowerUpBrick;
import javafx.scene.image.Image;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;

/* @author Rayane bettouche */
public class GamePanel extends SuperClassPanel {
  protected Brick[][] bricks;
  protected GridPane brickPane;

  public GamePanel() {
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
    this.brickPane = new GridPane(10, 5);
    ColumnConstraints width = new ColumnConstraints(20);
    RowConstraints height = new RowConstraints(50);
    brickPane.getColumnConstraints().add(width);
    brickPane.getRowConstraints().add(height);
    this.bricks = initiateBricks(brickPane.getRowCount(), brickPane.getColumnCount());
    fillBrick();
    brickPane.setLayoutX(0);
    brickPane.setLayoutY(0);
    this.getChildren().add(brickPane);

  }

  /**
   * @param rows    le nombre de ligne dans le tableau brick
   * @param columns le nombre de colonne dans bricks
   * @return un tableau de briques qu on vas mettre dans la grille de gridpanel
   *
   */
  public Brick[][] initiateBricks(int rows, int columns) {
    Brick[][] res = new Brick[rows][columns];
    for (int i = 0; i < rows; i++) {
      for (int j = 0; j < columns; j++) {
        res[i][j] = new PowerUpBrick(0, 0, 10, 10);
      }
    }
    return res;
  }

  /**
   * cette fonction place les briques dans le grille brickpane
   */
  public void fillBrick() {
    for (int i = 0; i < brickPane.getRowCount(); i++) {
      for (int j = 0; j < brickPane.getColumnCount(); j++) {
        brickPane.add(bricks[i][j], i, j);
      }
    }
  }

}
