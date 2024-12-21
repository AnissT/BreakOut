package CollisionHandler;

import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Sprite.Ball;
import Sprite.Brick;
import Sprite.Paddle;
import javafx.application.Platform;
import javafx.scene.image.Image;

public class CollisionHandlerTest {

    private Ball ballcollisepaddle_in_far_left;
    private Ball ballcollisepaddle_in_middle_left;
    private Ball ballcollisepaddle_in_middle;
    private Ball ballcollisepaddle_in_far_right;
    private Ball ballcollisepaddle_in_middle_right;

    private Ball ballcollisebrick_in_left;
    private Ball ballcollisebrick_in_right;
    private Ball ballcollisebrick_in_top;
    private Ball ballcollisebrick_in_bottom;
    private Ball ballcollisebrick_in_corner;

    private Brick brick;
    private Paddle paddle;
<<<<<<< HEAD
    private panels.GamePanel GamePanel;
=======
    private panels.GamePanel gamePanel;
>>>>>>> c57245f561b346052b4e5604a46cfd0a05fc5b0b

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setUp() {
        Platform.runLater(() -> {
            Image image = null;

            brick = new Brick(image, 40, 40, 20, 20);
            paddle = new Paddle(image, 20, 0, 30, 10, GamePanel);

            ballcollisepaddle_in_far_left = new Ball(15, 10, 10, 5, -5, GamePanel, image);
            ballcollisepaddle_in_middle_left = new Ball(25, 10, 10, 5, -5, GamePanel, image);
            ballcollisepaddle_in_middle = new Ball(30, 10, 10, 5, -5, GamePanel, image);
            ballcollisepaddle_in_middle_right = new Ball(35, 10, 10, 5, -5, GamePanel, image);
            ballcollisepaddle_in_far_right = new Ball(45, 10, 10, 5, -5, GamePanel, image);

            ballcollisebrick_in_left = new Ball(30, 45, 10, 5, 5, GamePanel, image);
            ballcollisebrick_in_right = new Ball(60, 45, 10, -5, 5, GamePanel, image);
            ballcollisebrick_in_top = new Ball(45, 60, 10, 5, -5, GamePanel, image);
            ballcollisebrick_in_bottom = new Ball(45, 30, 10, 5, 5, GamePanel, image);
            ballcollisebrick_in_corner = new Ball(35, 30, 10, 5, 5, GamePanel, image);
        });
    }

    @Test
    public void checkCollisionBallWithePaddle() {
        Platform.runLater(() -> {
            assertTrue(CollisionHandler.checkCollision(ballcollisepaddle_in_far_left, paddle));
            assertTrue(CollisionHandler.checkCollision(ballcollisepaddle_in_middle_left, paddle));
            assertTrue(CollisionHandler.checkCollision(ballcollisepaddle_in_middle, paddle));
            assertTrue(CollisionHandler.checkCollision(ballcollisepaddle_in_middle_right, paddle));
            assertTrue(CollisionHandler.checkCollision(ballcollisepaddle_in_far_right, paddle));
        });
    }

    @Test
    public void checkCollisionBallWitheBrick() {
        Platform.runLater(() -> {
            assertTrue(CollisionHandler.checkCollision(ballcollisebrick_in_left, brick));
            assertTrue(CollisionHandler.checkCollision(ballcollisebrick_in_right, brick));
            assertTrue(CollisionHandler.checkCollision(ballcollisebrick_in_top, brick));
            assertTrue(CollisionHandler.checkCollision(ballcollisebrick_in_bottom, brick));
            assertTrue(CollisionHandler.checkCollision(ballcollisebrick_in_corner, brick));
        });
    }

    @Test
    public void ChangesVelocityBallWithePaddle() {
        Platform.runLater(() -> {
            CollisionHandler.HandleBallPaddleCollision(ballcollisepaddle_in_far_left, paddle);
            assertTrue(ballcollisepaddle_in_far_left.getXVelocity() < 0
                    && ballcollisepaddle_in_far_left.getYVelocity() > 0);

            CollisionHandler.HandleBallPaddleCollision(ballcollisepaddle_in_middle_left, paddle);
            assertTrue(ballcollisepaddle_in_middle_left.getXVelocity() < 0
                    && ballcollisepaddle_in_middle_left.getYVelocity() > 0);

            CollisionHandler.HandleBallPaddleCollision(ballcollisepaddle_in_middle, paddle);
            assertTrue(
                    ballcollisepaddle_in_middle.getXVelocity() == 0 && ballcollisepaddle_in_middle.getYVelocity() > 0);

            CollisionHandler.HandleBallPaddleCollision(ballcollisepaddle_in_middle_right, paddle);
            assertTrue(ballcollisepaddle_in_middle_right.getXVelocity() > 0
                    && ballcollisepaddle_in_middle_right.getYVelocity() > 0);

            CollisionHandler.HandleBallPaddleCollision(ballcollisepaddle_in_far_right, paddle);
            assertTrue(ballcollisepaddle_in_far_right.getXVelocity() > 0
                    && ballcollisepaddle_in_far_right.getYVelocity() > 0);

            assertTrue(ballcollisepaddle_in_far_left.getXVelocity() < ballcollisepaddle_in_middle_left.getXVelocity()
                    && ballcollisepaddle_in_middle_right.getXVelocity() < ballcollisepaddle_in_far_right
                            .getXVelocity());
        });
    }

    @Test
    public void ChangesVelocityBallWitheBrick() {
        Platform.runLater(() -> {
<<<<<<< HEAD
            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_left, brick, GamePanel);
            assertTrue(ballcollisebrick_in_left.getXVelocity() < 0 && ballcollisebrick_in_left.getYVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_right, brick, GamePanel);
            assertTrue(ballcollisebrick_in_right.getXVelocity() > 0 && ballcollisebrick_in_right.getYVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_top, brick, GamePanel);
            assertTrue(ballcollisebrick_in_top.getYVelocity() > 0 && ballcollisebrick_in_top.getXVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_bottom, brick, GamePanel);
            assertTrue(ballcollisebrick_in_bottom.getYVelocity() < 0 && ballcollisebrick_in_bottom.getXVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_corner, brick, GamePanel);
=======
            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_left, brick, gamePanel);
            assertTrue(ballcollisebrick_in_left.getXVelocity() < 0 && ballcollisebrick_in_left.getYVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_right, brick, gamePanel);
            assertTrue(ballcollisebrick_in_right.getXVelocity() > 0 && ballcollisebrick_in_right.getYVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_top, brick, gamePanel);
            assertTrue(ballcollisebrick_in_top.getYVelocity() > 0 && ballcollisebrick_in_top.getXVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_bottom, brick, gamePanel);
            assertTrue(ballcollisebrick_in_bottom.getYVelocity() < 0 && ballcollisebrick_in_bottom.getXVelocity() > 0);

            CollisionHandler.HandleBallBrickCollision(ballcollisebrick_in_corner, brick, gamePanel);
>>>>>>> c57245f561b346052b4e5604a46cfd0a05fc5b0b
            assertTrue(ballcollisebrick_in_corner.getXVelocity() < 0 && ballcollisebrick_in_corner.getYVelocity() < 0);
        });
    }
}
