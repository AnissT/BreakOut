package Sprite;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import panels.GamePanel;

public class Laser extends Sprite {
    public static double timeLife = 2;

    private double width;
    private double height;

    private List<Brick> bricksInPath;
    private List<Brick> bricksToDestroys;


    private String pathLaser = "graphics/LaserBeam.png";


    public Laser(Image image, double x, double y,double width, GamePanel gamepanel){
        super(image, x, y, gamepanel);
        this.width = width;
        bricksInPath = new ArrayList<Brick>();
        findBricksInPath();
        bricksToDestroys = new ArrayList<Brick>();
        findBricksToDestroy();
        height = gamepanel.getHeight() - y;
        if (bricksToDestroys.size() > 0){
            height = bricksToDestroys.get(0).getY() - y;
        }
    }

    public Laser(double x, double y, double width, GamePanel gamepanel){
        this(null, x, y, width, gamepanel);
        super.setImage(pathLaser);
    }

    // A helper method to check if the brick intersects the laser's path
    private boolean isBrickInPath(Brick brick) {
        double xBrick = brick.getX();
        double width = brick.getWidth();
        return x >= xBrick && x <= xBrick + width && !brick.isBroken();
    }

    private void findBricksInPath(){
        Brick[][] bricks = gamepanel.getGridbrick();
        for (int i = 0; i < bricks.length; i++){
            for (int j = 0; j < bricks[i].length; j++){
                if (isBrickInPath(bricks[i][j])){
                    bricksInPath.add(bricks[i][j]);
                }
            }
        }
    }

    private void findBricksToDestroy(){
        if (bricksInPath.size() == 0)
            return; 

        double minY = bricksInPath.get(0).getY();
        for (int i = 1; i < bricksInPath.size(); i++){
            if (bricksInPath.get(i).getY() < minY){
                minY = bricksInPath.get(i).getY();
            }
        }
        for (int i = 1; i < bricksInPath.size(); i++){
            if (bricksInPath.get(i).getY() == minY){
                bricksToDestroys.add(bricksInPath.get(i));
            }
        }
    }

    public List<Brick> getBricksToDestroy(){
        return bricksToDestroys;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, x, y, width, height);
    }

    @Override
    public void destroy() {

    }
    
}
