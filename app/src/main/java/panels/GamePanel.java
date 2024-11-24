package panels;

import javafx.util.Duration;

import java.nio.file.Paths;
import java.util.ArrayList;

import CollisionHandler.CollisionHandler;
import Sprite.Ball;
import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.Paddle;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import Sprite.Sprite;
import CollisionHandler.SoundLauncher;
import Level.LevelData;

/* @author Rayane Bettouche */
public class Gamepanel extends SuperClassPanel {

  // Timeline pour gérer l'animation du jeu
  private Timeline timeline;

  public Timeline getTimeline() {
    return timeline;
  }

  public void setTimeline(Timeline timeline) {
    this.timeline = timeline;
  }

  // Tableau de briques qui représente la grille de briques
  ArrayList<Brick> bricks = new ArrayList<>();

  public Canvas getCanvas() {
    return canvas;
  }

  public void setCanvas(Canvas canvas) {
    this.canvas = canvas;
  }

  // Contexte graphique du canvas

  // Raquette du joueur
  private Paddle paddle;

  public Paddle getPaddle() {
    return paddle;
  }

  public void setPaddle(Paddle paddle) {
    this.paddle = paddle;
  }

  // Balle du jeu
  private Ball ball;
  private int level = 1;

  public int getLevel() {
    return level;
  }

  public void setLevel(int level) {
    this.level = level;
  }

  private int score;

  public int getScore() {
    return score;
  }

  public void setScore(int score) {
    this.score = score;
  }

  // Constructeur de la classe GamePanel
  public Gamepanel(int level) {
    // Appelle le constructeur de la superclasse avec une image de fond
    super(new Image(Gamepanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");

    // Définition des dimensions du canvas
    this.canvas.setWidth(960);
    this.canvas.setHeight(500);

    // Initialisation de la raquette
    try {
      paddle = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450, 450, 100, 20,
          this);
    } catch (Exception e) {
      System.out.println("l'image du paddle n'a pas ete trouve");
    }

    // Initialisation de la balle
    try {
      ball = new Ball(450, 200, 20, 3, 5, this, new Image(Gamepanel.class.getResourceAsStream("/graphics/Ball.png")));
    } catch (Exception e) {
      System.out.println("l'image de la balle n'a pas ete trouve");
      // TODO: handle exception
    }

    // Obtention du contexte graphique pour le dessin
    this.gc = canvas.getGraphicsContext2D();

    // Ajout du canvas à la vue
    this.getChildren().add(canvas);

    // Remplissage de la grille de briques
this.level=level;
    LevelData data = new LevelData(bricks);
    System.out.println(
        "levels/Level" + level + ".json");
    data.loadLevel("levels/Level" + level + ".json");

    // Mise à jour du panneau (démarre l'animation)
    updatePane();
  }

  /**
   * Remplit la grille de briques avec des briques normales.
   * 
   * @return un tableau de briques à mettre dans la grille
   */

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
    timeline.play(); // Démarre l'animation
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
    movePaddle(paddle); // Déplace la raquette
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
    SoundLauncher soundLauncher = new SoundLauncher();
    // Vérifie si le joueur a perdu
    if (verifyLosing()) {
      getStackPane().changeGameToLoser();// elle change le paneau actuel
      // si le joueur a gagne alors le paneau actuel est redirigé vers le winner
      // paneal
      soundLauncher.play(Gamepanel.class.getResourceAsStream("/audio/bb-gameover.wav").toString());
    }
    if (isWinner()) {
      soundLauncher.play(getClass().getResourceAsStream("/audio/bb-newtlevel.wav").toString());
      getStackPane().changeGameTowinner();
    }
  }

  // Gère le mouvement de la raquette avec les événements clavier
  private void movePaddle(Paddle paddle) {
    this.setOnKeyPressed(event -> {
      paddle.setDirection(Keypressed(event)); // Définit la direction de la raquette
    });
    this.setOnKeyReleased(event -> {
      if (this.Keyrealeased(event)) {
        paddle.setDirection(0); // Arrête la raquette si la touche est relâchée
      } else {
        paddle.setDirection(paddle.getDirection()); // Maintient la direction actuelle
      }
    });
  }
}
