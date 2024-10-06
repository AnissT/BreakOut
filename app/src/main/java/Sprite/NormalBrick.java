package Sprite;

import org.checkerframework.checker.units.qual.s;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/*
 * @author Zhang Wenxiang
 */

public class NormalBrick extends Brick{

    public int health = 1;

    private final String imagePath = "/Sprite/NormalBrick.png";


    public NormalBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }

    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isBroken()) {
            System.out.println("Drawing");
            gc.drawImage(this.image, x, y, width, height);
        } 
    }

    @Override
    public void destroy() {
        this.isBroken = true;
    }

    
    
}
