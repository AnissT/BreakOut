package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import panels.GamePanel;

public class Laser extends Sprite {
    public static double timeLife = 2;

    private double width = 10;
    private double height;

    private Brick[] xChemin;

    private String pathLaser = "graphics/LaserBeam.png";

    //TODO ADD POWER



    public Laser(Image image, double x, double y, GamePanel gamepanel){
        super(image, x, y, gamepanel);
        xChemin = new Brick[getSizeXChemin()];
        fillXChemin();
        Brick[] bricksToDestroys = getBricksToDestroy();
        if (bricksToDestroys != null && bricksToDestroys.length > 0){
            height = bricksToDestroys[0].getY() - y;
        }
        else if (bricksToDestroys != null){
            height = gamepanel.getHeight() - y;
        }
    }

    public Laser(double x, double y, GamePanel gamepanel){
        this(null, x, y, gamepanel);
        super.setImage(pathLaser);
    }

    int getSizeXChemin(){
        Brick[][] bricks = gamepanel.getGridbrick();
        int size = 0;
        for (int i = 0; i < bricks.length; i++){
            for (int j = 0; j < bricks[i].length; j++){
                double xBrick = bricks[i][j].getX();
                double width = bricks[i][j].getWidth();
                boolean isBroken = bricks[i][j].isBroken();
                if (x >= xBrick && x <= xBrick + width && !isBroken){
                    size++;
                }
            }
        }
        return size;
    }

    void fillXChemin(){
        if (xChemin == null)
            return;
        Brick[][] bricks = gamepanel.getGridbrick();
        int cpt = 0;
        for (int i = 0; i < bricks.length; i++){
            for (int j = 0; j < bricks[i].length; j++){
                double xBrick = bricks[i][j].getX();
                double width = bricks[i][j].getWidth();
                boolean isBroken = bricks[i][j].isBroken();
                if (x >= xBrick && x <= xBrick + width && !isBroken){
                    xChemin[cpt++] = bricks[i][j];
                }
            }
        }
    }

    Brick[] getBricksToDestroy(){
        if (xChemin == null)
            return null; 
        
        int size = 1;
        double minY = xChemin[0].getY();
        for (int i = 1; i < xChemin.length; i++){
            if (xChemin[i].getY() < minY){
                size = 1;
                minY = xChemin[i].getY();
            }
            else if (xChemin[i].getY() == minY){
                size += 1;
            }
        }
        Brick[] bricks = new Brick[size];
        int cpt = 0;
        for (int i = 1; i < xChemin.length; i++){
            if (xChemin[i].getY() == minY){
                bricks[cpt++] = xChemin[i];
            }
        }
        return bricks;
    }



    @Override
    public void draw(GraphicsContext gc) {
        gc.drawImage(image, x, y, width, height);
    }

    @Override
    public void destroy() {

    }
    
}
