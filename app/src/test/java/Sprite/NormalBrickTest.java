package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/*
 *@author Zhang Wenxiang 
 */

public class NormalBrickTest {
    private NormalBrick normalBrick;

    @Before
    public void setUp() {
        normalBrick = new NormalBrick(0, 0, 0, 0);
    }


    @Test
    public void initialHealthTest(){
        //Tests initial health of normal bricks
        assertEquals(1, normalBrick.health, 0);
    }

    @Test
    public void destroyTest() {
        //Tests that objects are correctly destroyed
        assertFalse(normalBrick.isBroken());

        normalBrick.destroy();

        assertTrue(normalBrick.isBroken());
    }


}
