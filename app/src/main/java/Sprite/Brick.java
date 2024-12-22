package Sprite;

import java.util.Random;

import Sprite.Bonus.TYPE_BONUS;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

/**
 * @author Zhang Wenxiang
 */

public class Brick extends Sprite {

    // denotes how many times can the Brick still get hit
    protected int health;
    private static String[] ImagePaths = { "/graphics/BriquesBlue.png", "/graphics/BrownbriqueBriques.png",
            "/graphics/CyanBrique.png", "/graphics/GrayBrique.png", "/graphics/GreenBrique.png",
            "/graphics/PurpleBrique.png", "/graphics/RedBriques.png", "/graphics/RedBrokenBrique.png",
            "/graphics/OrangeBrique.png" };

    public String[] getImagePaths() {
        return ImagePaths;
    }

    protected TYPE_BONUS typeBonus;

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    // denotes if the brick is broken(should be painted)
    protected boolean isBroken;

    public void setBroken(boolean isBroken) {
        this.isBroken = isBroken;
    }

    public Brick(Image image, double x, double y, double width, double height) {
        super(image, x, y, width, height);
        this.isBroken = false;
        Random random = new Random();
        this.setImage(ImagePaths[random.nextInt(100) % ImagePaths.length]);

    }

    public Brick(Image image, double x, double y, double height, double width, TYPE_BONUS typeBonus) {
        this(image, x, y, height, width);
        this.typeBonus = typeBonus;
        Random random = new Random();
        this.setImage(ImagePaths[random.nextInt(100) % ImagePaths.length]);
    }

    /**
     * @return returns if the brick is broken
     */
    public boolean isBroken() {
        return isBroken;
    }

    /**
     * @return returns if the brick has a Bonus
     */
    public boolean hasBonus() {
        return typeBonus != null;
    }

    /**
     * @return returns the Bonus
     */
    public TYPE_BONUS getTypeBonus() {
        return typeBonus;
    }

    @Override
    public void draw(GraphicsContext gc) {
        if (!this.isBroken()) {

            gc.drawImage(this.image, x, y, width, height);
        }
    }

    @Override
    public void destroy() {
        this.isBroken = true;
    }
}
