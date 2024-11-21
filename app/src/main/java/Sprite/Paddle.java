package Sprite;

import javafx.util.Duration;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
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

    // denotes the multiplier boost for increasing the paddle's max velocity.
    private static double increaseVelocity = 1.5;

    // denotes the multiplier penality for increasing the paddle's max velocity.
    private static double decreaseVelocity = 0.5;

    // denotes the initial maximum velocity for the paddle

    private static double startMaxVelocity = 4;

    // denotes the current maximum velocity of the paddle
    private double maxVelocity;

    // denotes the current velocity of the paddle, positive velocity indicate moving
    // to the right, negative velocity indicate moving to the left, 0 indicate no
    // movement.
    private double velocity;

    // denotes the direction in which the paddle is moving, 1 indicate moving to the
    // right, -1 indicate moving to the left, and 0 mean no movement.
    private int direction;

    // denotes if the paddle’s movement direction has been inverted
    private boolean inverseDirection;

    //
    private double timeTransitionState = 10;

    private PauseTransition transition;

    private String pathImgNormal = "/graphics/emptygift.png";
    private String pathImgFast = "/graphics/fastgift.png";
    private String pathImgSlow = "/graphics/slowgift.png";
    private String pathImgIncreaseWidth = "/graphics/flechesexterieurs.png";
    private String pathImgDecreaseWidth = "/graphics/flechesinterieurs.png";
    private String pathImgThreeBall = "/graphics/threeballs.png";



    private State state;

    enum State{
        NORMAL, FAST, SLOW, INCREASE_WIDTH, DECREASE_WIDTH, THREE_BALL
    }

    
    public Paddle(Image image, double x, double y, double width, double height, GamePanel gamepanel) {
        super(image, x, y, width, height, gamepanel);
        this.state = State.NORMAL;
        this.maxVelocity = startMaxVelocity;
        this.velocity = 0;
        this.direction = 0;
        this.inverseDirection = false;
        this.mouseIsMoving = false;
    }

    public Paddle(double x, double y, double width, double height, GamePanel gamepanel) {
        this(null, x, y, width, height, gamepanel);
        super.setImage(pathImgNormal);
    }

    // TODO add acceleration
    // TODO add deceleration

    public State getState(){
        return this.state;
    }

    public void setState(State state){
        if (transition != null && transition.getStatus() == Animation.Status.RUNNING){
            transition.stop();
            transition = null;
        }
        boolean createTransition = true;
        switch (state) {
            case NORMAL:
                createTransition = false;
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
            default:
                createTransition = false;
                break;
        }
        if (createTransition){
            transition = new PauseTransition(Duration.seconds(timeTransitionState));
            transition.setOnFinished(event -> this.resetState());
            transition.play();
        }
        this.state = state;
    }

    public void resetState(){
        setState(State.NORMAL);
    }

    /*
     * Gets the position of the paddle.
     * Positive values indicate rightward movement,
     * negative values indicate leftward movement.
     * 0 mean no movement.
     */
    public int getDirection() {
        return direction;
    }

    /*
     * Decreases the width of the paddle by a factor defined in decreasePartWidth
     */
    public void decreaseWidth() {
        this.setSize(this.height, this.width * decreasePartWidth);
        this.setState(State.DECREASE_WIDTH);
    }

    /*
     * Increase the width of the paddle by a factor defined in increasePartWidth
     */
    public void increaseWidth() {
        this.setSize(this.height, this.width * increasePartWidth);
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

    /*
     * Sets the direction of the paddle's movement.
     *
     * @param dir The direction in which the paddle should move.
     * Positive values indicate rightward movement,
     * negative values indicate leftward movement.
     * 0 mean no movement
     */
    public void setDirection(int dir) {
        this.direction = dir;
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
    private void deplacement(){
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
