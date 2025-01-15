package Sprite;

import javafx.util.Duration;
import javafx.animation.Animation;
import javafx.animation.PauseTransition;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import panels.GamePanel;

/*
 *@author Roman Radice
*/

public class Paddle extends Sprite {
    // denotes whether the mouse is currently moving. If true the mouse is in
    // motion, and if false, the mouse has stopped moving.
    private boolean mouseIsMoving;

    // denotes the multiplier boost for increasing the paddle's width.
    private static double increasePartWidth = 1.5;

    // denotes the multiplier penality for increasing the paddle's width.
    private static double decreasePartWidth = 0.5;
    private static final double MAX_SIZE = 250;
    private static final double MIN_SIZE = 50;

    // denotes the multiplier boost for increasing the paddle's max velocity.
    private static double increaseVelocity = 1.5;

    // denotes the multiplier penality for increasing the paddle's max velocity.
    private static double decreaseVelocity = 0.5;

    // denotes the initial maximum velocity for the paddle

    private static double startMaxVelocity = 6;

    // denotes the current maximum velocity of the paddle
    private double maxVelocity = 10;

    // denotes the current velocity of the paddle, positive velocity indicate moving
    // to the right, negative velocity indicate moving to the left, 0 indicate no
    // movement.
    private double velocity;

    private boolean rightDir; // Denotes if the user is pressing the key to move right
    private boolean leftDir; // Denotes if the user is pressing the key to move left

    // denotes if the paddle’s movement direction has been inverted
    private boolean inverseDirection;

    // denotes the duration for state transition in seconds
    private double timeTransitionState = 10;

    // denotes a PauseTransition to handle state change after a delay
    private PauseTransition transition;

    // denotes the paths to the images associated with each state
    private String pathImgNormal = "/graphics/emptygift.png";
    private String pathImgFast = "/graphics/fastgift.png";
    private String pathImgSlow = "/graphics/slowgift.png";
    private String pathImgIncreaseWidth = "/graphics/flechesexterieurs.png";
    private String pathImgDecreaseWidth = "/graphics/flechesinterieurs.png";
    private String pathImgThreeBall = "/graphics/threeballs.png";
    private String pathImFireball = "/graphics/firegift.png";

    // denotes the current state of the object
    private State state;

    // denotes an enumeration of possible states
    public enum State {
        NORMAL, // Default state with no effect
        FAST, // Bonus to speed up
        SLOW, // Bonus to slow down
        INCREASE_WIDTH, // Bonus to increase paddle width
        DECREASE_WIDTH, // Bonus to decrease paddle width
        THREE_BALL, // Bonus to spawn three balls
        FIREBALL
    }

    public Paddle(Image image, double x, double y, double width, double height, GamePanel gamePanel) {
        super(image, x, y, width, height, gamePanel);
        this.state = State.NORMAL;
        this.maxVelocity = startMaxVelocity;
        this.velocity = 0;
        this.rightDir = false;
        this.leftDir = false;
        this.inverseDirection = false;
        this.mouseIsMoving = false;
    }

    public Paddle(double x, double y, double width, double height, GamePanel gamepanel) {
        this(null, x, y, width, height, gamepanel);
        super.setImage(pathImgNormal);
    }

    public State getState() {
        return this.state;
    }

    // Method to change the state and update the associated image
    public void setState(State state) {
        // Update the image based on the current state
        this.state = state;
        switch (state) {
            case NORMAL:
                super.setImage(pathImgNormal);
                break;
            case FAST:
                super.setImage(pathImgFast);
                break;
            case SLOW:
                super.setImage(pathImgSlow);
                break;
            case INCREASE_WIDTH:
                super.setImage(pathImgIncreaseWidth);
                break;
            case DECREASE_WIDTH:
                super.setImage(pathImgDecreaseWidth);
                break;
            case THREE_BALL:
                super.setImage(pathImgThreeBall);
                break;
            case FIREBALL:
                super.setImage(pathImFireball);
                break;
            default:
                break;
        }
        startTransitionToNormal();
    }

    // Method to start a transition back to the NORMAL state
    private void startTransitionToNormal() {
        if (transition != null) {
            transition.stop(); // Stop any ongoing transition
        }

        // Create a new PauseTransition
        if (state != State.NORMAL) {
            transition = new PauseTransition(Duration.seconds(timeTransitionState));
            transition.setOnFinished(event -> setState(State.NORMAL)); // Return to NORMAL state after the duration
            transition.play(); // Start the transition
        }
    }

    /*
     * Gets the position of the paddle.
     * Positive values indicate rightward movement,
     * negative values indicate leftward movement.
     * 0 mean no movement.
     */
    public int getDirection() {
        int direction = 0;
        if (rightDir && !leftDir)
            direction = 1;
        else if (!rightDir && leftDir)
            direction = -1;
        return direction;
    }

    /*
     * Decreases the width of the paddle by a factor defined in decreasePartWidth
     */
    public void decreaseWidth() {
        if (this.getWidth() * decreasePartWidth >= MIN_SIZE)
            this.setSize(this.height, this.width * decreasePartWidth);
        else
            this.setSize(this.height, MAX_SIZE);

        this.setState(State.DECREASE_WIDTH);
    }

    /*
     * Increase the width of the paddle by a factor defined in increasePartWidth
     */
    public void increaseWidth() {

        if (this.getWidth() * increasePartWidth <= MAX_SIZE)
            this.setSize(this.height, this.width * increasePartWidth);
        else
            this.setSize(this.height, MAX_SIZE);

        this.setState(State.INCREASE_WIDTH);
    }

    /*
     * Sets the size of the paddle.
     *
     * @param height The new height of the paddle.
     * 
     * @param width The new width of the paddle.
     */
    private void setSize(double height, double width) {
        this.height = height;
        this.width = width;
    }

    /*
     * get the width of the paddle.
     */
    public double getWidth() {
        return this.width;
    }

    /*
     * Decreases the maximum velocity of the paddle by a factor defined in
     * decreaseVelocity.
     * 
     */
    public void decreaseMaxVelocity() {
        setMaxVelocity(this.maxVelocity * decreaseVelocity);
        this.setState(State.SLOW);
    }

    /*
     * Increases the maximum velocity of the paddle by a factor defined in
     * increaseVelocity.
     */
    public void increaseMaxVelocity() {
        setMaxVelocity(this.maxVelocity * increaseVelocity);
        this.setState(State.FAST);
    }

    /*
     * Sets the maximum velocity for the paddle.
     *
     * @param maxVelocity The new maximum velocity for the paddle.
     */
    public void setMaxVelocity(double maxVelocity) {
        this.maxVelocity = maxVelocity;
    }

    /*
     * get the maximum velocity for the paddle.
     */
    public double getMaxVelocity() {
        return this.maxVelocity;
    }

    public void setRightDir(boolean rightDir) {
        this.rightDir = rightDir;
    }

    public void setLeftDir(boolean leftDir) {
        this.leftDir = leftDir;
    }

    /*
     * Sets the inverse movement direction for the paddle.
     * 
     * @param inverse A boolean value. If true, the paddle's movements are inversed.
     * If false, the paddle behaves normally.
     */
    public void setInverseDirection(boolean inverse) {
        inverseDirection = inverse;
    }

    /*
     * Calculates the velocity of the paddle.
     */
    private void deplacement() {
        int direction = getDirection();

        if (inverseDirection)
            velocity = maxVelocity * -direction;
        else {
            velocity = maxVelocity * direction;
        }
    }

    /*
     * Moves the paddle based on keyboard input, if the mouse is not currently
     * moving.
     */
    public void moveKeyboard() {
        if (mouseIsMoving)
            return;
        deplacement();
        this.setX(x + velocity);
    }

    /**
     * Sets the x position of the paddle.
     * 
     * @param x The new x position of the paddle.
     */
    public void setX(double x) {
        this.x = x;
        if (this.x < 0) {
            this.x = 0;
        } else if (this.x + this.getWidth() >= this.gamepanel.getWidth()) {
            this.x = this.gamepanel.getWidth() - this.getWidth();
        }
    }

    /*
     * Sets the flag indicating that the mouse has stopped moving.
     */
    public void mouseStopMoving() {
        this.mouseIsMoving = false;
    }

    /*
     * Moves the paddle to the specified mouse position.
     *
     * @param mouseX The x-coordinate of the mouse position.
     */
    public void moveMouse(double mouseX) {
        this.mouseIsMoving = true;
        this.x = mouseX;
        this.setX(mouseX);
    }

    /*
     * Draws the paddle on the game panel.
     *
     * @param gc The GraphicsContext used to draw the paddle.
     */
    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(this.image, x, y, width, height);
    }

    /*
     * Destroy the paddle.
     */
    @Override
    public void destroy() {

    }
}
