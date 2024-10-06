package Sprite;

import javafx.scene.canvas.GraphicsContext;

public class StrongBrick extends NormalBrick{

    /*
     * Apparently, strong bricks have more health
     */
    public int health = 2;

    private String imagePath = "/Sprite/StrongBrick.png";


    public StrongBrick(double x, double y, double height, double width) {
        super(x, y, height, width);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }
    
    
}
