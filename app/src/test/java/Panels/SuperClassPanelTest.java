package Panels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import panels.*;

public class SuperClassPanelTest {

    private SuperClassPanel panel;
    private Image testImage;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setUp() {
        Platform.runLater(() -> {
            // Initialisation de l'image de fond pour les tests
            testImage = new Image("/graphics/BackgroundImage.jpeg");
            // Création d'une instance de SuperClassPanel pour les tests
            panel = new SuperClassPanel(testImage, "TestPanel");
        });
    }

    @Test
    public void testKeypressedRight() {
        Platform.runLater(() -> {
            KeyEvent rightKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.RIGHT, false, false, false,
                    false);
            int result = panel.Keypressed(rightKeyEvent);
            assertEquals(1, result, 0);
        });
    }

    @Test
    public void testKeypressedLeft() {
        Platform.runLater(() -> {
            KeyEvent leftKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.LEFT, false, false, false,
                    false);
            int result = panel.Keypressed(leftKeyEvent);
            assertEquals(-1, result);
        });
    }

    @Test
    public void testKeypressedOtherKey() {
        Platform.runLater(() -> {
            KeyEvent otherKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false);
            int result = panel.Keypressed(otherKeyEvent);
            assertEquals(0, result);
        });
    }

    @Test
    public void testKeyreleasedRight() {
        Platform.runLater(() -> {
            KeyEvent rightKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.RIGHT, false, false, false,
                    false);
            boolean result = panel.Keyrealeased(rightKeyReleased);
            assertTrue("Le retour doit être vrai lorsque la touche droite est relâchée", result);
        });
    }

    @Test
    public void testKeyreleasedLeft() {
        Platform.runLater(() -> {
            KeyEvent leftKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.LEFT, false, false, false,
                    false);
            boolean result = panel.Keyrealeased(leftKeyReleased);
            assertTrue("Le retour doit être vrai lorsque la touche gauche est relâchée", result);
        });
    }

    @Test
    public void testKeyreleasedOtherKey() {
        Platform.runLater(() -> {
            KeyEvent otherKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.UP, false, false, false,
                    false);
            boolean result = panel.Keyrealeased(otherKeyReleased);
            assertTrue("la touche doit etre relaché", result);
        });
    }
}
