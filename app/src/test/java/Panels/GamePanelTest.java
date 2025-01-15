package Panels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.security.PublicKey;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Sprite.Brick;
import javafx.application.Platform;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import panels.*;

public class GamePanelTest {
    GamePanel gamePanel;
    ArrayList<Brick> bricks;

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
            gamePanel = new GamePanel(1, false);
            bricks = gamePanel.getbricks();
        });
    }

    // test pour le bon remplissement et le bon positionnement dess briques
    @Test
    public void fillGridBricksTest() {
        Platform.runLater(() -> {
            assertEquals(60, bricks.size());
            assertEquals(0, bricks.get(0).getX(), 0.001);
            assertEquals(30, bricks.get(13).getY(), 0.001);
            assertEquals(640, bricks.get(11).getX(), 10);
        });

    }

    @Test

    public void testConstructorInitializesWidthAndHeight() {
        Platform.runLater(() -> {
            assertEquals(960, gamePanel.getWidth(), 5);
            assertEquals(500, gamePanel.getHeight(), 5);
        });

    }

    // methodes pour le teste du constructeur du gamePanel
    @Test
    public void Paddeltest() {
        Platform.runLater(() -> {

            assertNotEquals(null, gamePanel.getPaddle());
            assertEquals(100, gamePanel.getPaddle().getWidth(), 5);
            assertEquals(20, gamePanel.getPaddle().getHeight(), 5);
            assertEquals(450, gamePanel.getPaddle().getX(), 5);
            assertEquals(450, gamePanel.getPaddle().getY(), 5);
        });

    }

    @Test
    public void canvasTest() {
        Platform.runLater(() -> {

            assertNotEquals(null, gamePanel.getCanvas());
            assertEquals(500, gamePanel.getCanvas().getHeight(), 5);
            assertEquals(960, gamePanel.getCanvas().getWidth(), 5);
        });
    }

    @Test
    public void ballTest() {
        Platform.runLater(() -> {
            assertNotNull(gamePanel.getBall());
            assertTrue("la balle est mal positionne dans la barre d'outil", gamePanel.getBall()
                    .getX() == (gamePanel.getPaddle().getX() + gamePanel.getPaddle().getWidth()) / 2);
            assertTrue("la balle est mal positionne dans la barre d'outil",
                    gamePanel.getBall().getY() == (gamePanel.getPaddle().getY() - 20));
            assertTrue("la balle est mal dimensionnee dans le gamepanel", gamePanel.getBall().getDiameter() == 20);
            assertTrue(gamePanel.getBall().getXVelocity() == 3);
            assertTrue(gamePanel.getBall().getYVelocity() == 5);

        });
    }

}
