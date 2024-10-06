package Sprite;

import javafx.scene.image.Image;

/*
 * @author Zhang Wenxiang
 */

abstract class Brick extends Sprite{
    
    //denotes how many times can the Brick still get hit
    protected int health;
    //denotes if the brick is broken(should be painted)
    protected boolean isBroken;

    public Brick(Image image, double x, double y, double height, double width){
        super(image, x, y, height, width);
    }

    /*
     * @return returns if the brick is broken
     */
    public boolean isBroken(){
        return isBroken;
    }
}
