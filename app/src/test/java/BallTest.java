
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Panels.GameOverTest;
import Panels.GamePanelTest;
import Sprite.*;
import javafx.application.Application;
import javafx.application.Platform;
import panels.GamePanel;

public class BallTest {

    private Ball ball;
    private int initialX = 50;
    private int initialY = 100;
    private int diameter = 30;
    private float xVelocity = 5.0f;
    private float yVelocity = -3.0f;
    private GamePanel panel;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setup() {
        Platform.runLater(() -> {
            ball = new Ball(initialX, initialY, diameter, xVelocity, yVelocity, null, null);
        });
    }

    @Test
    public void testInitialXPosition() {
        Platform.runLater(() -> {
            assertEquals(initialX, ball.getX(), 0.001);
        });
    }

    @Test
    public void testInitialYPosition() {
        Platform.runLater(() -> {
            assertEquals(initialY, ball.getY(), 0.001);
        });
    }

    @Test
    public void testDiameter() {
        Platform.runLater(() -> {
            assertEquals(diameter, ball.getDiameter(), 0.001);
        });
    }

    @Test
    public void testXVelocity() {
        Platform.runLater(() -> {
            assertEquals(xVelocity, ball.getXVelocity(), 0.001);
        });
    }

    @Test
    public void testYVelocity() {
        Platform.runLater(() -> {
            assertEquals(yVelocity, ball.getYVelocity(), 0.001);
        });
    }

    @Test
    public void testNullImage() {

        Platform.runLater(() -> {
            assertNull(ball.getImage());
        });
    }

}