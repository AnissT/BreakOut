package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;
import panels.Gamepanel;

public class PaddleTest {
    private Gamepanel gamepanel;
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

            gamepanel = new Gamepanel();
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
        //Tests if the paddle move
        double old_x = paddle.x;
        paddle.setRightDir(true); // set direction to move right
        paddle.moveKeyboard(); // move the paddle to the right
        assertEquals(old_x + paddle.getMaxVelocity(), paddle.x, delta);

            // Tests if the paddle move
            double old_x = paddle.x;
            paddle.setDirection(1); // set direction to move right
            paddle.moveKeyboard(); // move the paddle to the right
            assertEquals(old_x + paddle.getMaxVelocity(), paddle.x, delta);

            paddle.moveMouse(120); // move the paddle with the mouse
            assertEquals(120, paddle.x, delta);

        paddle.mouseStopMoving();
        paddle.setRightDir(false);
        paddle.setLeftDir(true); // set direction to move left
        paddle.moveKeyboard(); // move the paddle to the left
        assertEquals(old_x - paddle.getMaxVelocity(), paddle.x, delta);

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

    @Test
    public void InverseDirectionTest(){
        double old_x = paddle.x;
        paddle.setLeftDir(false); // set direction to move left
        paddle.setInverseDirection(true);
        paddle.moveKeyboard(); // move the paddle to the left but inversed so move to the right
        assertEquals(old_x - paddle.getMaxVelocity(), paddle.x, delta);
    }


}
