package Panels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import panels.*;

public class GameOverTest {

    private GameOver gameOverPanel;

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
            gameOverPanel = new GameOver();
        });
    }

    @Test
    public void testGameOverTextInitialization() {
        // Recherche du texte "Game Over" par son ID et vérifie qu'il est bien
        // initialisé
        Platform.runLater(() -> {
            Text gameOverText = (Text) gameOverPanel.lookup("GameOver");
            assertNotNull("Le texte 'Game Over' devrait être initialisé", gameOverText);
            assertEquals("Game Over", gameOverText.getText(), "Le texte affiché devrait être 'Game Over'");

            // Vérifie la position du texte
            assertEquals(200, gameOverText.getLayoutX(), 5);
            assertEquals(220, gameOverText.getLayoutY(), 5);
        });
    }

    @Test
    public void testRestartButtonInitialization() {
        // Recherche du bouton de redémarrage par son ID et vérifie qu'il est bien
        // initialisé
        Platform.runLater(() -> {
            Button restartButton = (Button) gameOverPanel.lookup("Restart");
            assertNotNull("Le bouton 'Restart' devrait être initialisé", restartButton);
            assertEquals("Le texte du bouton devrait être 'Restart the Game'", "Restart the Game",
                    restartButton.getText());

            // Vérifie la position du bouton
            assertEquals(320, restartButton.getLayoutX(), 5);
            assertEquals(300, restartButton.getLayoutY(), 5);
        });
    }
}
