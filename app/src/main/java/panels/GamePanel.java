package panels;

import java.beans.EventHandler;

import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.Paddle;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/* @author Rayane bettouche */
public class GamePanel extends SuperClassPanel {
  public Brick[][] gridbrick;
  Canvas canvas = new Canvas();
  GraphicsContext gc;
  public Paddle paddle;

  public GamePanel() {
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
    this.canvas.setWidth(1000);
    this.canvas.setHeight(500);
    this.gc = canvas.getGraphicsContext2D();
    this.getChildren().add(canvas);
    gridbrick = fillGridBricks();
    fillBrick(gridbrick);
    paddle = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450, 450, 100,
        20, this);
    drawPaddle(paddle);
    this.setOnKeyPressed(event->{
      movePaddle(paddle);
    });                                                             

  }

  /**
   * @param rows    le nombre de ligne dans le tableau brick
   * @param columns le nombre de colonne dans bricks
   * @return un tableau de briques qu on vas mettre dans la grille de gridpanel
   *
   */
  public Brick[][] fillGridBricks() {
    Brick[][] bricks = new Brick[5][12];
    for (int i = 0; i < bricks.length; i++) {
      for (int j = 0; j < bricks[i].length; j++) {
        NormalBrick normalBrick = new NormalBrick(80 * j, 30 * i, 30, 80);
        bricks[i][j] = normalBrick;
      }
    }
    return bricks;
  }

  public void drawPaddle(Paddle paddle) {
    ImageView imageView = new ImageView(paddle.getImage());
    imageView.setFitHeight(paddle.getHeight());
    imageView.setFitWidth(paddle.getWidth());
    gc.drawImage(imageView.getImage(), paddle.getX(), paddle.getY());

  }

  public void fillBrick(Brick[][] tab) {
    for (int i = 0; i < tab.length; i++) {
      for (int j = 0; j < tab[i].length; j++) {
        ImageView image = new ImageView(tab[i][j].getImage());
        image.setFitWidth(82);
        image.setFitHeight(30);
        gc.drawImage(image.getImage(), image.getFitWidth() * j, image.getFitHeight() * i);
      }

    }
  }

  public void movePaddle(Paddle paddle) {
    this.setOnKeyPressed(event -> {
      paddle.setDirection(Keypressed(event));
      paddle.moveKeyboard();
      drawPaddle(paddle);
    });
  }
}
