package Sprite;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/*
 *@author Roman Radice
*/

public class Paddle extends Sprite{
    private static double startMaxVelocity = 2;
    private double maxVelocity;
    private double velocity;
    private int direction;
    // private double acceleration;
    // private boolean is_accelerated;

    Paddle(Image image, double x, double y, double height, double width){
        super(image, x, y, height, width);
        this.maxVelocity = startMaxVelocity;
        this.velocity = 0;
    }


    // TODO add acceleration
    // TODO add deceleration

    public void setDirection(int dir){
        this.direction = dir;
    }

    public void deplacement(){
        velocity = maxVelocity * direction; 
    }

    public void move(){
        deplacement();
        this.x += velocity;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(this.image, x, y, width, height);
    }

    @Override
    public void destroy() {
        
    }


}
