package Sprite;

import org.checkerframework.checker.units.qual.s;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/*
 * @author Zhang Wenxiang
 */

public class NormalBrick extends Brick{

    public static int health = 1;

    private boolean isBroken = false;

    public NormalBrick(Image image, double x, double y, double height, double width) {
        super(image, x, y, height, width);
    }

    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isBroken) {
            gc.drawImage(image, x, y, width, height);
        } else {
            return;
        }
    }

    @Override
    public void destroy() {
        this.isBroken = true;
    }

    
    
}
