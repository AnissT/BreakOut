package Sprite;

import org.checkerframework.checker.units.qual.s;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/*
 * @author Zhang Wenxiang
 */

public class NormalBrick extends Brick{

    public int health = 1;

    private String imagePath = "app\\src\\resources\\Sprite\\NormalBrick.png";


    public NormalBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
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
