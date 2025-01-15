package CollisionHandler;

import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import Sprite.Ball;
import Sprite.Bonus;
import Sprite.Brick;
import Sprite.Paddle;
import Sprite.Sprite;
import Sprite.Tir;
import javafx.geometry.Rectangle2D;
import panels.GamePanel;

public class CollisionHandler {

    private static boolean intersects(Sprite sprite1, Sprite sprite2) {
        return sprite1.getBoundary().intersects(sprite2.getBoundary());
    }

    private static boolean intersects(Ball ball, Sprite sprite) {
        Ellipse2D ellipse = ball.getBounds();
        Rectangle2D rectangle = sprite.getBoundary();
        double radius = ellipse.getHeight() / 2;
        double closestX = Math.max(rectangle.getMinX(),
                Math.min(ellipse.getCenterX(), rectangle.getMinX() + rectangle.getWidth()));
        double closestY = Math.max(rectangle.getMinY(),
                Math.min(ellipse.getCenterY(), rectangle.getMinY() + rectangle.getHeight()));
        double distanceX = (ellipse.getCenterX() - closestX) / radius;
        double distanceY = (ellipse.getCenterY() - closestY) / radius;
        return (distanceX * distanceX + distanceY * distanceY) <= 1;
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of right or left.
     * 
     * @param rectangle1 bounds of sprite.
     * @param rectangle2 bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the right of them or left.
     */
    private static boolean areRectanglesAdjacentHorizontal(Sprite sprite1, Sprite sprite2) {
        Rectangle2D rectangle1 = sprite1.getBoundary();
        Rectangle2D rectangle2 = sprite2.getBoundary();
        return (rectangle1.getMinY() + rectangle1.getHeight() == rectangle2.getMinY()
                || rectangle2.getMinY() + rectangle2.getHeight() == rectangle1.getMinY()) &&
                (rectangle1.getMinX() <= rectangle2.getMinX() + rectangle2.getWidth()
                        && rectangle2.getMinX() <= rectangle1.getMinX() + rectangle1.getWidth());

    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of right or left.
     * 
     * @param ellipse   bounds of ball.
     * @param rectangle bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the right of them or left.
     */
    private static boolean areRectanglesAdjacentHorizontal(Ball ball, Sprite sprite) {
        Ellipse2D ellipse = ball.getBounds();
        Rectangle2D rectangle = sprite.getBoundary();
        double closestY = Math.max(rectangle.getMinY(),
                Math.min(ellipse.getCenterY(), rectangle.getMinY() + rectangle.getWidth()));
        return intersects(ball, sprite) && (closestY == rectangle.getMinY() || closestY == rectangle.getMaxY());
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of them or bottom.
     * 
     * @param rectangle1 bounds of sprite.
     * @param rectangle2 bounds of sprite.
     * 
     * @return true if there bounds are adjacent in the top of them or bottom.
     */
    private static boolean areRectanglesAdjacentVertical(Sprite sprite1, Sprite sprite2) {
        Rectangle2D rectangle1 = sprite1.getBoundary();
        Rectangle2D rectangle2 = sprite2.getBoundary();
        return (rectangle1.getMinX() + rectangle1.getWidth() == rectangle2.getMinX()
                || rectangle2.getMinX() + rectangle2.getWidth() == rectangle1.getMinX()) &&
                (rectangle1.getMinY() <= rectangle2.getMinY() + rectangle2.getHeight()
                        && rectangle2.getMinY() <= rectangle1.getMinY() + rectangle1.getHeight());
    }

    /**
     * 
     * check if two bounds of sprites are adjacent in the top of them or bottom.
     * 
     * @param ellipse   bounds of ball.
     * @param rectangle bounds of sprite.
     * 
     * @return true if there bounds are adjacent/intersect in the top of them or
     *         bottom.
     */
    private static boolean areRectanglesAdjacentVertical(Ball ball, Sprite sprite) {
        Ellipse2D ellipse = ball.getBounds();
        Rectangle2D rectangle = sprite.getBoundary();
        double closestX = Math.max(rectangle.getMinX(),
                Math.min(ellipse.getCenterX(), rectangle.getMinX() + rectangle.getWidth()));
        return intersects(ball, sprite) && (closestX == rectangle.getMinX() || closestX == rectangle.getMaxX());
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
    public static boolean checkCollision(Sprite sprite1, Sprite sprite2) {
        return intersects(sprite1, sprite2) || areRectanglesAdjacentHorizontal(sprite1, sprite2)
                || areRectanglesAdjacentVertical(sprite1, sprite2);
    }

    /**
     * 
     * check if there is a collision between two sprites
     * changes the direction of the ball in relation to the side touched
     * 
     * @param ball  any ball that you want.
     * @param brick any brick that you want.
     */
    public static boolean HandleBallBrickCollision(Ball ball, Brick brick, GamePanel gamePanel) {
        boolean bool = false;

        if (checkCollision(ball, brick)) {
            SoundLauncher.play(SoundLauncher.class.getResource("/audio/bb-ball.wav").toString());
            brick.setHealth(brick.getHealth() - 1);

            if (brick.getHealth() == 0) {
                brick.destroy();
                bool = true;
            }
            Random random = new Random();

            brick.setImage(brick.getImagePaths()[random.nextInt(100) % brick.getImagePaths().length]);
            if (areRectanglesAdjacentVertical(ball, brick) && areRectanglesAdjacentHorizontal(ball, brick)) {
                ball.setXVelocity(-ball.getXVelocity());
                ball.setYVelocity(-ball.getYVelocity());
            } else if (areRectanglesAdjacentVertical(ball, brick)) {
                ball.setXVelocity(-ball.getXVelocity());

            } else {
                ball.setYVelocity(-ball.getYVelocity());
            }
            if (brick.isBroken() && brick.hasBonus()) {
                Bonus b = new Bonus(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight(),
                        brick.getTypeBonus());
                gamePanel.addBonus(b);
            }

        }
        return bool;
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
    public static void HandleBallPaddleCollision(Ball ball, Paddle paddle) {
        if (checkCollision(ball, paddle)) {
            double ballCenterX = ball.getX() + ball.getDiameter() / 2;
            double paddleX = paddle.getX();
            double paddleWidth = paddle.getWidth();
            double impactPosition = 1.5 * (ballCenterX - paddleX) / paddleWidth;
            double maxVelocityChange = Math
                    .sqrt(ball.getYVelocity() * ball.getYVelocity() + ball.getXVelocity() * ball.getXVelocity());
            double newVelocityX = (impactPosition - 0.75) * maxVelocityChange;

            ball.setXVelocity(newVelocityX);
            ball.setYVelocity(
                    -Math.sqrt(maxVelocityChange * maxVelocityChange - ball.getXVelocity() * ball.getXVelocity()));

        }

    }

    /**
     * 
     * Handles the collision between the ball and the Game panel.
     * 
     * @param ball      The ball object involved in the collision.
     * @param gamePanel The game panel.
     */

    public static void HandleSpriteGamepanelCollision(Ball ball, GamePanel gamepanel) {
        double centerX = ball.getBounds().getCenterX();
        double centerY = ball.getBounds().getCenterY();
        double radius = ball.getBounds().getHeight() / 2;

        if (centerX + radius >= gamepanel.getCanvas().getWidth() || centerX - radius <= 0) {
            ball.setXVelocity(-ball.getXVelocity());
        } else if (centerY <= 0) {
            ball.setYVelocity(-ball.getYVelocity());
        }
    }

    public static boolean HandleBonusPaddleCollision(Bonus bonus, Paddle paddle, GamePanel gamepanel) {
        if (checkCollision(bonus, paddle) && !bonus.isDestroy()) {
            SoundLauncher.play(SoundLauncher.class.getResource("/audio/bb-bonus.wav").toString());
            gamepanel.activateBonus(paddle, bonus);
            bonus.destroy();
            return true;
        }
        return false;
    }

    public static boolean HandleTirBrickCollision(Tir tir, Brick brick) {
        if (checkCollision(tir, brick) && !tir.isDestroy() && !brick.isBroken()) {
            brick.setHealth(brick.getHealth() - 1);
            if (brick.getHealth() == 0) {
                brick.destroy();
            }
            return true;
        }
        return false;
    }
}
