package CollisionHandler;

import Sprite.*;
import panels.GamePanel;

import javafx.geometry.Rectangle2D;
import java.awt.geom.Ellipse2D;

public class CollisionHandler {


    static boolean intersects(Rectangle2D rectangle1, Rectangle2D rectangle2){return rectangle1.intersects(rectangle2);}

    
    static boolean intersects(Ellipse2D ellipse, Rectangle2D rectangle){
        double radius = ellipse.getHeight()/2;
        double closestX = Math.max(rectangle.getMinX(), Math.min(ellipse.getCenterX(), rectangle.getMinX() + rectangle.getWidth()));
        double closestY = Math.max(rectangle.getMinY(), Math.min(ellipse.getCenterY(), rectangle.getMinY() + rectangle.getHeight()));
        double distanceX = (ellipse.getCenterY() - closestX) / radius;
        double distanceY = (ellipse.getCenterY() - closestY) / radius;
        return (distanceX * distanceX + distanceY * distanceY) <= 1;
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of right or left.
     * @param rectangle1 bounds of sprite.
     * @param rectangle2 bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the right of them or left.
     */
    static boolean areRectanglesAdjacentHorizontal(Rectangle2D rectangle1, Rectangle2D rectangle2) {
        return (rectangle1.getMinY() + rectangle1.getHeight() == rectangle2.getMinY() || rectangle2.getMinY() + rectangle2.getHeight() == rectangle1.getMinY()) &&
               (rectangle1.getMinX() <= rectangle2.getMinX() + rectangle2.getWidth() && rectangle2.getMinX() <= rectangle1.getMinX() + rectangle1.getWidth());

       
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of right or left.
     * @param ellipse bounds of ball.
     * @param rectangle bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the right of them or left.
     */
    static boolean areRectanglesAdjacentHorizontal(Ellipse2D ellipse, Rectangle2D rectangle){
        double closestY = Math.max(rectangle.getMinY(), Math.min(ellipse.getCenterY(), rectangle.getMinY() + rectangle.getWidth()));
        return intersects(ellipse, rectangle) && (closestY == rectangle.getMinY() || closestY == rectangle.getMaxY());
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of them or bottom.
     * @param rectangle1 bounds of sprite.
     * @param rectangle2 bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the top of them or bottom.
     */
    static boolean areRectanglesAdjacentVertical(Rectangle2D rectangle1, Rectangle2D rectangle2) {
        return(rectangle1.getMinX() + rectangle1.getWidth() == rectangle2.getMinX() || rectangle2.getMinX() + rectangle2.getWidth() == rectangle1.getMinX()) &&
              (rectangle1.getMinY() <= rectangle2.getMinY() + rectangle2.getHeight() && rectangle2.getMinY() <= rectangle1.getMinY() + rectangle1.getHeight());
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of them or bottom.
     * @param ellipse bounds of ball.
     * @param rectangle bounds of sprite.
     * 
     * @return true if there bounds are adjacent/intersect in the top of them or bottom.
     */
    static boolean areRectanglesAdjacentVertical(Ellipse2D ellipse, Rectangle2D rectangle){
        double closestX = Math.max(rectangle.getMinX(), Math.min(ellipse.getCenterX(), rectangle.getMinX() + rectangle.getWidth()));
        return intersects(ellipse, rectangle) && (closestX == rectangle.getMinX() || closestX == rectangle.getMaxX());
    }


    /**
     * 
     * check if there is a collision between two sprites
     * @param sprite1 any sprite that you want.
     * @param sprite2 any sprite that you want.
     * 
     * @return true if there is collision else false.
     */
    static boolean checkCollision(Sprite sprite1, Sprite sprite2){
        return intersects(sprite1.getBoundary(), sprite2.getBoundary()) || areRectanglesAdjacentHorizontal(sprite1.getBoundary(), sprite2.getBoundary()) || areRectanglesAdjacentVertical(sprite1.getBoundary(), sprite2.getBoundary());
    }
      

    /**
     * 
     * check if there is a collision between two sprites
     * changes the direction of the ball in relation to the side touched
     * @param ball any ball that you want.
     * @param brick any brick  that you want.
     */
    void HandleBallBrickCollision(Ball ball, Brick brick){
        if(checkCollision(ball, brick)){
            if(areRectanglesAdjacentVertical(ball.getBoundary(), brick.getBoundary())){
                ball.setXVelocity(-ball.getXVelocity());

            }else{
                ball.setYVelocity(-ball.getYVelocity());
            }
        }
    }


    /**
     * 
     * Handles the collision between the ball and the paddle.
     *  This method try to adjusts the ball's  horizontal velocity to create a dynamic bouncing like in original breakout game
     * @param ball The ball object involved in the collision.
     * @param paddle The paddle object involved in the collision.
     */
    void HandleBallPaddleCollision(Ball ball, Paddle paddle){
        if(checkCollision(ball, paddle )){
            double relativeIntersectX = (ball.getX() + ball.getDiameter() / 2) - paddle.getX();
            double paddleCenter = paddle.getWidth() / 2;
            double normalizedRelativeIntersectionX = (relativeIntersectX - paddleCenter) / paddleCenter;

            ball.setXVelocity(normalizedRelativeIntersectionX * Math.abs(ball.getXVelocity()));
            ball.setYVelocity(-ball.getYVelocity());
        }
    
    }

    /**
     * 
     * Handles the collision between the ball and the Game panel.
     * @param ball The ball object involved in the collision.
     * @param gamePanel The game panel.
     */
    void HandleBallGamepanelCollision(Ball ball, GamePanel gamePanel){
        double centerX = ball.getBoundary().getCenterX();
        double centerY = ball.getBoundary().getCenterY();
        double radius = ball.getBoundary().getHeight()/2;

        if(centerX + radius == gamePanel.getBrickPane().getColumnCount() || centerX - radius == 0 ){
            ball.setXVelocity(-ball.getXVelocity());
        }else if (centerY + radius == gamePanel.getBrickPane().getRowCount()) {
            ball.setYVelocity(-ball.getYVelocity());
        }
    }
}

    
