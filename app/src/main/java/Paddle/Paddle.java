package Paddle;


import javafx.scene.image.Image;

/*
 *@author Roman Radice
*/

public class Paddle {
    private double x, y;
    private double width, height;
    private double maxVelocity;
    private double velocity;
    private double acceleration;
    private double deceleration;
    private static double arret;

    Paddle(Image sprite, double init_width, double init_height, double init_x, double init_y){
        x = init_x + 10;
        y = init_y;
        width = init_width;
        height = init_height;
    }

    void deplacement(int direction){

        velocity = direction == 0 ?velocity * deceleration :velocity + acceleration * direction;
        if (velocity > maxVelocity)
            velocity = maxVelocity;
        if (velocity < -maxVelocity)
            velocity = -maxVelocity;
        if (velocity > -arret && velocity < arret)
            velocity = 0;
        move();
    }

    void move(){
        x += velocity;
    }


}
