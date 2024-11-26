package Sprite;

import Sprite.Bonus.TYPE_BONUS;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class Brick extends Sprite {

    // denotes how many times can the Brick still get hit
    protected int health;

    protected TYPE_BONUS typeBonus;

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    // denotes if the brick is broken(should be painted)
    protected boolean isBroken;

    public void setBroken(boolean isBroken) {
        this.isBroken = isBroken;
    }

    public Brick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
        this.isBroken = false;
    }

    public Brick(Image image, double x, double y, double height, double width, TYPE_BONUS typeBonus) {
        this(image, x, y, height, width);
        this.typeBonus = typeBonus;
    }

    /**
     * @return returns if the brick is broken
     */
    public boolean isBroken() {
        return isBroken;
    }

    /**
     * @return returns if the brick has a Bonus
     */
    public boolean hasBonus() {
        return typeBonus!=null;
    }

    /**
     * @return returns the Bonus
     */
    public TYPE_BONUS getTypeBonus() {
        return typeBonus;
    }


    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isBroken()) {

            gc.drawImage(this.image, x, y, width, height);
        }
    }

    @Override
    public void destroy() {
        this.isBroken = true;
    }
}
