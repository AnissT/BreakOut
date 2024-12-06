
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import Sprite.*;

import panels.GamePanel;

public class BallTest {

    private Ball ball;
    private int initialX = 50;
    private int initialY = 100;
    private int diameter = 30;
    private float xVelocity = 5.0f;
    private float yVelocity = -3.0f;
    private GamePanel panel;

    @Before
    public void setup() {
        panel = new GamePanel();
        ball = new Ball(initialX, initialY, diameter, xVelocity, yVelocity, panel, null);
    }

    @Test
    public void testInitialXPosition() {
        assertEquals(initialX, ball.getX());
    }

    @Test
    public void testInitialYPosition() {
        assertEquals(initialY, ball.getY());
    }

    @Test
    public void testDiameter() {
        assertEquals(diameter, ball.getDiameter());
    }

    @Test
    public void testXVelocity() {
        assertEquals(xVelocity, ball.getXVelocity(), 0.001);
    }

    @Test
    public void testYVelocity() {
        assertEquals(yVelocity, ball.getYVelocity(), 0.001);
    }

    @Test
    public void testNullImage() {
        assertNull(ball.getImage());
    }

<<<<<<< HEAD
    @Test
    public void testGamePanelNotNull() {
        assertNotNull(ball.getGamePanel());
    }

=======
>>>>>>> e37d81b8d9f16168e316eb29c5d130bafa896637
}