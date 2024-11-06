package Panels;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.text.Text;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameOverTest {

    private GameOver gameOverPanel;

    @BeforeEach
    void setUp() {
        gameOverPanel = new GameOver();
    }

    @Test
    void testBackgroundImageInitialization() {
        // Vérifie que l'image de fond est correctement initialisée
        Image backgroundImage = gameOverPanel.getBackgroundImage();
        assertNotNull(backgroundImage, "L'image de fond devrait être initialisée");
        assertEquals("/graphics/GameOverImage.jpeg", backgroundImage.getUrl(), "Le chemin de l'image de fond est incorrect");
    }

    @Test
    void testGameOverTextInitialization() {
        // Recherche du texte "Game Over" par son ID et vérifie qu'il est bien initialisé
        Text gameOverText = (Text) gameOverPanel.lookup("#GameOver");
        assertNotNull(gameOverText, "Le texte 'Game Over' devrait être initialisé");
        assertEquals("Game Over", gameOverText.getText(), "Le texte affiché devrait être 'Game Over'");

        // Vérifie la position du texte
        assertEquals(200, gameOverText.getLayoutX(), "La position X du texte Game Over devrait être 200");
        assertEquals(220, gameOverText.getLayoutY(), "La position Y du texte Game Over devrait être 220");
    }

    @Test
    void testRestartButtonInitialization() {
        // Recherche du bouton de redémarrage par son ID et vérifie qu'il est bien initialisé
        Button restartButton = (Button) gameOverPanel.lookup("#Restart");
        assertNotNull(restartButton, "Le bouton 'Restart' devrait être initialisé");
        assertEquals("Restart the Game", restartButton.getText(), "Le texte du bouton devrait être 'Restart the Game'");

        // Vérifie la position du bouton
        assertEquals(320, restartButton.getLayoutX(), "La position X du bouton Restart devrait être 320");
        assertEquals(300, restartButton.getLayoutY(), "La position Y du bouton Restart devrait être 300");
    }
}

