package panels;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import CollisionHandler.CollisionHandler;
import CollisionHandler.SoundLauncher;
import Level.LevelData;
import Sprite.Ball;
import Sprite.Bonus;
import Sprite.Bonus.TYPE_BONUS;
import Sprite.Brick;
import Sprite.Paddle;
import Sprite.Paddle.State;
import Sprite.Sprite;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;

/* @author Rayane Bettouche */
public class GamePanel extends SuperClassPanel {

  Random random;

  // Timeline pour gérer l'animation du jeu
  private int WIDTH = 960;
  private int HEIGHT = 500;
  private Timeline timeline;
  private SoundLauncher soundLauncher;
  boolean islocked = false;

  public Timeline getTimeline() {
    return timeline;
  }

  public void setTimeline(Timeline timeline) {
    this.timeline = timeline;
  }

  private List<Bonus> bonus;

  public void addBonus(Bonus b) {
    bonus.add(b);
  }

  public void removeBonus(Bonus b) {
    bonus.remove(b);
  }

  private List<TYPE_BONUS> stockageBonus; // A RETIRER

  // Tableau de briques qui représente la grille de briques

  // Raquette du joueur
  private Paddle paddle;

  public Paddle getPaddle() {
    return paddle;
  }

  // Balle du jeu créé pour initialiser la liste de balles pour le bonus
  private Ball ball;

  // Liste de balles pour le Bonus Multi-Ball
  private List<Ball> balls;

  private int level = 1;

  public int getLevel() {
    return level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  private GamePanelToolBar toolBar;

  public GamePanelToolBar getToolBar() {
    return toolBar;
  }

  ArrayList<Brick> bricks = new ArrayList<>();

  // Constructeur de la classe GamePanel
  public GamePanel(int level) {
    // Appelle le constructeur de la superclasse avec une image de fond

    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
    this.level = level;
    toolBar = new GamePanelToolBar();
    getChildren().add(toolBar);

    random = new Random();

    // Initialisation du tableau contenant les bonus actifs
    bonus = new ArrayList<>();

    // Initialisation de la liste contenant les bonus stockés
    stockageBonus = new LinkedList<>();

    // Définition des dimensions du canvas
    this.canvas.setWidth(WIDTH);
    this.canvas.setHeight(HEIGHT);
    canvas.setLayoutX(0);
    canvas.setLayoutY(toolBar.HEIGHT);
    // Initialisation de la raquette
    try {
      paddle = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450,
          450 - toolBar.HEIGHT, 100, 20,
          this);
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Initialisation de la balle
    try {
      ball = new Ball(450, 200, 20, 0, 5, this, new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
    } catch (Exception e) {
      e.printStackTrace();
    }
    balls = new ArrayList<>();
    balls.add(ball);

    // Remplissage de la grille de briques

    LevelData data = new LevelData(bricks);
    data.loadLevel("levels/Level" + level + ".json");

    // Mise à jour du panneau (démarre l'animation)
    updatePane();
  }

  // Dessine un sprite donné sur le canvas
  public void drawSprite(Sprite sprite) {
    sprite.draw(gc);
  }

  // Dessine la balle sur le canvas
  void drawBall() {
    for (Ball ball : balls) {
      ball.draw(gc);
    }
  }

  // Dessine les bonus sur le canvas
  void drawBonus() {
    for (Bonus b : bonus) {
      b.draw(gc);
    }
  }

  void moveBonus() {
    for (Bonus b : bonus) {
      b.move();
    }
  }

  public void activateBonus(TYPE_BONUS type) {
    switch (type) {
      case FAST_PADDLE:
        paddle.increaseMaxVelocity();
        break;
      case SLOW_PADDLE:
        paddle.decreaseMaxVelocity();
        break;
      case INCREASE_WIDTH_PADDLE:
        paddle.increaseWidth();
        break;
      case DECREASE_WIDTH_PADDLE:
        paddle.decreaseWidth();
        break;
      case THREE_BALL:
        ThreeB(); // Ajoute deux nouvelles balles a la liste de balles
        break;
      case FAST_BALL:
        ball.setXVelocity(ball.getXVelocity() * 1.5);
        ball.setYVelocity(ball.getYVelocity() * 1.5);
        paddle.setState(State.FAST);
        break;
      case SLOW_BALL:
        ball.setXVelocity(ball.getXVelocity() * 0.5);
        ball.setYVelocity(ball.getYVelocity() * 0.5);
        paddle.setState(State.SLOW);
        break;
      case ONE_UP:
        // waiting for implementation
        break;
      case FIRE_BALL:
        // waiting for implementation or not
        break;
      case POINTS_50:
        // waiting for implementation or not
        break;
      case POINTS_100:
        // waiting for implementation or not
        break;
      case POINTS_500:
        // waiting for implementation or not
        break;

      default:
        break;
    }
  }

  public void useStockageBonus() {
    if (!stockageBonus.isEmpty()) {
      TYPE_BONUS type = stockageBonus.remove(0);
      activateBonus(type);
    }
  }

  public void use() {
    this.setOnKeyPressed(event -> {
      if (event.getCode() == KeyCode.SPACE) {
        useStockageBonus();
      }
    });
  }

  // Dessine toutes les briques dans le tableau donné
  public void fillBrick() {

    for (Brick brick : bricks) {
      brick.draw(gc);
    }
  }

  // Met à jour le panneau et démarre la timeline pour l'animation
  private void updatePane() {
    timeline = new Timeline();
    KeyFrame keyFrame = new KeyFrame(Duration.millis(20), e -> extracted());
    timeline.setCycleCount(Animation.INDEFINITE); // Animation indéfinie
    timeline.getKeyFrames().add(keyFrame);
    timeline.play(); // Démarre l'animation
  }

  // Vérifie si la ou les balle(s) sont tombée(s) en dehors de l'écran
  private boolean verifyLosing() {
    for (Ball ball : balls) {
      if (ball.getY() < getHeight()) { // Si une balle est encore sur l'écran
        return false; // La partie continue, car il reste des balles
      }
    }
    return true; // Toutes les balles sont sorties, la partie est perdue
  }

  /**
   * @return un boolean qui indiqu si le joueur a gagne ou pas
   */
  private boolean isWinner() {
    for (Brick brick : bricks) {
      if (!brick.isBroken())
        return false;// si il reste une brique dans la grille alors le joueur n'a pas encore gagné
    }
    return true;
  }

  private void movePaddle(Paddle paddle) {
    this.setOnKeyPressed(event -> {
      int direction = Keypressed(event);
      if (direction == 1)
        paddle.setRightDir(true);
      else if (direction == -1)
        paddle.setLeftDir(true);
    });
    this.setOnKeyReleased(event -> {
      int direction = Keypressed(event);
      if (direction == 1)
        paddle.setRightDir(false);
      else if (direction == -1)
        paddle.setLeftDir(false);
    });
  }

  // Méthode exécutée à chaque a chaque keyFrame du Timeline pour mettre à jour le
  // jeu
  private void extracted() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); // Efface le canvas
    fillBrick(); // Dessine les briques
    movePaddle(paddle); // Déplace la raquette
    paddle.moveKeyboard(); // Gère les mouvements de la raquette
    drawSprite(paddle); // Dessine la raquette
    paddle.moveKeyboard(); // Gère les mouvements de la raquette
    for (Ball ball : balls) {
      drawSprite(ball);
    }
    for (Ball ball : balls) {
      ball.move();
    }
    if (bonus.size() != 0) {
      moveBonus();
      drawBonus();
    }
    // use();

    // Gère les collisions
    for (Ball ball : balls) {
      CollisionHandler.HandleBallPaddleCollision(ball, paddle);
      CollisionHandler.HandleSpriteGamepanelCollision(ball, this);
    }
    for (Ball ball : balls) {
      for (Brick brick : bricks) {
        if (!brick.isBroken()) {
          CollisionHandler.HandleBallBrickCollision(ball, brick, this);
        }
      }
    }
    for (Bonus b : bonus) {
      CollisionHandler.HandleBonusPaddleCollision(b, paddle, this);
      for (Brick brick : bricks) {
        if (!brick.isBroken())
          CollisionHandler.HandleBallBrickCollision(ball, brick, this);
      }
      // Vérifie si le joueur a perdu
      System.out.println(verifyLosing());
      if (verifyLosing()) {
        System.out.println("j ai perdu le jeu ");
        getStackPanel().changeGameToLoser();
      } else if (isWinner()) {
        System.out.println("j ai gagne la partie");
        getStackPanel().changeGameTowinner();
      }

    }
  }

  private void handlekeyAndMouseINputs() {
    System.out.println("je suis dans la methode handle");
    this.canvas.setFocusTraversable(true);
    canvas.requestFocus();
    setOnKeyPressed(event -> {

      switch (event.getCode()) {
        case SPACE:
          if (islocked) {
            System.out.println("space clicked");
            islocked = false;
            timeline.play();
          } else {
            timeline.pause();
            islocked = true;

          }
          break;
        case RIGHT:
          paddle.setRightDir(true);
          break;
        case LEFT:
          paddle.setLeftDir(true);
          break;
        default:
          break;
      }
    });
    this.setOnKeyReleased(event -> {
      int direction = Keypressed(event);
      if (direction == 1)
        paddle.setRightDir(false);
      else if (direction == -1)
        paddle.setLeftDir(false);
    });
  }

  public ArrayList<Brick> getbricks() {
    return bricks;
  }

  public void ThreeB() {
    if (balls.size() > 0) {
      double x = ball.getX();
      double y = ball.getY();
      double diameter = ball.getDiameter();

      // Créer deux nouvelles balles avec des vitesses différentes
      Ball ball1 = new Ball(x, y, diameter, ball.getXVelocity() + 2, ball.getYVelocity() - 2, this, ball.getImage());
      Ball ball2 = new Ball(x, y, diameter, ball.getXVelocity() - 2, ball.getYVelocity() + 2, this, ball.getImage());

      // Ajouter les nouvelles balles à la liste
      balls.add(ball1);
      balls.add(ball2);
    }
  }

}
