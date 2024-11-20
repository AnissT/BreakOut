package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;
import panels.GamePanel;

public class PaddleTest {
    private GamePanel gamepanel;
    private Paddle paddle;
    private static double delta = 0.0000001;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setup() {
        Platform.runLater(() -> {

            gamepanel = new GamePanel();
            paddle = new Paddle(null, 0, 0, 40, 5, gamepanel);
        });
    }

    @Test
    public void initialTest() {
        Platform.runLater(() -> {

            // Tests initial position of the paddle
            assertEquals(0, paddle.x, delta);
            assertEquals(0, paddle.x, delta);
        });
    }

    @Test
    public void moveTest() {
        Platform.runLater(() -> {

            // Tests if the paddle move
            double old_x = paddle.x;
            paddle.setDirection(1); // set direction to move right
            paddle.moveKeyboard(); // move the paddle to the right
            assertEquals(old_x + paddle.getMaxVelocity(), paddle.x, delta);

            paddle.moveMouse(120); // move the paddle with the mouse
            assertEquals(120, paddle.x, delta);

            old_x = paddle.x;
            paddle.moveKeyboard(); // don't move because the mouse is moving
            assertEquals(old_x, paddle.x, delta);

            paddle.mouseStopMoving();
            paddle.setDirection(-1); // set direction to move left
            paddle.moveKeyboard(); // move the paddle to the left
            assertEquals(old_x - paddle.getMaxVelocity(), paddle.x, delta);

            paddle.moveMouse(gamepanel.getWidth() + 123); // move to the right more than the gamepanel
            assertEquals(gamepanel.getWidth(), paddle.x, delta);

            paddle.moveMouse(-150); // move to the left more than the gamepanel
            assertEquals(0, paddle.x, delta);
        });
    }

    @Test
    public void boostVelocityTest() {
        Platform.runLater(() -> {

            double old_maxVelocity = paddle.getMaxVelocity();
            paddle.increaseMaxVelocity(); // increase the maxvelocity
            assertTrue(paddle.getMaxVelocity() > old_maxVelocity);
            old_maxVelocity = paddle.getMaxVelocity();
            paddle.decreaseMaxVelocity(); // decrease the maxvelocity
            assertTrue(paddle.getMaxVelocity() < old_maxVelocity);
        });
    }

    @Test
    public void boostSizeTest() {
        Platform.runLater(() -> {

            double old_width = paddle.getWidth();
            paddle.increaseWidth(); // increase the width of the paddle
            assertTrue(paddle.getWidth() > old_width);
            old_width = paddle.getWidth();
            paddle.decreaseWidth(); // decrease the width of the paddle
            assertTrue(paddle.getWidth() < old_width);
        });
    }

}
