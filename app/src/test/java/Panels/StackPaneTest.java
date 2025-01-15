package Panels;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import javafx.application.Platform;
import panels.*;

public class StackPaneTest {

    private StackPanel stackPane;
    private GameOver gameOver;
    private GamePanel gamePanel;
    private WelcomePanel welcomePanel;
    private WinnerPanel winnerPanel;
    private int actualLevel;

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
        // Instancie les panneaux
        Platform.runLater(() -> {
            actualLevel = 1;

            gameOver = new GameOver();
            gamePanel = new GamePanel(actualLevel, false);
            welcomePanel = new WelcomePanel();
            winnerPanel = new WinnerPanel();

            // Initialise le StackPane avec les panneaux
            stackPane = new StackPanel();
            stackPane.setActualLevel(actualLevel);
            stackPane.setWelcomePanel(welcomePanel);
            stackPane.setGameOver(gameOver);
            stackPane.setGamePanel(gamePanel);
            stackPane.setWinnerPanel(winnerPanel);
        });

    }

    @Test
    public void testInitialVisibility() {
        Platform.runLater(() -> {
            // Test pour vérifier l'état de visibilité initial de chaque panneau
            assertTrue("Le panneau d'accueil devrait être visible au départ.", welcomePanel.isVisible());
            assertTrue("le stackpane doit contenir un welcome panel a l initialisation du jeu",
                    stackPane.getChildren().contains(welcomePanel));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

        });

    }

    @Test
    public void testChangeWelcomeToGame() {
        Platform.runLater(() -> {
            // Appelle la méthode pour changer du panneau Welcome vers le panneau Game
            stackPane.changeWelcomeTogame();
            assertTrue("Le panneau du jeu  devrait être visible au départ.", gamePanel.isVisible());
            assertNotNull("le gamepanel ne devrait pas etre null apres la transition",
                    stackPane.getChildren().contains(gamePanel));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

        });

    }

    @Test
    public void testChangeGameToWinner() {
        Platform.runLater(() -> {
            // Change du panneau Game vers le panneau Winner
            stackPane.changeGameTowinner();

            // Vérifie que le panneau Game est masqué et que le panneau Winner est visible
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

            assertTrue(stackPane.getChildren().contains(winnerPanel));
            assertTrue("le winner panel doit etre visible", stackPane.getChildren().contains(winnerPanel));
        });

    }

    @Test
    public void testChangeGameToLoser() {
        Platform.runLater(() -> {
            // Change du panneau Game vers le panneau GameOver
            stackPane.changeGameToLoser();

            // Vérifie que le panneau Game est masqué et que le panneau GameOver est visible
            assertTrue("le paneau gameover doit etre dans le stackpane apres la transition ",
                    stackPane.getChildren().contains(gameOver));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);
        });

    }

    @Test
    public void testChangeWinnerOrLoserToWelcome() {
        Platform.runLater(() -> {
            // Change vers le panneau Welcome depuis Winner ou GameOver
            stackPane.changeWinnerOrLoserToWelcome();
            assertTrue("le paneau gameover doit etre dans le stackpane apres la transition ",
                    stackPane.getChildren().contains(gameOver));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

        });

    }

    @Test
    public void testQuit() {
        Platform.runLater(() -> {
            // Change vers le panneau Welcome depuis Winner ou GameOver
            stackPane.quit();
            assertTrue("le paneau welcome doit etre dans le stackpane apres la transition ",
                    stackPane.getChildren().contains(welcomePanel));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

        });

    }

    @Test
    public void testNextLevel() {
        Platform.runLater(() -> {
            // Change vers le panneau Welcome depuis Winner ou GameOver
            int y = stackPane.getActualLevel();
            stackPane.nextLevel();
            assertTrue("la valeur du level doit etre incrementer lors du passage au niveau superieur",
                    stackPane.getActualLevel() == y + 1);

            assertTrue("le paneau gamepanel doit etre dans le stackpane apres la transition ",
                    stackPane.getChildren().contains(gamePanel));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);

        });

    }

    @Test
    public void testRestart() {
        Platform.runLater(() -> {
            int y = stackPane.getActualLevel();
            // Change vers le panneau Welcome depuis Winner ou GameOver
            stackPane.quit();
            assertTrue("la valeur du level doit etre incrementer lors du passage au niveau superieur",
                    stackPane.getActualLevel() == y + 1);

            assertTrue("le paneau gamepanel doit etre dans le stackpane apres la transition ",
                    stackPane.getChildren().contains(gamePanel));
            assertTrue("le satckpane doit contenir un seul enfant ", stackPane.getChildren().size() == 1);
        });

    }

}
