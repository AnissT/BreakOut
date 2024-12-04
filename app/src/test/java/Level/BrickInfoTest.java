package Level;

import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.PowerUpBrick;
import Sprite.StrongBrick;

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

    @Test
    public void testBrickInfoConstructorWithDifferentBrickTypes() {
        
        Brick brick1 = new NormalBrick(null, 100, 200, 50, 25);
        Brick brick2 = new StrongBrick(null, 100, 200, 50, 25);
        Brick brick3 = new PowerUpBrick(null, 100, 200, 50, 25);

        BrickInfo brickInfo1 = new BrickInfo(brick1);
        BrickInfo brickInfo2 = new BrickInfo(brick2);
        BrickInfo brickInfo3 = new BrickInfo(brick3);

        assertEquals("NormalBrick", brickInfo1.getType());
        assertEquals("StrongBrick", brickInfo2.getType());
        assertEquals("PowwerUpBrick", brickInfo3.getType());
    }
}