package Sprite;

import Sprite.Bonus.TYPE_BONUS;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class NormalBrick extends Brick {

    public int health = 1;
    // modification du chemin de l'image
    private final String imagePath = "/graphics/BriquesBlue.png";

    public NormalBrick(double x, double y, double width, double height) {
        super(null, x, y, width, height);
        super.setImage(this.imagePath);

    }

    public NormalBrick(double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(null, x, y, width, height, typeBonus);
        super.setImage(this.imagePath);
    }

    /*
     * contructor primarily used in tests
     */
    public NormalBrick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
    }

     /*
     * contructor primarily used in tests
     */
    public NormalBrick(Image image, double x, double y, double width, double height, TYPE_BONUS typeBonus) {
        super(image, x, y, width, height, typeBonus);
    }


    @Override
    public int getHealth() {
        return this.health;
    }
    
    @Override
    public void setHealth(int health) {
        this.health = health;
    }

}
