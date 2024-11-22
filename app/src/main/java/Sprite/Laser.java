package Sprite;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.PauseTransition;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.util.Duration;
import panels.GamePanel;

public class Laser extends Sprite {
    // Flag to indicate whether the bonus has been destroyed
    private boolean isDestroy;

    // Static variable representing the laser's lifetime in seconds
    public static double timeLife = 2;

    // Instance variables for the laser's dimensions
    private double width;
    private double height;

    // List to store bricks that the laser intersects in its path
    private List<Brick> bricksInPath;

    // List to store bricks that the laser will destroy
    private List<Brick> bricksToDestroys;

    // Path to the laser image
    private String pathLaser = "graphics/LaserBeam.png";

    // Constructor that initializes the laser object with an image, position, width,
    // and the game panel
    public Laser(Image image, double x, double y, double width, GamePanel gamepanel) {
        super(image, x, y, gamepanel); // Call the superclass constructor (Sprite)
        this.isDestroy = false;
        this.width = width;
        bricksInPath = new ArrayList<Brick>(); // Initialize the list for bricks in the laser's path
        findBricksInPath(); // Find and store bricks that the laser intersects
        bricksToDestroys = new ArrayList<Brick>(); // Initialize the list for bricks to be destroyed
        findBricksToDestroy(); // Find the bricks that should be destroyed
        height = gamepanel.getHeight() - y; // Set the initial height of the laser to extend to the bottom of the game
                                            // panel
        if (bricksToDestroys.size() > 0) {
            height = bricksToDestroys.get(0).getY() - y; // If there are bricks to destroy, adjust the laser height
                                                         // based on the brick positions
        }

        PauseTransition pause = new PauseTransition(Duration.seconds(timeLife)); // Transition to destroy the laser after timeLife seconds
        pause.setOnFinished(event -> {
            this.destroy();
        });
        // Start the pause transition
        pause.play();
    }

    // Constructor with a specified position, width, and game panel, defaults the
    // image path
    public Laser(double x, double y, double width, GamePanel gamepanel) {
        this(null, x, y, width, gamepanel); // Calls the main constructor
        super.setImage(pathLaser); // Set the laser's image
    }

    // Helper method to check if a brick is in the laser's path
    private boolean isBrickInPath(Brick brick) {
        double xBrick = brick.getX();
        double width = brick.getWidth();
        return x > xBrick && x < xBrick + width && !brick.isBroken(); // Returns true if the brick intersects the
                                                                        // laser's path and is not broken
    }

    // Method to find all bricks that the laser intersects with along its path
    private void findBricksInPath() {
        Brick[][] bricks = gamepanel.getGridbrick(); // Get the grid of bricks from the game panel
        for (int i = 0; i < bricks.length; i++) { // Loop through rows of bricks
            for (int j = 0; j < bricks[i].length; j++) { // Loop through columns of bricks
                if (isBrickInPath(bricks[i][j])) { // Check if the current brick intersects with the laser's path
                    bricksInPath.add(bricks[i][j]); // Add the brick to the list of bricks in path
                }
            }
        }
    }

    // Method to find which bricks in the path should be destroyed (based on their
    // vertical position)
    private void findBricksToDestroy() {
        if (bricksInPath.size() == 0) // If no bricks are in path, return early
            return;

        double minY = bricksInPath.get(0).getY(); // Initialize minY with the Y position of the first brick in path
        for (int i = 1; i < bricksInPath.size(); i++) { // Loop through remaining bricks
            if (bricksInPath.get(i).getY() < minY) { // Find the minimum Y position
                minY = bricksInPath.get(i).getY();
            }
        }
        for (int i = 0; i < bricksInPath.size(); i++) { // Loop again to find all bricks at the same minY position
            if (bricksInPath.get(i).getY() == minY) {
                bricksToDestroys.add(bricksInPath.get(i)); // Add bricks at the same minY to the list of bricks to
                                                           // destroy
            }
        }
    }

    // Getter method to retrieve the list of bricks to destroy
    public List<Brick> getBricksToDestroy() {
        return bricksToDestroys;
    }

    public List<Brick> getBricksInPath() {
        return bricksInPath;
    }

    public boolean isDestroy(){
        return isDestroy;
    }

    // Override the draw method to display the laser on the game panel
    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isDestroy) {
            gc.drawImage(image, x, y, width, height); // Draw the laser image at its current position and dimensions
        }
    }

    @Override
    public void destroy() {
        this.isDestroy = true;
    }
}
