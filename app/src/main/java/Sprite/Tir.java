package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Tir extends Sprite {

    private double yVelocity = 20;

    private String pathTir = "graphics/TirBeam.png";

    public Tir(Image image, double x, double y, double width, double height){
        super(image, x, y, width, height);
    }

    public Tir(double x, double y, double width, double height){
        this(null, x, y, width, height);
        super.setImage(null);
    }

    public void move(){
        y += yVelocity ;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, x, y, width, height);
    }

    @Override
    public void destroy() {
        this.image = null;
        this.yVelocity = 0;
    }
    
}
