package Sprite;

import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import panels.GamePanel;
import javafx.scene.Node;

/**
 * Abstract class representing a sprite with an image and position,
 * intended for use in games or graphical applications. This class provides
 * methods for drawing the sprite, detecting collisions, and destroying it.
 * Subclasses should implement specific behavior for update and interaction.
 * 
 * @author Zhang Wenxiang
 */
public abstract class Sprite {

    protected Image image;
    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected GamePanel gamepanel;

    /**
     * Constructor for the Sprite.
     * 
     * @param image     The image to be used for the sprite.
     * @param x         The initial x position of the sprite.
     * @param y         The initial y position of the sprite.
     * @param gamepanel The game scene that this sprite is part of.
     */
    public Sprite(Image image, double x, double y) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = image.getWidth();
        this.height = image.getHeight();
    }

        /**
     * Constructor for the Sprite.
     * 
     * @param image     The image to be used for the sprite.
     * @param x         The initial x position of the sprite.
     * @param y         The initial y position of the sprite.
     * @param gamepanel The game scene that this sprite is part of.
     */
    public Sprite(Image image, double x, double y, GamePanel gamepanel) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.gamepanel = gamepanel;
    }

    /**
     * Constructor for the Sprite.
     * 
     * @param image     The image to be used for the sprite.
     * @param x         The initial x position of the sprite.
     * @param y         The initial y position of the sprite.
     * @param gamepanel The game scene that this sprite is part of.
     */
    public Sprite(Image image, double x, double y, GamePanel gamepanel) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.gamepanel = gamepanel;
    }

    /**
     * Constructor for the Sprite.
     * 
     * @param image     The image to be used for the sprite.
     * @param x         The initial x position of the sprite.
     * @param y         The initial y position of the sprite.
     * @param gamepanel The game scene that this sprite is part of.
     */
    public Sprite(Image image, double x, double y, double width, double height) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Constructor for the Sprite.
     * 
     * @param image     The image to be used for the sprite.
     * @param x         The initial x position of the sprite.
     * @param y         The initial y position of the sprite.
     * @param width     width of the sprite.
     * @param height    height of the sprite
     * @param gamepanel The game scene that this sprite is part of.
     */
    public Sprite(Image image, double x, double y, double width, double height, GamePanel gamepanel) {
        this.image = image;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.gamepanel = gamepanel;
    }

    /**
     * Abstract method for drawing the sprite. Must be implemented by subclasses.
     * 
     * @param gc The GraphicsContext used to draw the sprite on a canvas.
     */
    public abstract void draw(GraphicsContext gc);

    /**
     * Abstract method for destroying the sprite. Subclasses should implement
     * this method to handle the removal or destruction of the sprite.
     */
    public abstract void destroy();

    /**
     * Detects whether this sprite collides with another sprite.
     * 
     * @param other The other sprite to check for collision.
     * @return true if this sprite collides with the other sprite, false otherwise.
     */
    public boolean collidesWith(Sprite other) {
        Rectangle2D thisBoundary = this.getBoundary();
        Rectangle2D otherBoundary = other.getBoundary();
        return thisBoundary.intersects(otherBoundary);
    }

    /**
     * Returns the boundary of the sprite as a Rectangle2D, used for collision
     * detection.
     * 
     * @return The boundary of the sprite.
     */
    public Rectangle2D getBoundary() {
        return new Rectangle2D(x, y, width, height);
    }

    /**
     * Moves the sprite by the specified amounts in the x and y directions.
     * Also checks if the sprite is out of the bounds of the game scene.
     * 
     * @param dx The amount to move the sprite in the x direction.
     * @param dy The amount to move the sprite in the y direction.
     */
    public void move(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }

    /**
     * Gets the x position of the sprite.
     * 
     * @return The current x position of the sprite.
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the x position of the sprite.
     * 
     * @param x The new x position of the sprite.
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Gets the y position of the sprite.
     * 
     * @return The current y position of the sprite.
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the y position of the sprite.
     * 
     * @param y The new y position of the sprite.
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the width of the sprite.
     * 
     * @return The width of the sprite.
     */
    public double getWidth() {
        return width;
    }

    /**
     * Gets the height of the sprite.
     * 
     * @return The height of the sprite.
     */
    public double getHeight() {
        return height;
    }

    // cette methode elle est rajoute par rayane bettouche

    /**
     * @return returns the image that is in the field image
     */
    public Image getImage() {
        return image;
    }

    /**
     * Sets the image for the NormalBrick from a specified file path.
     *
     * @param imagePath The path of the image to be set.
     */
    public void setImage(String imagePath) {
        try {
            // Load the image from the provided path
            System.out.println("Loading image from: " + getClass().getResource(imagePath));
            this.image = new Image(getClass().getResource(imagePath).toExternalForm());
        } catch (NullPointerException e) {
            System.out.println("Image path not found: " + imagePath);
            e.printStackTrace();
        }
    }
}
