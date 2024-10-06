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

    Paddle(Image sprite, double init_width, double init_height, double init_x, double init_y){
        x = init_x;
        y = init_y;
        width = init_width;
        height = init_height;
    }


}
