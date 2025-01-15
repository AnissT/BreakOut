package Sprite;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;

/*
 *@author Zhang Wenxiang 
 */

public class PowerUpBrickTest {

    private PowerUpBrick powerUpBrick;

    @BeforeClass
    public static void inittoolKit() {
        try {
            Platform.startup(() -> {
                // Initialisation du toolkit JavaFX
                new javafx.embed.swing.JFXPanel();
            });
        } catch (IllegalStateException e) {
            // Ignore si le toolkit est déjà initialisé
        }
    }

    @Before
    public void setUp() {
        Platform.runLater(() -> {
            powerUpBrick = new PowerUpBrick(null, 0, 0, 0, 0);
        });
    }

    @Test
    public void initialHealthTest() {
        // Tests initial health of normal bricks
        Platform.runLater(() -> {
            assertEquals(3, powerUpBrick.getHealth());
        });
    }

    @Test
    public void destroyTest() {
        // Tests that objects are correctly destroyed
        Platform.runLater(() -> {
            assertFalse(powerUpBrick.isBroken());

            powerUpBrick.destroy();

            assertTrue(powerUpBrick.isBroken());
        });
    }

}
