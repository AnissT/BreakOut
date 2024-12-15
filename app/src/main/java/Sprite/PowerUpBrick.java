package Sprite;

import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class PowerUpBrick extends Brick {

    private final String imagePath = "/graphics/RedBriques.png";

    public int health = 1;

    public PowerUpBrick(double x, double y, double width, double height) {
        super(null, x, y, width, height);
        super.setImage(this.imagePath);

    }

    /*
     * contructor primarily used in tests
     */
    public PowerUpBrick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
    }

    @Override
    public void destroy() {
        super.destroy();
        // TODO : drop power ups when destroyed
    }
}
