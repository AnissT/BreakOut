package panels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

import CollisionHandler.CollisionHandler;
import CollisionHandler.SoundLauncher;
import Level.LevelData;
import Sprite.Ball;
import Sprite.Bonus;
import Sprite.Tir;
import Sprite.Laser;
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

  // Instance de Random pour générer des éléments aléatoires
  Random random;

  // Dimensions du canvas du jeu
  private int WIDTH = 960;
  private int HEIGHT = 500;

  // Timeline pour gérer l'animation du jeu
  protected Timeline timeline;

  // Liste des bonus actifs dans le jeu
  private List<Bonus> bonus;

  // Liste des Tirs actifs dans le jeu
  private List<Tir> tirs;

  // Liste des Lasers actifs dans le jeu
  private List<Laser> lasers;

  // Méthode pour ajouter un bonus à la liste des bonus actifs
  public void addBonus(Bonus b) {
    bonus.add(b);
  }

  // Méthode pour retirer un bonus de la liste des bonus actifs
  public void removeBonus(Bonus b) {
    bonus.remove(b);
  }

  // Tableau de briques qui représente la grille de briques
  private boolean islocked;

  // Raquette du joueur
  private Paddle paddle;

  private Paddle paddle2;

  public Paddle getPaddle() {
    return paddle;
  }

  public Paddle getPaddle2() {
    return paddle;
  }

  public void setPaddle(Paddle paddle) {
    this.paddle = paddle;
  }

  public void setPaddle2(Paddle paddle2) {
    this.paddle2 = paddle2;
  }

  // Balle du jeu
  private Ball ball;

  public Ball getBall() {
    return ball;
  }

  public void setBall(Ball ball) {
    this.ball = ball;
  }

  // Liste de balles pour le bonus Multi-Ball
  private List<Ball> balls;

  public List<Ball> getBalls() {
    return balls;
  }

  public void setBalls(List<Ball> balls) {
    this.balls = balls;
  }

  // Niveau actuel du jeu
  private int level = 1;

  // Liste des briques dans le jeu
  protected ArrayList<Brick> bricks = new ArrayList<>();

  public void setBricks(ArrayList<Brick> bricks) {
    this.bricks = bricks;
  }

  // Barre d'outils de jeu
  protected GamePanelToolBar toolBar;

  public GamePanelToolBar getToolBar() {
    return toolBar;
  }

  // Variable qui compte le score
  private int score;

  // Méthode pour ajouter des points au score
  public void addScore(int points) {
    score += points;
    updateScoreDisplay(); // Mets à jour l'affichage en temps réel
  }

  // Getter pour le score
  public int getScore() {
    return score;
  }

  private void updateScoreDisplay() {
    if (toolBar != null) { // Vérifie que la barre d'outils est définie
      toolBar.updateScoreDisplay(score); // Mets à jour le score affiché
    }
  }

  // les vies du joueur
  private int lives = 2; // Initialisation à 2 vies

  public int getLives() {
    return lives;
  }

  public void setLives(int lives) {
      this.lives = lives; 
  }

  /**
 * Ajoute une vie au joueur.
 * - Incrémente le nombre de vies.
 * - Met à jour l'affichage des vies dans la barre d'outils.
 */
  public void addLife() {
    lives++;
    toolBar.updateLivesDisplay(lives); // Met à jour l'affichage des vies
  }

  /**
 * Gère la perte d'une vie du joueur.
 * - Décrémente le nombre de vies.
 * - Met à jour l'affichage des vies dans la barre d'outils.
 * - Si le joueur a encore des vies, réinitialise les balles et la raquette après un délai de 2 secondes.
 * - Si le joueur n'a plus de vies, déclenche un "Game Over".
 */
  public void loseLife() {
    lives--;
    toolBar.updateLivesDisplay(lives); // Met à jour l'affichage des vies

    if (lives > 0) {
        // Relancer les balles après un délai
        timeline.stop(); // Arrête l'animation
        new java.util.Timer().schedule(
            new java.util.TimerTask() {
                @Override
                public void run() {
                    resetBallsAndPaddle(); // Réinitialise les balles et la raquette
                    timeline.play(); // Relance l'animation
                }
            },
           2000 // Délai de 2 secondes avant de relancer
        );
    } else {
        // Game Over si plus de vies
        SoundLauncher.play(GamePanel.class.getResource("/audio/bb-gameover.wav").toString());
        getStackPanel().changeGameToLoser();
        timeline.stop();
    }
  }

    /**
   * Réinitialise toutes les balles et la raquette à leur position de départ.
   * - Replace la raquette au centre de l'écran.
   * - Supprime toutes les balles actuelles et en ajoute une nouvelle au-dessus de la raquette.
   */
  private void resetBallsAndPaddle() {
    // Réinitialiser la position de la raquette
    paddle.setX(450); // Centre de l'écran en X
    paddle.setY(450 - toolBar.HEIGHT); // Position en Y (au-dessus du bas de l'écran)

    // Réinitialiser toutes les balles
    balls.clear(); // Supprime toutes les balles actuelles

    // Ajouter une nouvelle balle au centre de la raquette
    Ball newBall = new Ball(
        paddle.getX() + paddle.getWidth() / 2, // Position X : centre de la raquette
        paddle.getY() - 20, // Position Y : légèrement au-dessus de la raquette
        20, // Diamètre de la balle
        3, // Vitesse initiale en X
        -5, // Vitesse initiale en Y
        this, // Référence au GamePanel
        ball.getImage() // Image de la balle
    );
    balls.add(newBall); // Ajoute la nouvelle balle à la liste
  }


    /**
   * Vérifie si toutes les balles sont sorties de l'écran.
   * Si toutes les balles sont sorties, appelle la méthode `loseLife()` pour diminuer la vie du joueur.
   */
  public void checkBallOutOfBounds() {
    boolean allBallsOut = true; // Supposons que toutes les balles sont sorties

    for (Ball ball : balls) {
        if (ball.getY() <= HEIGHT) { // Si une balle est encore dans l'écran
            allBallsOut = false; // Toutes les balles ne sont pas sorties
            break;
        }
    }

    if (allBallsOut) {
        loseLife(); // Diminuer la vie seulement si toutes les balles sont sorties
    }

  private boolean isDuo;

  public boolean isDuo(){
	return isDuo;
  }

  // Constructeur vide de la classe GamePanel, spécialement pour les classes test
  public GamePanel() {
    // Appel au constructeur de la superclasse avec une image vide (ou une image par
    // défaut) et un ID
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");

    // Initialisation des variables
    this.level = 1;
    toolBar = new GamePanelToolBar();
    toolBar.gamePanel = this;
    getChildren().add(toolBar);

    random = new Random();
    bonus = new ArrayList<>();
    tirs = new ArrayList<>();
    lasers = new ArrayList<>();
    this.canvas.setWidth(WIDTH);
    this.canvas.setHeight(HEIGHT);
    canvas.setLayoutX(0);
    canvas.setLayoutY(toolBar.HEIGHT);
  }

  // Constructeur de la classe GamePanel
  public GamePanel(int level) {
    // Appelle le constructeur de la superclasse avec une image de fond
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");

    this.level = level;
    toolBar = new GamePanelToolBar();
    toolBar.gamePanel = this;
    getChildren().add(toolBar);

    random = new Random();

    // Initialisation de la liste contenant les bonus actifs
    bonus = new ArrayList<>();
    tirs = new ArrayList<>();
    lasers = new ArrayList<>();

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
      ball = new Ball(450, 200, 20, 0, 5, this, new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Liste de balles (ajoute la première balle)
    balls = new ArrayList<>();
    balls.add(ball);

    // Remplissage de la grille de briques

    LevelData data = new LevelData(bricks);
    data.loadLevel("levels/Level" + level + ".json");
    for (Brick brick : bricks) {
      System.out.println(brick.getHealth());
    }

    // Mise à jour du panneau et démarrage de l'animation
    updatePane();

  }

  // Constructeur GamePanel pour duo
  public GamePanel(int level, boolean isDuo) {
    // Appelle le constructeur de la superclasse avec une image de fond
    super(new Image(GamePanel.class.getResourceAsStream("/graphics/GameImage.jpeg")), "GamePanel");
	this.isDuo = isDuo;
    this.level = level;
    toolBar = new GamePanelToolBar();
    toolBar.gamePanel = this;
    getChildren().add(toolBar);

    random = new Random();

    // Initialisation de la liste contenant les bonus actifs
    bonus = new ArrayList<>();
    tirs = new ArrayList<>();
    lasers = new ArrayList<>();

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
	  paddle2 = new Paddle(new Image(this.getClass().getResourceAsStream("/graphics/fastgift.png")), 450,
	  400 - toolBar.HEIGHT, 100, 20,
	  this);
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Initialisation de la balle
    try {
      ball = new Ball(paddle.getX() + paddle.getWidth() / 2, paddle.getY() - 20, 20, 3, 5, this,
          new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
      ball = new Ball(450, 200, 20, 0, 5, this, new Image(GamePanel.class.getResourceAsStream("/graphics/Ball.png")));
    } catch (Exception e) {
      e.printStackTrace();
    }

    // Liste de balles (ajoute la première balle)
    balls = new ArrayList<>();
    balls.add(ball);

    // Remplissage de la grille de briques

    LevelData data = new LevelData(bricks);
    data.loadLevel("levels/Level" + level + ".json");
    for (Brick brick : bricks) {
      System.out.println(brick.getHealth());
    }

    // Mise à jour du panneau et démarrage de l'animation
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

  // Déplace les bonus sur le canvas
  void moveBonus() {
    for (Bonus b : bonus) {
      b.move();
    }
  }

  // Dessine les Laser sur le canvas
  void drawLaser() {
    for (Laser l : lasers) {
      l.draw(gc);
    }
  }

  // Dessine les Tir sur le canvas
  void drawTir() {
    for (Tir t : tirs) {
      t.draw(gc);
    }
  }

  // Déplace les Tir sur le canvas
  void moveTir() {
    for (Tir t : tirs) {
      t.move();
      System.out.println(t.getY());
    }
  }

  // Active un bonus en fonction de son type
  public void activateBonus(Paddle paddle, Bonus b) {
	TYPE_BONUS type = b.getType();
    switch (type) {
      case FAST_PADDLE:
        paddle.increaseMaxVelocity();
        addScore(10);
        break;
      case SLOW_PADDLE:
        paddle.decreaseMaxVelocity();
        addScore(5);
        break;
      case INCREASE_WIDTH_PADDLE:
        paddle.increaseWidth();
        addScore(15);
        break;
      case DECREASE_WIDTH_PADDLE:
        paddle.decreaseWidth();
        addScore(-10);
        break;
      case THREE_BALL:
        launchBallsFromPaddle(); // Ajoute deux nouvelles balles à la liste de balles
        addScore(20);

        break;
      case FAST_BALL:
        for (Ball ball : balls) {
          ball.setXVelocity(ball.getXVelocity() * 1.25);
          ball.setYVelocity(ball.getYVelocity() * 1.25);
        }
        paddle.setState(State.FAST);
        addScore(10);
        break;
      case SLOW_BALL:
        for (Ball ball : balls) {
          ball.setXVelocity(ball.getXVelocity() * 0.75);
          ball.setYVelocity(ball.getYVelocity() * 0.75);
        }
        paddle.setState(State.SLOW);
        addScore(-5);
        break;
      case ONE_UP:
      addLife(); // Ajoute une vie
        addScore(30);
        break;

      case TIR:
        paddle.setState(State.FIREBALL);
        Tir t = new Tir(b.getX(), paddle.getY(), 60, 100);
        tirs.add(t);
        break;

      case LASER:
        paddle.setState(State.FIREBALL);
        Laser l = new Laser(b.getX(), paddle.getY(), 60, this);
        lasers.add(l);
        break;
      case FIRE_BALL:
        // Attente de l'implémentation ou à décider
        addScore(25);
        break;
      case POINTS_50:
        addScore(50);
        break;
      case POINTS_100:
        addScore(100);
        break;
      case POINTS_500:
        addScore(500);
        break;
      default:
        break;
    }
  }

  // Dessine toutes les briques dans la grille de briques
  public void fillBrick() {

    for (Brick brick : bricks) {
      brick.draw(gc);
    }
  }

  // Met à jour le panneau et démarre l'animation
  private void updatePane() {
    timeline = new Timeline();
    KeyFrame keyFrame = new KeyFrame(Duration.millis(20), e -> extracted());
    timeline.setCycleCount(Animation.INDEFINITE); // Animation indéfinie
    timeline.getKeyFrames().add(keyFrame);
    timeline.play();

  }

  // Vérifie si la ou les balles sont tombées en dehors de l'écran
  public boolean isLosing() {
    return lives < 0;
  }

  /**
   * @return un boolean qui indique si le joueur a gagné ou non
   */
  private boolean isWinning() {
    for (Brick brick : bricks) {
      if (!brick.isBroken())
        return false; // Si une brique n'est pas brisée, le joueur n'a pas encore gagné
    }
    return true;
  }

  /**
   * Supprime les balles qui sont sorties des limites du jeu.
   * Cette méthode parcourt la liste des balles et supprime celles qui ont dépassé
   * la limite inférieure de l'écran (en dehors de la zone visible du jeu).
   */
  private void removeOffScreenBalls() {
    Iterator<Ball> iterator = balls.iterator();
    while (iterator.hasNext()) {
      Ball ball = iterator.next();
      // Si la balle sort en dessous de la limite inférieure du jeu
      if (ball.getY() > HEIGHT) {
        iterator.remove(); // Supprime la balle de la liste
      }
    }
  }

  // Méthode exécutée à chaque keyFrame du Timeline pour mettre à jour le jeu
  private void extracted() {
    gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); // Efface le canvas
    handlekeyAndMouseINputs();
    paddle.moveKeyboard();
	if (isDuo){
		paddle2.moveKeyboard();
	}
    fillBrick(); // Dessine les briques
    drawSprite(paddle); // Dessine la raquette
	if (isDuo){
		drawSprite(paddle2); // Dessine la raquette
	}
    for (Ball ball : balls) {
      drawSprite(ball); // Dessine chaque balle
      ball.move(); // Déplace chaque balle
      CollisionHandler.HandleBallPaddleCollision(ball, paddle); // Collision balle/raquette
	  if (isDuo){
		CollisionHandler.HandleBallPaddleCollision(ball, paddle2); // Collision balle/raquette
	  }
      CollisionHandler.HandleSpriteGamepanelCollision(ball, this); // Collision avec le panneau
      for (Brick brick : bricks) {
        if (!brick.isBroken()) {
          CollisionHandler.HandleBallBrickCollision(ball, brick, this); // Collision balle/brique
        }
      }
      // Supprimer les balles qui sortent des limites
      removeOffScreenBalls();
    }

    checkBallOutOfBounds();

    if (bonus.size() != 0) {
      moveBonus();
      drawBonus();
    }

    Iterator<Bonus> it = bonus.iterator();
    while (it.hasNext()) {
      Bonus b = it.next();
      boolean rm = CollisionHandler.HandleBonusPaddleCollision(b, paddle, this);
	  if (isDuo){
		rm = rm | CollisionHandler.HandleBonusPaddleCollision(b, paddle2, this);
	  }
      if (rm || b.getY() > this.getHeight()) {
        it.remove();
      }
    }

    Iterator<Tir> it2 = tirs.iterator();
    boolean rm;
    while (it2.hasNext()) {
      rm = false;
      Tir t = it2.next();
      for (Brick brick : bricks) {
        rm = rm || CollisionHandler.HandleTirBrickCollision(t, brick);
      }
      if (rm || t.isDestroy() || t.getY() < 0) {
        it2.remove();
      }
    }

    if (tirs.size() > 0) {
      moveTir();
      drawTir();
    }

    Iterator<Laser> it3 = lasers.iterator();
    while (it3.hasNext()) {
      Laser l = it3.next();
      List<Brick> brickToDestroy = l.getBricksToDestroy();
      for (Brick brick : brickToDestroy) {
        if (!brick.isBroken()) {
          brick.setHealth(brick.getHealth() - 1);
          if (brick.getHealth() == 0) {
            brick.destroy();
          }
        }
      }
      if (l.isDestroy()) {
        it3.remove();
      }
    }

    if (lasers.size() > 0) {
      drawLaser();
    }

    // Vérifie si le joueur a perdu
    if (isLosing()) {
      SoundLauncher.play(GamePanel.class.getResource("/audio/bb-gameover.wav").toString());
      getStackPanel().changeGameToLoser();
      timeline.stop();
    } else if (isWinning()) {
      SoundLauncher.play(GamePanel.class.getResource("/audio/bb-nextlevel.wav").toString());
      getStackPanel().changeGameTowinner();
      timeline.stop();

    }

  }

  // Gère les entrées clavier pour la raquette
  private void handlekeyAndMouseINputs() {

    this.canvas.setFocusTraversable(true);
    canvas.requestFocus();
    setOnKeyPressed(event -> {
      switch (event.getCode()) {
        case SPACE:
          if (islocked) {
            islocked = false;
            timeline.play();
          } else {
            timeline.pause();
            islocked = true;
          }
          break;
        case RIGHT:
          paddle.setRightDir(true); // Mouvement à droite de la raquette
          break;
        case LEFT:
          paddle.setLeftDir(true); // Mouvement à gauche de la raquette
          break;
		case Q:
		  if (isDuo){
			paddle2.setLeftDir(true); // Mouvement à gauche de la raquette
		  }
		  break;
		case D:
		if (isDuo){
			paddle2.setRightDir(true); // Mouvement à gauche de la raquette
		  }
		  break;
        default:
          break;
      }
    });

    setOnKeyReleased(event -> {
      switch (event.getCode()) {
        case RIGHT:
          paddle.setRightDir(false); // Arrêt du mouvement à droite
          break;
        case LEFT:
          paddle.setLeftDir(false); // Arrêt du mouvement à gauche
          break;
		case Q:
		  if (isDuo){
			paddle2.setLeftDir(false); // Mouvement à gauche de la raquette
		  }
		  break;
		case D:
		if (isDuo){
			paddle2.setRightDir(false); // Mouvement à gauche de la raquette
		  }
		  break;
        default:
          break;
      }
    });
  }

  public ArrayList<Brick> getbricks() {
    return bricks;
  }

  // Ajoute deux nouvelles balles au jeu pour le bonus "THREE_BALL"
  public void ThreeB() {
    if (balls.size() > 0) {
      double x = ball.getX();
      double y = ball.getY();
      double diameter = ball.getDiameter();

      // Créer deux nouvelles balles avec des vitesses différentes
      Ball ball1 = new Ball(x, y, diameter, ball.getXVelocity(), ball.getYVelocity(), this, ball.getImage());
      Ball ball2 = new Ball(x, y, diameter, ball.getXVelocity(), ball.getYVelocity(), this, ball.getImage());

      // Ajouter les nouvelles balles à la liste
      balls.add(ball1);
      balls.add(ball2);
    }
  }

  /**
   * Lance deux nouvelles balles depuis la position actuelle du paddle.
   * <p>
   * Cette méthode est appelée lorsqu'un bonus multiball est capturé.
   * Les nouvelles balles sont générées à partir du centre du paddle
   * avec des trajectoires initiales différentes.
   * </p>
   */
  private void launchBallsFromPaddle() {
    double paddleCenterX = paddle.getX() + paddle.getWidth() / 2;
    double paddleY = paddle.getY(); // Position au-dessus du paddle

    // Créer deux nouvelles balles avec des directions différentes
    Ball ball1 = new Ball(paddleCenterX, paddleY, ball.getDiameter(), -2.0, -4.0, this, ball.getImage());
    Ball ball2 = new Ball(paddleCenterX, paddleY, ball.getDiameter(), 2.0, -4.0, this, ball.getImage());

    // Ajouter les nouvelles balles à la liste
    balls.add(ball1);
    balls.add(ball2);
  }

}
