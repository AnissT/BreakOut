package Sprite;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/*
 *@author Roman Radice
*/

public class Paddle extends Sprite{
    private static double increasePartWidth = 1.5;
    private static double decreasePartWidth = 0.5;
    private static double increaseVelocity = 1.5;
    private static double decreaseVelocity = 0.5;
    private static double startMaxVelocity = 2;
    private double maxVelocity;
    private double velocity;
    private int direction;
    private boolean inverseDirection;
    // private double acceleration;
    // private boolean is_accelerated;

    Paddle(Image image, double x, double y, double height, double width){
        super(image, x, y, height, width);
        this.maxVelocity = startMaxVelocity;
        this.velocity = 0;
        this.direction = 0;
        this.inverseDirection = false;
    }


    // TODO add acceleration
    // TODO add deceleration

    public void decreaseWidth(){
        this.setSize(this.height, this.width * decreasePartWidth);
    }

    public void increaseWidth(){
        this.setSize(this.height, this.width * increasePartWidth);
    }

    private void setSize(double height, double width){
        this.height = height;
        this.width = width;
    }

    public void decreaseMaxVelocity(){
        setMaxVelocity(this.velocity * decreaseVelocity);
    }

    public void increaseMaxVelocity(){
        setMaxVelocity(this.velocity * increaseVelocity);
    }

    public void setMaxVelocity(double maxVelocity){
        this.maxVelocity = maxVelocity;
    }

    public void setDirection(int dir){
        this.direction = dir;
    }

    public void deplacement(){
        if (inverseDirection)
            velocity =  maxVelocity * -direction;
        else{
            velocity =  maxVelocity * direction;
        }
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
