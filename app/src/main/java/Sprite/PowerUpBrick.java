package Sprite;

public class PowerUpBrick extends Brick{

    private final String imagePath = "/Sprite/PowerUpBrick.png";

    public int health = 2;


    public PowerUpBrick(double x, double y, double height, double width) {
        super(null, x, y, height, width);
        super.setImage(this.imagePath);
        System.out.println("Image dimensions: width = " + this.image.getWidth() + ", height = " + this.image.getHeight());

    }
    
}
