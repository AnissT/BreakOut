package Sprite;

import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

// The Bonus class extends the Sprite class and represents bonuses in the game
public class Bonus extends Sprite {

    // Flag to indicate whether the bonus has been destroyed
    private boolean isDestroy;

    // Vertical velocity for the bonus movement
    private double yVelocity = 5;

    // The type of bonus, defined by the TYPE_BONUS enum
    private TYPE_BONUS type;

    // Paths to the images for each type of bonus
    private String pathFastPaddle = "/graphics/Fast.png";
    private String pathSlowPaddle = "/graphics/Slow.png";
    private String pathIncreaseWidthPaddle = "/graphics/Widthi.png";
    private String pathDecreaseWidthPaddle = "/graphics/WidthD.png";
    private String pathThreeBall = "/graphics/MultiBall.png";
    private String pathFastBall = "/graphics/FastBall.png";
    private String pathSlowBall = "/graphics/SlowBall.png";
    private String pathOneUp = "/graphics/oneUP.png";
    private String pathTir = "/graphics/Tir.png";
    private String pathLaser = "/graphics/Laser.png";
    private String pathFireBall = "/graphics/Laser.png";
    private String pathPoints50 = "/graphics/50.png";
    private String pathPoints100 = "/graphics/100.png";
    private String pathPoints500 = "/graphics/500.png";

    // Enum to define the various types of bonuses
    public enum TYPE_BONUS {
        FAST_PADDLE, // Bonus to increase paddle speed
        SLOW_PADDLE, // Bonus to decrease paddle speed
        INCREASE_WIDTH_PADDLE, // Bonus to increase paddle width
        DECREASE_WIDTH_PADDLE, // Bonus to decrease paddle width
        THREE_BALL, // Bonus to spawn three balls
        FAST_BALL, // Bonus to increase ball speed
        SLOW_BALL, // Bonus to decrease ball speed
        ONE_UP, // Bonus to gain an extra life
        FIRE_BALL, // Bonus to enable fireball mode
        LASER, // Bonus to throw a laser
        TIR, // Bonus to throw a tir
        POINTS_50, // Bonus to add 50 points
        POINTS_100, // Bonus to add 100 points
        POINTS_500 // Bonus to add 500 points
    };

    // Constructor to initialize the Bonus with an image and specific attributes
    public Bonus(Image image, double x, double y, double width, double height, TYPE_BONUS type) {
        super(image, x, y, width, height); // Call the parent constructor
        this.type = type; // Set the bonus type
        isDestroy = false; // Initialize the bonus as not destroyed
    }

    // Constructor to initialize the Bonus without an initial image
    public Bonus(double x, double y, double width, double height, TYPE_BONUS type) {
        this(null, x, y, width, height, type); // Delegate to the main constructor
        this.setImage(); // Set the appropriate image based on the type
    }

    public static TYPE_BONUS typeOfTheBrick(int difficulty) {
        Random random = new Random();
    
        // Calculer un facteur de réduction en fonction de la difficulté (partie * 100)
        int reductionFactor = 1000 - (difficulty * 100);
        // S'assurer que la plage de tirage ne tombe pas en dessous de 100 (minimale)
        reductionFactor = Math.max(reductionFactor, 100);
    
        // Générer un nombre aléatoire entre 0 et la nouvelle limite, ajustée selon la difficulté
        int rand = random.nextInt(reductionFactor); // La plage se réduit à chaque niveau
    
        if (rand >= 0 && rand < 50) // 50 chances sur la plage
            return TYPE_BONUS.FAST_PADDLE;
        else if (rand >= 50 && rand < 150) // 100 chances
            return TYPE_BONUS.SLOW_PADDLE;
        else if (rand >= 150 && rand < 250) // 100 chances
            return TYPE_BONUS.INCREASE_WIDTH_PADDLE;
        else if (rand >= 250 && rand < 350) // 100 chances
            return TYPE_BONUS.DECREASE_WIDTH_PADDLE;
        else if (rand >= 350 && rand < 450) // 100 chances
            return TYPE_BONUS.THREE_BALL;
        else if (rand >= 450 && rand < 550) // 100 chances
            return TYPE_BONUS.FAST_BALL;
        else if (rand >= 550 && rand < 650) // 100 chances
            return TYPE_BONUS.SLOW_BALL;
        else if (rand >= 650 && rand < 750) // 100 chances
            return TYPE_BONUS.ONE_UP;
        else if (rand >= 750 && rand < 850) // 100 chances
            return TYPE_BONUS.FIRE_BALL;
        else if (rand >= 850 && rand < 900) // 50 chances
            return TYPE_BONUS.POINTS_50;
        else if (rand >= 900 && rand < 950) // 50 chances
            return TYPE_BONUS.POINTS_100;
        else if (rand >= 950 && rand < 975) // 25 chances
            return TYPE_BONUS.POINTS_500;
        else if (rand >= 975 && rand < 990) // 15 chances
            return TYPE_BONUS.LASER;
        else if (rand >= 990 && rand < 1000) // 10 chances
            return TYPE_BONUS.TIR;
        else
            return null; // Cas par défaut
    }
    

    public double getVelocity() {
        return yVelocity;
    }

    // Method to set the image of the bonus based on its type
    public void setImage() {
        switch (type) {
            case FAST_PADDLE:
                super.setImage(pathFastPaddle);
                break;

            case SLOW_PADDLE:
                super.setImage(pathSlowPaddle);
                break;

            case INCREASE_WIDTH_PADDLE:
                super.setImage(pathIncreaseWidthPaddle);
                break;

            case DECREASE_WIDTH_PADDLE:
                super.setImage(pathDecreaseWidthPaddle);
                break;

            case THREE_BALL:
                super.setImage(pathThreeBall);
                break;

            case FAST_BALL:
                super.setImage(pathFastBall);
                break;

            case SLOW_BALL:
                super.setImage(pathSlowBall);
                break;

            case ONE_UP:
                super.setImage(pathOneUp);
                break;

            case FIRE_BALL:
                super.setImage(pathFireBall);
                break;

            case POINTS_50:
                super.setImage(pathPoints50);
                break;

            case POINTS_100:
                super.setImage(pathPoints100);
                break;

            case POINTS_500:
                super.setImage(pathPoints500);
                break;

            case LASER:
                super.setImage(pathLaser);
                break;

            case TIR:
                super.setImage(pathTir);
                break;

            default:
                break;
        }
    }

    // Method to move the bonus vertically (falling effect)
    public void move() {
        y += yVelocity; // Decrease the y-coordinate by the velocity
    }

    // Method to check if the bonus has been destroyed
    public boolean isDestroy() {
        return isDestroy;
    }

    // Override the draw method to render the bonus on the canvas
    @Override
    public void draw(GraphicsContext gc) {
        if (!isDestroy) { // Only draw the bonus if it hasn't been destroyed
            gc.drawImage(image, x, y, width, height);
        }
    }

    // Override the destroy method to mark the bonus as destroyed
    @Override
    public void destroy() {
        isDestroy = true; // Set the flag to true, indicating the bonus is destroyed
    }

    public TYPE_BONUS getType() {
        return type;
    }
}
