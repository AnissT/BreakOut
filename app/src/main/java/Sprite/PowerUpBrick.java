package Sprite;

import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class PowerUpBrick extends Brick{

    private final String imagePath = "/Sprite/PowerUpBrick.png";

    public int health = 1;


    public PowerUpBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }

    /*
     * contructor primarily used in tests
     */
    public PowerUpBrick(Image image, double x, double y, double height, double width) {
        super(image, x, y, height, width);
    }
    
    @Override
    public void destroy(){
        super.destroy();
        //TODO : drop power ups when destroyed
    }
}
