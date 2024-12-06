package Sprite;

import Sprite.Bonus.TYPE_BONUS;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class StrongBrick extends Brick {

    /*
     * Apparently, strong bricks have more health
     */

    public int health = 2;

    private final String imagePath = "/graphics/OrangeBrique.png";

    public StrongBrick(double x, double y, double width, double height) {
        super(null, x, y, width, height);
        super.setImage(this.imagePath);
        System.out
                .println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }

    public StrongBrick(double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(null, x, y, width, height, typeBonus);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }

    /*
     * contructor primarily used in tests
     */
    public StrongBrick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
    }

    public StrongBrick(Image image, double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(image, x, y, width, height, typeBonus);
    }



    
}
