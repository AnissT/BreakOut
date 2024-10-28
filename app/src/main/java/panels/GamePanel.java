package panels;

import javafx.util.Duration;
import CollisionHandler.CollisionHandler;
import Sprite.Ball;
import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.Paddle;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.util.Duration;
import Sprite.Sprite;

/* @author Rayane bettouche */
public class GamePanel extends SuperClassPanel {
  private Brick[][] gridbrick;
  private Canvas canvas = new Canvas();

  public Canvas getCanvas() {
    return canvas;
  }

  private GraphicsContext gc;
  private Paddle paddle;

  public Paddle getPaddle() {
    return paddle;
  }

  private Ball ball;
  private CollisionHandler collisionHandler;

  int height;
  int width;

  public GamePanel() {
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
    this.canvas.setWidth(960);
    this.canvas.setHeight(500);
    paddle = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450, 450, 100,
        20, this);
    ball = new Ball(450, 200, 20, 1, 1, this, new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
    collisionHandler = new CollisionHandler();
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

  public void drawSprite(Sprite sprite) {
    sprite.draw(gc);
  }

  void drawBall() {
    ball.draw(gc);
  }

  public void fillBrick(Brick[][] tab) {
    for (int i = 0; i < tab.length; i++) {
      for (int j = 0; j < tab[i].length; j++) {
        tab[i][j].draw(gc);
      }
    }
  }

  private void updatePane() {
    Timeline timeline = new Timeline();
    KeyFrame keyFrame = new KeyFrame(Duration.millis(10), e -> extracted());
    timeline.setCycleCount(Animation.INDEFINITE);
    timeline.getKeyFrames().add(keyFrame);
    timeline.play();
  }

  private void extracted() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    fillBrick(gridbrick);
    movePaddle(paddle);
    paddle.moveKeyboard();
    drawSprite(paddle);
    drawSprite(ball);
    ball.move();
    collisionHandler.HandleBallPaddleCollision(ball, paddle);
    for (int i = 0; i < gridbrick.length; i++) {
      for (Brick brick : gridbrick[i]) {
        if (!brick.isBroken())
          collisionHandler.HandleBallBrickCollision(ball, brick);
      }
    }
  }

  /**
   * @param paddle
   */
  private void movePaddle(Paddle paddle) {
    this.setOnKeyPressed(event -> {
      paddle.setDirection(Keypressed(event));
    });
    this.setOnKeyReleased(event -> {
      if (this.Keyrealeased(event)) {
        paddle.setDirection(0);
      } else {
        paddle.setDirection(paddle.getDirection());
      }

    });
  }

}
