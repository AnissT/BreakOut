package Panels;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Sprite.Brick;
import javafx.application.Platform;
import panels.*;

public class GamePanelTest {
    GamePanel GamePanel;
    ArrayList<Brick> bricks;

    @BeforeClass
    public static void inittoolKit() {
        Platform.startup(() -> {
        });
    }

    @Before
    public void setUp() {
        Platform.runLater(() -> {
            GamePanel = new GamePanel(1);
            bricks = GamePanel.getBricks();

        });
    }

    // test pour le bon remplissement et le bon positionnement dess briques
    @Test
    public void fillGridBricksTest() {
        Platform.runLater(() -> {

            assertEquals(60, bricks.size());
            assertEquals(0, bricks.get(0).getX(), 0.001);
            assertEquals(30, bricks.get(0).getY(), 0.001);
            assertEquals(880, bricks.get(11).getX(), 0.001);
            assertEquals(150, bricks.get(12).getY(), 10);
        });

    }

    @Test

    public void testConstructorInitializesWidthAndHeight() {
        Platform.runLater(() -> {

            assertEquals(960, GamePanel.getWidth(), 5);
            assertEquals(500, GamePanel.getHeight(), 5);
        });

    }

    // methodes pour le teste du constructeur du GamePanel
    @Test
    public void Paddeltest() {
        Platform.runLater(() -> {

            assertNotEquals(null, GamePanel.getPaddle());
            assertEquals(100, GamePanel.getPaddle().getWidth(), 5);
            assertEquals(20, GamePanel.getPaddle().getHeight(), 5);
            assertEquals(450, GamePanel.getPaddle().getX(), 5);
            assertEquals(450, GamePanel.getPaddle().getY(), 5);
        });

    }

    @Test
    public void canvasTest() {
        Platform.runLater(() -> {

            assertNotEquals(null, GamePanel.getCanvas());
            assertEquals(500, GamePanel.getCanvas().getHeight(), 5);
            assertEquals(1000, GamePanel.getCanvas().getWidth(), 5);
        });

    }

}
