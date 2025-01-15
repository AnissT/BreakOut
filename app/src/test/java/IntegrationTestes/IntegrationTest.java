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

        Scene scene = new Scene(rootpanel, 960, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);

        // Affichage de la scène
        primaryStage.show();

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
        press(KeyCode.SPACE);
        release(KeyCode.SPACE);
        assertTrue("Le gamePanel doit être bloqué après l'appui sur la touche espace",
                rootpanel.getGamePanel().isIslocked());

        press(KeyCode.SPACE);
        release(KeyCode.SPACE);
        assertTrue("Le jeu doit être débloqué après une deuxième pression sur la touche espace",
                !rootpanel.getGamePanel().isIslocked());
    }

    public void startLevel() {
        Button start = (Button) rootpanel.getWelcomePanel().lookup("#Start_the_game");
        assertNotNull("Le bouton 'Start_the_game' doit exister", start);
        LevelIcons icones = (LevelIcons) rootpanel.getWelcomePanel().lookup("#icone1");
        clickOn(icones);
        assertTrue("la valeur choisi est fausse ", rootpanel.getWelcomePanel().getSeleceted_level() == 1);
        clickOn(start); 
}
}
