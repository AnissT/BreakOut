package Panels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Sprite.Brick;
import javafx.application.Platform;
import panels.*;

public class GamePanelTest {
    Gamepanel gamePanel;
    Brick[][] gridBricks;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setUp() {
        Platform.runLater(() -> {
            gamePanel = new Gamepanel();
            gridBricks = gamePanel.fillGridBricks();
        });
    }

    // test pour le bon remplissement et le bon positionnement dess briques
    @Test
    public void fillGridBricksTest() {
        Platform.runLater(() -> {
            assertEquals(5, gridBricks.length);
            assertEquals(12, gridBricks[0].length);
            assertEquals(0, gridBricks[0][0].getX(), 0.001);
            assertEquals(30, gridBricks[1][0].getY(), 0.001);
            assertEquals(880, gridBricks[0][11].getX(), 10);
            assertEquals(150, gridBricks[4][0].getY(), 10);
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
            assertEquals(1000, gamePanel.getCanvas().getWidth(), 5);
        });

    }

}
