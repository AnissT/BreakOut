package Panels;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SuperClassPanelTest{

    private SuperClassPanel panel;
    private Image testImage;

    @BeforeEach
    public void setUp() {
        // Initialisation de l'image de fond pour les tests
        testImage = new Image("/graphics/BackgroundImage.jpg");
        // Création d'une instance de SuperClassPanel pour les tests
        panel = new SuperClassPanel(testImage, "TestPanel");
    }

    @Test
    public void testInitialization() {
        // Vérifie que l'image de fond est bien initialisée
        assertNotNull(panel.background, "L'image de fond ne devrait pas être nulle");
        assertEquals("TestPanel", panel.getId(), "L'ID du panneau devrait être 'TestPanel'");
        assertTrue(panel.isFocused(), "Le panneau devrait avoir le focus");
    }

    @Test
    public void testSetBackground() {
        Image newBackground = new Image("/graphics/NewBackgroundImage.jpg");
        panel.setBackground(newBackground);
        assertEquals(newBackground, panel.background, "L'image de fond devrait être mise à jour");
    }

    @Test
    public void testKeypressedRight() {
        KeyEvent rightKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.RIGHT, false, false, false, false);
        int result = panel.Keypressed(rightKeyEvent);
        assertEquals(1, result, "Le retour doit être 1 lorsque la touche droite est pressée");
    }

    @Test
    public void testKeypressedLeft() {
        KeyEvent leftKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.LEFT, false, false, false, false);
        int result = panel.Keypressed(leftKeyEvent);
        assertEquals(-1, result, "Le retour doit être -1 lorsque la touche gauche est pressée");
    }

    @Test
    public void testKeypressedOtherKey() {
        KeyEvent otherKeyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.UP, false, false, false, false);
        int result = panel.Keypressed(otherKeyEvent);
        assertEquals(0, result, "Le retour doit être 0 pour une autre touche");
    }

    @Test
    public void testKeyreleasedRight() {
        KeyEvent rightKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.RIGHT, false, false, false, false);
        boolean result = panel.Keyrealeased(rightKeyReleased);
        assertTrue(result, "Le retour doit être vrai lorsque la touche droite est relâchée");
    }

    @Test
    public void testKeyreleasedLeft() {
        KeyEvent leftKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.LEFT, false, false, false, false);
        boolean result = panel.Keyrealeased(leftKeyReleased);
        assertTrue(result, "Le retour doit être vrai lorsque la touche gauche est relâchée");
    }

    @Test
    public void testKeyreleasedOtherKey() {
        KeyEvent otherKeyReleased = new KeyEvent(KeyEvent.KEY_RELEASED, "", "", KeyCode.UP, false, false, false, false);
        boolean result = panel.Keyrealeased(otherKeyReleased);
        assertEquals(false, result, "Le retour doit être faux pour une autre touche");
    }
}

