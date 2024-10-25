package Sprite;

import org.checkerframework.checker.units.qual.s;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class NormalBrick extends Brick {

    public int health = 1;
    // modification du chemin de l'image
    private final String imagePath = "/graphics/BriquesBlue.png";

    public NormalBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
        System.out
                .println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());
    }

    /*
     * contructor primarily used in tests
     */
    public NormalBrick(Image image, double x, double y, double height, double width) {
        super(image, x, y, height, width);
    }

}
