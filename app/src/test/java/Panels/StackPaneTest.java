package Panels;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;
import panels.*;

public class StackPaneTest {

    private StackPanel stackPane;
    private GameOver gameOver;
    private Gamepanel gamePanel;
    private WelcomePanel welcomePanel;
    private WinnerPanel winnerPanel;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    
    }

    @Before
    public void setUp() throws Exception {
        // Instancie les panneaux
        Platform.runLater(() -> {
            gameOver = new GameOver();
            gamePanel = new Gamepanel();
            welcomePanel = new WelcomePanel();
            winnerPanel = new WinnerPanel();
            // Initialise le StackPane avec les panneaux
            stackPane = new StackPanel(winnerPanel, gameOver, gamePanel, welcomePanel);
        });
        waiting();
    }

    @Test
    public void testInitialVisibility() throws Exception {
        Platform.runLater(() -> {
            // Test pour vérifier l'état de visibilité initial de chaque panneau
            assertTrue("Le panneau d'accueil devrait être visible au départ.", welcomePanel.isVisible());
            assertFalse("Le panneau de fin de jeu ne devrait pas être visible au départ.", gameOver.isVisible());
            assertFalse("Le panneau de jeu ne devrait pas être visible au départ.", gamePanel.isVisible());
            assertFalse("Le panneau de victoire ne devrait pas être visible au départ.", winnerPanel.isVisible());
        });
        waiting();

    }

    @Test
    public void testChangeWelcomeToGame() throws Exception {
        Platform.runLater(() -> {
            // Appelle la méthode pour changer du panneau Welcome vers le panneau Game
            stackPane.changeWelcomeTogame();

            // Vérifie que le panneau Welcome est masqué et que le panneau Game est visible
            assertFalse("Le panneau d'accueil devrait être masqué après le changement.", welcomePanel.isVisible());
            assertTrue("Le panneau de jeu devrait être visible après le changement.", gamePanel.isVisible());
        });
        waiting();
    }

    @Test
    public void testChangeGameToWinner() throws Exception {
        Platform.runLater(() -> {
            // Change du panneau Game vers le panneau Winner
            stackPane.changeGameTowinner();

            // Vérifie que le panneau Game est masqué et que le panneau Winner est visible
            assertFalse("Le panneau de jeu devrait être masqué après le changement.", gamePanel.isVisible());
            assertTrue("Le panneau de victoire devrait être visible après le changement.", winnerPanel.isVisible());
        });
        waiting();

    }

    @Test
    public void testChangeGameToLoser() throws Exception {
        Platform.runLater(() -> {
            // Change du panneau Game vers le panneau GameOver
            stackPane.changeGameToLoser();

            // Vérifie que le panneau Game est masqué et que le panneau GameOver est visible
            assertFalse("Le panneau de jeu devrait être masqué après le changement.", gamePanel.isVisible());
            assertTrue("Le panneau de fin de jeu devrait être visible après le changement.", gameOver.isVisible());
        });
        waiting();
    }

    @Test
    public void testChangeWinnerOrLoserToWelcome() throws Exception {
        Platform.runLater(() -> {
            // Change vers le panneau Welcome depuis Winner ou GameOver
            stackPane.changeWinnerOrLoserToWelcome();

            // Vérifie que le panneau Welcome est visible et les autres sont masqués
            assertTrue("Le panneau d'accueil devrait être visible après le changement.", welcomePanel.isVisible());
            assertFalse("Le panneau de jeu devrait être masqué après le changement.", gamePanel.isVisible());
            assertFalse("Le panneau de fin de jeu devrait être masqué après le changement.", gameOver.isVisible());
            assertFalse("Le panneau de victoire devrait être masqué après le changement.", winnerPanel.isVisible());
        });
        waiting();

    }

    public void waiting() throws InterruptedException {
        Thread.sleep(100);
    }
}
