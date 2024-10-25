package panels;

import java.beans.EventHandler;
import javafx.util.Duration;

import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.Paddle;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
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
    paddle = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450, 450, 100,
        20, this);
    this.canvas.setWidth(1000);
    this.canvas.setHeight(500);
    this.gc = canvas.getGraphicsContext2D();
    this.getChildren().add(canvas);
    gridbrick = fillGridBricks();
    updatePane();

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
        System.out.println(getWidth());
        bricks[i][j] = normalBrick;
      }
    }
    return bricks;
  }

  public void drawPaddle(Paddle paddle) {
    paddle.draw(gc);
  }

  public void fillBrick(Brick[][] tab) {
    for (int i = 0; i < tab.length; i++) {
      for (int j = 0; j < tab[i].length; j++) {
        tab[i][j].draw(gc);
      }
    }
  }

  void updatePane() {
    Timeline timeline = new Timeline();
    KeyFrame keyFrame = new KeyFrame(Duration.millis(100), e -> extracted());
    timeline.setCycleCount(Animation.INDEFINITE);
    timeline.getKeyFrames().add(keyFrame);
    timeline.play();
  }

  private void extracted() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    fillBrick(gridbrick);
    movePaddle(paddle);
    drawPaddle(paddle);
  }

  public void movePaddle(Paddle paddle) {
    this.setOnKeyPressed(event -> {
      System.out.println(Keypressed(event));
      System.out.println(paddle.getX());
      System.out.println(paddle.getVelocity());
      paddle.setDirection(Keypressed(event));
    });
  }
}
