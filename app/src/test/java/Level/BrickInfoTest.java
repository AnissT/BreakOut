package Level;

import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.PowerUpBrick;
import Sprite.StrongBrick;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the BrickInfo class.
 *
 * These tests check the correct initialization and behavior of the BrickInfo class
 * when constructed using different types of Brick objects and when using explicit parameters.
 * 
 * @author Zhang Wenxiang
 */
public class BrickInfoTest {

    /**
     * Test the constructor of BrickInfo when initialized with a Brick object.
     *
     * This test checks that the BrickInfo object correctly copies the geometry (x, y, width, height)
     * from the NormalBrick object passed to it.
     * 
     */
    @Test
    public void testBrickInfoConstructorWithBrick() {
        
        // Create a NormalBrick object with sample values
        Brick brick = new NormalBrick(null, 100, 200, 50, 25);
        
        // Initialize BrickInfo with the brick
        BrickInfo brickInfo = new BrickInfo(brick);

        // Assert that the values are correctly copied
        assertEquals(100.0, brickInfo.getX(), 0.001);
        assertEquals(200.0, brickInfo.getY(), 0.001);
        assertEquals(50.0, brickInfo.getWidth(), 0.001);
        assertEquals(25.0, brickInfo.getHeight(), 0.001);
    }

    /**
     * Test the constructor of BrickInfo when initialized with explicit parameters.
     * 
     * This test checks that the BrickInfo constructor correctly sets the geometry (x, y, width, height)
     * when passed as parameters, even when no brick object is provided.
     * 
     */
    @Test
    public void testBrickInfoConstructorWithParameters() {

        // Initialize BrickInfo directly with parameters
        BrickInfo brickInfo = new BrickInfo(null, 300, 400, 50, 25);

        // Assert that the values are correctly set
        assertEquals(300.0, brickInfo.getX(), 0.001);
        assertEquals(400.0, brickInfo.getY(), 0.001);
        assertEquals(50.0, brickInfo.getWidth(), 0.001);
        assertEquals(25.0, brickInfo.getHeight(), 0.001);
    }

    /**
     * Test the constructor of BrickInfo with different types of Brick objects.
     * 
     * This test verifies that the constructor correctly identifies and stores the type of brick (e.g., 
     * "NormalBrick", "StrongBrick", "PowerUpBrick") passed to the BrickInfo constructor.
     * 
     */
    @Test
    public void testBrickInfoConstructorWithDifferentBrickTypes() {
        
        // Create different types of Brick objects
        Brick brick1 = new NormalBrick(null, 100, 200, 50, 25);
        Brick brick2 = new StrongBrick(null, 100, 200, 50, 25);
        Brick brick3 = new PowerUpBrick(null, 100, 200, 50, 25);

        // Create BrickInfo objects from different Brick types
        BrickInfo brickInfo1 = new BrickInfo(brick1);
        BrickInfo brickInfo2 = new BrickInfo(brick2);
        BrickInfo brickInfo3 = new BrickInfo(brick3);

        // Assert that the type of brick is correctly set in BrickInfo
        assertEquals("NormalBrick", brickInfo1.getType());
        assertEquals("StrongBrick", brickInfo2.getType());
        assertEquals("PowerUpBrick", brickInfo3.getType());
    }
}
