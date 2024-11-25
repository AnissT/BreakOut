package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class Brick extends Sprite {

    // denotes how many times can the Brick still get hit
    protected int health;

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

    /**
     * @return returns if the brick is broken
     */
    public boolean isBroken() {
        return isBroken;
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
