package Level;

import Sprite.Brick;

/**
 * Stores brick information for serialization.
 * @author Zhang Wenxiang
 */
public class BrickInfo {

    private String type;
    private double x;
    private double y;
    private double width;
    private double height;

     /**
     * Constructor to initialize BrickInfo using brick type and geometry.
     *
     * @param type   The brick type (class name)
     * @param x      The x-coordinate of the brick
     * @param y      The y-coordinate of the brick
     * @param width  The width of the brick
     * @param height The height of the brick
     */
    public BrickInfo(String type, double x, double y, double width, double height) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Constructor to initialize BrickInfo using a Brick object.
     *
     * @param brick The Brick object
     */
    public BrickInfo(Brick brick) {
        this.type = brick.getClass().getSimpleName();  
        this.x = brick.getX();
        this.y = brick.getY();
        this.width = brick.getWidth();
        this.height = brick.getHeight();
    }

    public String getType() {
        return type;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
