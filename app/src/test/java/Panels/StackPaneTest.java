package Panels;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StackPaneTest {

    private StackPane stackPane;
    private GameOver gameOver;
    private GamePanel gamePanel;
    private WelcomePanel welcomePanel;
    private WinnerPanel winnerPanel;

    @BeforeEach
    void setUp() {
        // Instancie les panneaux
        gameOver = new GameOver();
        gamePanel = new GamePanel();
        welcomePanel = new WelcomePanel();
        winnerPanel = new WinnerPanel();

        // Initialise le StackPane avec les panneaux
        stackPane = new StackPane(winnerPanel, gameOver, gamePanel, welcomePanel);
    }

    @Test
    void testInitialVisibility() {
        // Test pour vérifier l'état de visibilité initial de chaque panneau
        assertTrue(welcomePanel.isVisible(), "Le panneau d'accueil devrait être visible au départ.");
        assertFalse(gameOver.isVisible(), "Le panneau de fin de jeu ne devrait pas être visible au départ.");
        assertFalse(gamePanel.isVisible(), "Le panneau de jeu ne devrait pas être visible au départ.");
        assertFalse(winnerPanel.isVisible(), "Le panneau de victoire ne devrait pas être visible au départ.");
    }

    @Test
    void testChangeWelcomeToGame() {
        // Appelle la méthode pour changer du panneau Welcome vers le panneau Game
        stackPane.changeWelcomeTogame();

        // Vérifie que le panneau Welcome est masqué et que le panneau Game est visible
        assertFalse(welcomePanel.isVisible(), "Le panneau d'accueil devrait être masqué après le changement.");
        assertTrue(gamePanel.isVisible(), "Le panneau de jeu devrait être visible après le changement.");
    }

    @Test
    void testChangeGameToWinner() {
        // Change du panneau Game vers le panneau Winner
        stackPane.changeGameTowinner();

        // Vérifie que le panneau Game est masqué et que le panneau Winner est visible
        assertFalse(gamePanel.isVisible(), "Le panneau de jeu devrait être masqué après le changement.");
        assertTrue(winnerPanel.isVisible(), "Le panneau de victoire devrait être visible après le changement.");
    }

    @Test
    void testChangeGameToLoser() {
        // Change du panneau Game vers le panneau GameOver
        stackPane.changeGameToLoser();

        // Vérifie que le panneau Game est masqué et que le panneau GameOver est visible
        assertFalse(gamePanel.isVisible(), "Le panneau de jeu devrait être masqué après le changement.");
        assertTrue(gameOver.isVisible(), "Le panneau de fin de jeu devrait être visible après le changement.");
    }

    @Test
    void testChangeWinnerOrLoserToWelcome() {
        // Change vers le panneau Welcome depuis Winner ou GameOver
        stackPane.changeWinnerOrLoserToWelcome();

        // Vérifie que le panneau Welcome est visible et les autres sont masqués
        assertTrue(welcomePanel.isVisible(), "Le panneau d'accueil devrait être visible après le changement.");
        assertFalse(gamePanel.isVisible(), "Le panneau de jeu devrait être masqué après le changement.");
        assertFalse(gameOver.isVisible(), "Le panneau de fin de jeu devrait être masqué après le changement.");
        assertFalse(winnerPanel.isVisible(), "Le panneau de victoire devrait être masqué après le changement.");
    }
}

