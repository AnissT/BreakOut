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

    public StrongBrick(double x, double y, double width, double height) {
        super(null, x, y, width, height);
        this.health = 2;

    }

    public StrongBrick(double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(null, x, y, width, height, typeBonus);
        this.health = 2;

    }

    /*
     * contructor primarily used in tests
     */
    public StrongBrick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
        this.health = 2;
    }

    public StrongBrick(Image image, double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(image, x, y, width, height, typeBonus);
        this.health = 2;
    }

}
