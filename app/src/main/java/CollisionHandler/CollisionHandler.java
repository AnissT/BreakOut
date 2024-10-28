package CollisionHandler;

import org.checkerframework.checker.units.qual.s;

import com.google.common.collect.Sets;

import Sprite.*;
import javafx.geometry.Rectangle2D;

public class CollisionHandler {

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of right or left
     * 
     * @param sprite1 any sprite that you want.
     * @param sprite2 any sprite that you want.
     * 
     * @return true if there bounds are adjacent in the right of them or
     *         left.Rectangle2D ballRect = ball.getBounds();
     */
    static boolean areRectanglesAdjacentHorizontal(Sprite sprite1, Sprite sprite2) {
        Rectangle2D r1 = sprite1.getBoundary();
        Rectangle2D r2 = sprite2.getBoundary();
        return (r1.getMinY() + r1.getHeight() == r2.getMinY() || r2.getMinY() + r2.getHeight() == r1.getMinY()) &&
                (r1.getMinX() <= r2.getMinX() + r2.getWidth() && r2.getMinX() <= r1.getMinX() + r1.getWidth());

    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of them or bottom
     * 
     * @param sprite1 any sprite that you want.
     * @param sprite2 any sprite that you want.
     * 
     * @return true if there bounds are adjacent in the top of them or bottom.
     */
    static boolean areRectanglesAdjacentVertical(Sprite sprite1, Sprite sprite2) {
        Rectangle2D r1 = sprite1.getBoundary();
        Rectangle2D r2 = sprite2.getBoundary();
        return (r1.getMinX() + r1.getWidth() == r2.getMinX() || r2.getMinX() + r2.getWidth() == r1.getMinX()) &&
                (r1.getMinY() <= r2.getMinY() + r2.getHeight() && r2.getMinY() <= r1.getMinY() + r1.getHeight());
    }

    /**
     * 
     * check if there is a collision between two sprites
     * 
     * @param sprite1 any sprite that you want.
     * @param sprite2 any sprite that you want.
     * 
     * @return true if there is collision else false.
     */
    static boolean checkCollision(Sprite sprite1, Sprite sprite2) {
        return sprite1.getBoundary().intersects(sprite2.getBoundary())
                || areRectanglesAdjacentHorizontal(sprite1, sprite2) || areRectanglesAdjacentVertical(sprite1, sprite2);
    }

    /**
     * 
     * check if there is a collision between two sprites
     * changes the direction of the ball in relation to the side touched
     * 
     * @param ball  any ball that you want.
     * @param brick any brick that you want.
     */
    public void HandleBallBrickCollision(Ball ball, Brick brick) {
        if (checkCollision(ball, brick)) {
            if (areRectanglesAdjacentVertical(ball, brick)) {
                ball.setXVelocity(-ball.getXVelocity());

            } else {
                ball.setYVelocity(-ball.getYVelocity());
            }
            brick.setBroken(true);
        }
    }

    /**
     * 
     * Handles the collision between the ball and the paddle.
     * This method try to adjusts the ball's horizontal velocity to create a dynamic
     * bouncing like in original breakout game
     * 
     * @param ball   The ball object involved in the collision.
     * @param paddle The paddle object involved in the collision.
     */
    public void HandleBallPaddleCollision(Ball ball, Paddle paddle) {
        if (checkCollision(ball, paddle)) {
            double relativeIntersectX = (ball.getX() + ball.getDiameter() / 2) - paddle.getX();
            double paddleCenter = paddle.getWidth() / 2;
            double normalizedRelativeIntersectionX = (relativeIntersectX - paddleCenter) / paddleCenter;

            ball.setXVelocity((float) normalizedRelativeIntersectionX * Math.abs(ball.getXVelocity()));
            ball.setYVelocity(-ball.getYVelocity());
        }

    }
}
