package Sprite;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import Sprite.Bonus.TYPE_BONUS;

public class BonusTest {
    Bonus bonus;
    private static double delta = 0.0000001;

    @Before
    public void setup(){
        bonus = new Bonus(null, 300, 300, 20, 20, TYPE_BONUS.DECREASE_WIDTH_PADDLE);
    }

    @Test
    public void initialTest(){
        assertEquals(300, bonus.x, delta);
        assertEquals(300, bonus.y, delta);
    }

    @Test
    public void moveTest(){
        double old_y = bonus.y;
        bonus.move();
        assertEquals(bonus.y, old_y + bonus.getVelocity(), delta);
    }

    @Test
    public void typeOfBrickTest(){
        assertEquals(TYPE_BONUS.FAST_PADDLE , Bonus.typeByRand(25));
    }
}
