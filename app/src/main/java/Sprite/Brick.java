package Sprite;

import javafx.scene.image.Image;

abstract class Brick extends Sprite{

    private int health;
    private boolean isBroken;

    public Brick(Image image, double x, double y, double height, double width){
        super(image, x, y, height, width);
    }

    public boolean isBroken(){
        return isBroken;
    }
}
