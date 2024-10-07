package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/*
 *@author Zhang Wenxiang 
 */

public class PowerUpBrickTest {

    private PowerUpBrick powerUpBrick;

    @Before
    public void setUp() {
        powerUpBrick = new PowerUpBrick(null, 0, 0, 0, 0);
    }


    @Test
    public void initialHealthTest(){
        //Tests initial health of normal bricks
        assertEquals(1, powerUpBrick.health);
    }

    @Test
    public void destroyTest() {
        //Tests that objects are correctly destroyed
        assertFalse(powerUpBrick.isBroken());

        powerUpBrick.destroy();

        assertTrue(powerUpBrick.isBroken());
    }


}
