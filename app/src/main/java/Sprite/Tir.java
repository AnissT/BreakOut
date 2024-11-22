package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

// The Tir class (represents a projectile/beam shot) extends the Sprite class
public class Tir extends Sprite {

    // Vertical velocity of the projectile (moves upwards)
    private double yVelocity = 20;

    // Path to the default image for the projectile
    private String pathTir = "graphics/TirBeam.png";

    // Constructor to initialize the projectile with a given image
    public Tir(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height); // Call the parent class constructor
    }

    // Constructor to initialize the projectile without a specific image
    public Tir(double x, double y, double width, double height) {
        this(null, x, y, width, height); // Delegate to the primary constructor
        super.setImage(pathTir);         // Set the default image for the projectile
    }

    // Method to move the projectile upwards
    public void move() {
        y += yVelocity; // Increase the y-coordinate by the velocity to simulate upward motion
    }

    // Override the draw method to render the projectile on the canvas
    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, x, y, width, height); // Draw the projectile at its current position
    }

    @Override
    public void destroy() {

    }
}
