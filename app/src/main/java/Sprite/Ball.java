package Sprite;

import javafx.scene.canvas.GraphicsContext; // Provides a graphics context for drawing shapes, images, and text on a canvas.
import javafx.scene.image.Image; // Represents an image and allows for loading and manipulating images in a JavaFX application.
import javafx.geometry.Rectangle2D; // Represents a two-dimensional rectangle defined by its (x, y) coordinates, width, and height, useful for collision detection.
import javafx.scene.paint.Color; // Defines colors in JavaFX, allowing creation of colors using RGB values, color names, or opacities.



/* Represents the ball that bounces and break the bricks 

 * @author Talbi Anis
 */

 public class Ball extends Sprite {

    private double xVelocity ;
    private double yVelocity ; 
    private double diameter ;
    private Color color ;


/* Constructor of the class Ball using the third constructor of the sup class Sprite.java
     * @param image The image to be used for the ball .
     * @param x The initial x position of the ball.
     * @param y The initial y position of the ball.
     * @param diameter  width  and height of the sprite.
     * @param color the color of the ball 
     * @param xVelocity The initial horizontal velocity of the ball.
     * @param yVelocity The initial vertical velocity of the ball.
     * @param gamepanel The game scene that the ball  is part of.
*/

public Ball ( Image image , double x , double y , double diameter , double xVelocity, double yVelocity, Color color , GamePanel gamepanel){
    super(image , x , y , diameter , diameter , gamepanel ) ;
    this.color = color ;
    this.xVelocity = xVelocity ;
    this.yVelocity = yVelocity ;
}

/* This method updates the ball's position based on velocity */

public void move(){
    x +=xVelocity ;
    y += yVelocity ;
}


/* This method draws the ball on the screen , even if we don't privode an image 
 * @param gc The GraphicsContext used to draw the ball
*/

@Override
public void draw(GraphicsContext gc ){
    if (image != null){
        gc.drawImage(image, x, y, diameter , diameter );
    }
    else{
        gc.setFill(color);
        gc.fillOval(x, y, diameter, diameter);
    }
}


/*
 * Returns the bounds of the ball as a Rectangle2D for collision detection.
 * The bounds are defined by the position (x, y) and the diameter of the ball.
 *
 * @return A Rectangle2D representing the bounds of the ball.
 */

public Rectangle2D getBounds() {
    return new Rectangle2D(x, y, diameter, diameter);
}



/* Setters and getters for accessing and modifying the ball's velocity, diameter and color that can be useful for other methods */

public double getXVelocity(){
    return xVelocity ;
}

public double getYVelocity(){
    return yVelocity ;
}

public void setXVelocity(float xVelocity){
    this.xVelocity = xVelocity ;
}

public void setYVelocity(float yVelocity){
    this.yVelocity = yVelocity ;
}

public double  getDiameter(){
    return diameter ;
}

public void setDiameter(int diameter){
    this.diameter = diameter ; 
}

public void setColor( Color color ){
    this.color = color ;
}

public Color getColor(){
    return color ;
}

@Override
public void destroy() {}//idk if we can destroy the ball

 }