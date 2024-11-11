package Level;

import Sprite.Brick;
import Sprite.NormalBrick;
import org.junit.Test;
import static org.junit.Assert.*;

public class BrickInfoTest {

    @Test
    public void testBrickInfoConstructorWithBrick() {
        
        Brick brick = new NormalBrick(null, 100, 200, 50, 25);
        
        
        BrickInfo brickInfo = new BrickInfo(brick);

        assertEquals(100.0, brickInfo.getX(), 0.001);
        assertEquals(200.0, brickInfo.getY(), 0.001);
        assertEquals(50.0, brickInfo.getWidth(), 0.001);
        assertEquals(25.0, brickInfo.getHeight(), 0.001);
    }

    @Test
    public void testBrickInfoConstructorWithParameters() {

        BrickInfo brickInfo = new BrickInfo(null, 300, 400, 50, 25);

        assertEquals(300.0, brickInfo.getX(), 0.001);
        assertEquals(400.0, brickInfo.getY(), 0.001);
        assertEquals(50.0, brickInfo.getWidth(), 0.001);
        assertEquals(25.0, brickInfo.getHeight(), 0.001);
    }
}