package Sprite;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Bonus extends Sprite {

    private boolean isDestroy;

    private double yVelocity = 10;

    private TYPE_BONUS type;

    private String pathFastPaddle;
    private String pathSlowPaddle;
    private String pathIncreaseWidthPaddle;
    private String pathDecreaseWidthPaddle;
    private String pathThreeBall;
    private String pathFastBall;
    private String pathSlowBall;
    private String pathOneUp;
    private String pathFireBall;
    private String pathPoints50;
    private String pathPoints100;
    private String pathPoints500;

    enum TYPE_BONUS {
        FAST_PADDLE, SLOW_PADDLE, INCREASE_WIDTH_PADDLE, DECREASE_WIDTH_PADDLE, THREE_BALL, FAST_BALL, SLOW_BALL,
        ONE_UP, FIRE_BALL, POINTS_50, POINTS_100, POINTS_500
    };


    public Bonus(Image image, double x, double y, double width, double height, TYPE_BONUS type) {
        super(image, x, y, width, height);
        this.type = type;
        isDestroy = false;
    }

    public Bonus(double x, double y, double width, double height, TYPE_BONUS type) {
        this(null, x, y, width, height, type);
        this.setImage();
    }

    public void setImage() {
        switch (type) {
            case FAST_PADDLE:
                super.setImage(pathFastPaddle);
                break;
                
            case SLOW_PADDLE:
                super.setImage(pathSlowPaddle);
                break;
        
            case INCREASE_WIDTH_PADDLE:
                super.setImage(pathIncreaseWidthPaddle);
                break;
        
            case DECREASE_WIDTH_PADDLE:
                super.setImage(pathDecreaseWidthPaddle);
                break;
        
            case THREE_BALL:
                super.setImage(pathThreeBall);
                break;
        
            case FAST_BALL:
                super.setImage(pathFastBall);
                break;
        
            case SLOW_BALL:
                super.setImage(pathSlowBall);
                break;
        
            case ONE_UP:
                super.setImage(pathOneUp);
                break;
        
            case FIRE_BALL:
                super.setImage(pathFireBall);
                break;
        
            case POINTS_50:
                super.setImage(pathPoints50);
                break;
        
            case POINTS_100:
                super.setImage(pathPoints100);
                break;
        
            case POINTS_500:
                super.setImage(pathPoints500);
                break;
        
            default:
                break;
        }
        
    }

    public void move(){
        y -= yVelocity ;
    }


    public boolean isDestroy(){
        return isDestroy;
    }

    @Override
    public void draw(GraphicsContext gc) {
        if (!isDestroy){
            gc.drawImage(image, x, y, width, height);
        }
    }

    @Override
    public void destroy() {
        isDestroy = true;
    }

}
