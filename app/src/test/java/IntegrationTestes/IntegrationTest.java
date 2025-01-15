package IntegrationTestes;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.time.Duration;

import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.testfx.framework.junit.ApplicationTest;
import org.testfx.util.WaitForAsyncUtils;

import CollisionHandler.CollisionHandler;
import Sprite.Brick;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import panels.GameOver;
import panels.Icones;
import panels.LevelIcons;
import panels.StackPanel;
import panels.WelcomePanel;
import panels.WinnerPanel;

public class IntegrationTest extends ApplicationTest {
    StackPanel rootpanel;

    @Before
    public void setup() {

    }

    @Override
    public void start(Stage primaryStage) {
        // Initialisation de rootpanel, qui est l'élément principal contenant tous les
        // panneaux
        rootpanel = new StackPanel(1);
        rootpanel.requestFocus();
        // Créez une scène et définissez-la sur primaryStage
        Scene scene = new Scene(rootpanel, 960, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);

        // Affichage de la scène
        primaryStage.show();

        // Attendez que la scène soit complètement rendue
        WaitForAsyncUtils.waitForFxEvents();
    }

    @Test
    public void testGenerate() {
        Button start = (Button) rootpanel.getWelcomePanel().lookup("#Start_the_game");
        assertNotNull("Le bouton 'Start_the_game' doit exister", start);

        clickOn(start);

        // Vérification que le jeu est lancé et qu'une nouvelle fenêtre est ouverte
        assertTrue("La partie doit être lancée après le clic sur le bouton", Stage.getWindows().size() == 2);
    }

    @Test
    public void keySpacePress() {
        startLevel();
        press(KeyCode.SPACE); // Simulez une pression de la touche espace
        release(KeyCode.SPACE); // Relâchez la touche espace
        assertTrue("Le gamePanel doit être bloqué après l'appui sur la touche espace",
                rootpanel.getGamePanel().isIslocked());

        press(KeyCode.SPACE); // Simulez une deuxième pression de la touche espace
        release(KeyCode.SPACE); // Relâchez la touche espace
        assertTrue("Le jeu doit être débloqué après une deuxième pression sur la touche espace",
                !rootpanel.getGamePanel().isIslocked());
    }

    @Test
    public void testQuit() {
        startLevel();
        Button quitButton = (Button) rootpanel.getGamePanel().getToolBar().lookup("#quit");
        assertNotNull("Le bouton 'quit' doit exister", quitButton);

        clickOn(quitButton);
        assertTrue("Après avoir quitté la partie, l'écran du jeu doit être fermé", rootpanel.getWelcomePanel() != null);
    }

    public void startLevel() {
        // Assurez-vous que le bouton de démarrage est bien présent et interactif
        Button start = (Button) rootpanel.getWelcomePanel().lookup("#Start_the_game");
        assertNotNull("Le bouton 'Start_the_game' doit exister", start);
        LevelIcons icones = (LevelIcons) rootpanel.getWelcomePanel().lookup("#icone1");
        clickOn(icones);
        assertTrue("la valeur choisi est fausse ", rootpanel.getWelcomePanel().getSeleceted_level() == 1);
        clickOn(start); // Simulez un clic sur le bouton
    }
}
