package Sprite;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import panels.GamePanel;

public class TirTest {
    private Tir tir;
    private static double delta = 0.0000001;

    @Before
    public void setup() {
        tir = new Tir(null, 20, 20, 10, 40);
    }

    @Test
    public void initialTest(){
        //Tests initial position of the paddle
        assertEquals(20, tir.x, delta);
        assertEquals(20, tir.x, delta);
    }

    @Test
    public void moveTest(){
        double old_y = tir.y;
        tir.move();
        assertEquals(old_y + tir.getYVelocity(), tir.y, delta); // Vérifier que la position a été mise à jour
    }
    

    

}
