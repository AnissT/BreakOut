package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

// The Tir class (represents a projectile/beam shot) extends the Sprite class
public class Tir extends Sprite {

    // Flag to indicate whether the bonus has been destroyed
    private boolean isDestroy;

    // Vertical velocity of the projectile (moves upwards)
    private double yVelocity = 6;

    // Path to the default image for the projectile
    private String pathTir = "/graphics/TirBeam.png";

    // Constructor to initialize the projectile with a given image
    public Tir(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height); // Call the parent class constructor
        this.isDestroy = false;
    }

    // Constructor to initialize the projectile without a specific image
    public Tir(double x, double y, double width, double height) {
        this(null, x, y, width, height); // Delegate to the primary constructor
        super.setImage(pathTir);         // Set the default image for the projectile
    }

    // Method to move the projectile upwards
    public void move() {
        y -= yVelocity; // Decrease the y-coordinate by the velocity to simulate upward motion
    }

	public boolean isDestroy() {
        return isDestroy;
    }

    // Override the draw method to render the projectile on the canvas if not destroyed
    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isDestroy){
            gc.drawImage(image, x, y, width, height); // Draw the laser image at its current position and dimensions
        }
    }

    //Destroy the projectile
    @Override
    public void destroy() {
        this.isDestroy = true;
    }

    public double getYVelocity(){
        return yVelocity; 
    }
}
