package panels;

import java.util.ArrayList;

import CollisionHandler.CollisionHandler;
import CollisionHandler.SoundLauncher;
import Level.LevelData;
import Sprite.Ball;
import Sprite.Brick;
import Sprite.Paddle;
import Sprite.Sprite;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.util.Duration;

/* @author Rayane Bettouche */
public class GamePanel extends SuperClassPanel {

  // Timeline pour gérer l'animation du jeu
  private int WIDTH = 960;
  private int HEIGHT = 500;
  private Timeline timeline;
  private SoundLauncher soundLauncher;

  public Timeline getTimeline() {
    return timeline;
  }

  private boolean islocked;

  public void setTimeline(Timeline timeline) {
    this.timeline = timeline;
  }

  // Tableau de briques qui représente la grille de briques

  // Raquette du joueur
  private Paddle paddle;

  public Paddle getPaddle() {
    return paddle;
  }

  // Balle du jeu
  private Ball ball;
  private int level;

  public int getLevel() {
    return level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  GamePanelToolBar toolBar;
  public GamePanelToolBar getToolBar() {
    return toolBar;
  }

  public void setToolBar(GamePanelToolBar toolBar) {
    this.toolBar = toolBar;
  }

  ArrayList<Brick> bricks = new ArrayList<>();

  public ArrayList<Brick> getBricks() {
    return bricks;
  }

  // Constructeur de la classe GamePanel
  public GamePanel(int level) {
    // Appelle le constructeur de la superclasse avec une image de fond
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
    this.level = level;
    toolBar = new GamePanelToolBar();
    getChildren().add(toolBar);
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
      ball = new Ball(paddle.getX() + paddle.getWidth() / 2, paddle.getY() - 20, 20, 3, 5, this,
          new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Remplissage de la grille de briques
    LevelData data = new LevelData(bricks);
    data.loadLevel("levels/Level" + level + ".json");

    // Mise à jour du panneau (démarre l'animation)

    updatePane();
    handlekeyAndMouseINputs();

  }

  // Dessine un sprite donné sur le canvas
  public void drawSprite(Sprite sprite) {
    sprite.draw(gc);
  }

  // Dessine la balle sur le canvas
  void drawBall() {
    ball.draw(gc);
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
    timeline.play();

  }

  // Vérifie si la balle est tombée en dehors de l'écran
  private boolean verifyLosing() {
    return ball.getY() >= getWidth();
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

  // Méthode exécutée à chaque a chaque keyFrame du Timeline pour mettre à jour le
  // jeu
  private void extracted() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); // Efface le canvas
    fillBrick(); // Dessine les briques
    paddle.moveKeyboard(); // Gère les mouvements de la raquette
    drawSprite(paddle); // Dessine la raquette
    drawSprite(ball); // Dessine la balle
    ball.move(); // Déplace la balle
    // Gère les collisions
    CollisionHandler.HandleBallPaddleCollision(ball, paddle);
    CollisionHandler.HandleSpriteGamepanelCollision(ball, this);
    for (Brick brick : bricks) {
      if (!brick.isBroken())
        CollisionHandler.HandleBallBrickCollision(ball, brick);
    }

    // Vérifie si le joueur a perdu
    if (verifyLosing()) {
      getStackPanel().changeGameToLoser();
    } else if (isWinner()) {
      getStackPanel().changeGameTowinner();
      System.out.println(getStackPanel().getChildren());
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
          ;
          System.out.println(paddle.getDirection());
          break;
        case LEFT:
          paddle.setLeftDir(true);
          ;
          System.out.println(paddle.getDirection());
          break;
        default:

          break;
      }
    });
    setOnKeyReleased(event -> {
      switch (event.getCode()) {
        case RIGHT:
          paddle.setRightDir(false);
          ;
          break;
        case LEFT:
          paddle.setLeftDir(false);
          ;
          break;
        default:
          break;
      }

    });

  }

}
