package Sprite;

import javafx.scene.canvas.GraphicsContext; // Provides a graphics context for drawing shapes, images, and text on a canvas.
import javafx.scene.image.Image; // Represents an image and allows for loading and manipulating images in a JavaFX application.
import java.awt.geom.Ellipse2D; // // Represents a two-dimensional circle defined by its (x, y) coordinates and diameter.
import panels.GamePanel;

/* Represents the ball that bounces and break the bricks 

 * @author Talbi Anis
 */

public class Ball extends Sprite {

    private double xVelocity;
    private double yVelocity;
    private double diameter;

    /*
     * Constructor of the class Ball using the third constructor of the sup class
     * Sprite.java
     * 
     * @param image The image to be used for the ball .
     * 
     * @param x The initial x position of the ball.
     * 
     * @param y The initial y position of the ball.
     * 
     * @param diameter width and height of the sprite.
     * 
     * @param xVelocity The initial horizontal velocity of the ball.
     * 
     * @param yVelocity The initial vertical velocity of the ball.
     * 
     * @param GamePanel The game scene that the ball is part of.
     */

    public Ball(double x, double y, double diameter, double xVelocity, double yVelocity, GamePanel gamepanel,
            Image image) {
        super(image, x, y, diameter, diameter, gamepanel);
        this.xVelocity = xVelocity;
        this.yVelocity = yVelocity;
        this.diameter = diameter;
    }

    /* This method updates the ball's position based on velocity */

    public void move() {
        x += xVelocity;
        y += yVelocity;
    }

    /*
     * This method draws the ball on the screen
     * 
     * @param gc The GraphicsContext used to draw the ball
     */

    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, x, y, diameter, diameter);
    }

    /**
     * Returns the bounds of the ball as an Ellipse2D for collision detection.
     * The bounds are defined by the ball's position (x, y) and diameter.
     *
     * @return An Ellipse2D representing the circular bounds of the ball.
     */
    public Ellipse2D getBounds() {
        return new Ellipse2D.Double(x, y, diameter, diameter);
    }

    /*
     * Setters and getters for accessing and modifying the ball's velocity, diameter
     * and color that can be useful for other methods
     */

    public double getXVelocity() {
        return xVelocity;
    }

    public double getYVelocity() {
        return yVelocity;
    }

    public void setXVelocity(double xVelocity) {
        this.xVelocity = xVelocity;
    }

    public void setYVelocity(double yVelocity) {
        this.yVelocity = yVelocity;
    }

    public double getDiameter() {
        return diameter;
    }

    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    /**
     * Destroys the ball by releasing its resources and resetting its state.
     *
     * <p>
     * This method sets the image of the ball to <code>null</code> to free up
     * memory,
     * moves the ball's position off-screen by setting its coordinates to
     * <code>-1</code>,
     * and stops its movement by setting the horizontal and vertical velocities to
     * <code>0</code>.
     * </p>
     *
     * <p>
     * After calling this method, the ball is considered inactive and
     * will not be drawn or moved until it is re-initialized.
     * </p>
     */
    public void destroy() {
        this.image = null;
        this.x = -1;
        this.y = -1;
        this.xVelocity = 0;
        this.yVelocity = 0;
    }

}