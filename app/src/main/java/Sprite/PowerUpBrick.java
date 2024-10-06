package Sprite;

public class PowerUpBrick extends NormalBrick{

    private final String imagePath = "/Sprite/PowerUpBrick.png";

    public PowerUpBrick(double x, double y, double height, double width) {
        super(x, y, height, width);
        this.setImage(imagePath);
    }
    
    
}
