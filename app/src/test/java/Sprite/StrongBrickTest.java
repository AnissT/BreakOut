package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/*
 *@author Zhang Wenxiang 
 */

public class StrongBrickTest {

    private StrongBrick strongBrick;

    @Before
    public void setUp() {
        strongBrick = new StrongBrick(null, 0, 0, 0, 0);
    }


    @Test
    public void initialHealthTest(){
        //Tests initial health of normal bricks
        assertEquals(2, strongBrick.health);
    }

    @Test
    public void destroyTest() {
        //Tests that objects are correctly destroyed
        assertFalse(strongBrick.isBroken());

        strongBrick.destroy();

        assertTrue(strongBrick.isBroken());
    }


}
