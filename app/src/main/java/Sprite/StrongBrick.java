package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 *@author Zhang Wenxiang
 */

public class StrongBrick extends Brick{

    /*
     * Apparently, strong bricks have more health
     */

    public int health = 2;

    private final String imagePath = "/Sprite/StrongBrick.png";


    public StrongBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }

    /*
     * contructor primarily used in tests
     */
    public StrongBrick(Image image, double x, double y, double height, double width) {
        super(image, x, y, height, width);
    }



    
}
