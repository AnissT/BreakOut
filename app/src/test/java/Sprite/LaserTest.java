package Sprite;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import javafx.application.Platform;
import panels.GamePanel;

import java.util.ArrayList;
import java.util.List;

public class LaserTest {

    @Mock
    private GamePanel gamePanelMock;

    @Mock
    private Brick brick0;
    @Mock
    private Brick brick1;
    @Mock
    private Brick brick2;

    ArrayList<Brick> grid;

    @BeforeClass
    public static void initToolkit() {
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
            gamePanelMock = mock(GamePanel.class);
            gamePanelMock.setPrefHeight(400.0);
            
            brick0 = mock(Brick.class);
            brick1 = mock(Brick.class);
            brick2 = mock(Brick.class);

            grid = new ArrayList<>();

            when(brick0.getY()).thenReturn(300.0);
            when(brick0.getX()).thenReturn(100.0);
            when(brick0.getWidth()).thenReturn(80.0);
            when(brick0.isBroken()).thenReturn(false);
            
            when(brick1.getY()).thenReturn(200.0);
            when(brick1.getX()).thenReturn(100.0);
            when(brick1.getWidth()).thenReturn(80.0);
            when(brick1.isBroken()).thenReturn(false);

            when(brick2.getY()).thenReturn(200.0);
            when(brick2.getX()).thenReturn(150.0);
            when(brick2.getWidth()).thenReturn(80.0);
            when(brick2.isBroken()).thenReturn(false);

            grid.add(brick0);
            grid.add(brick1);
            grid.add(brick2);

            when(gamePanelMock.getbricks()).thenReturn(grid);
        });
    }

    @Test
    public void testLaserCreation() {
        Platform.runLater(() -> {
            Laser laser = new Laser(null, 100, 100, 50, gamePanelMock);
            assertNotNull("Le laser ne doit pas être nul", laser);
            assertEquals("La position X du laser doit être 100", 100, laser.getX(), 0.001);
            assertEquals("La position Y du laser doit être 100", 100, laser.getY(), 0.001);
            assertEquals("La largeur du laser doit être 50", 50, laser.getWidth(), 0.001);
        });
    }

    @Test
    public void testLaserPathAndBricks() {
        Platform.runLater(() -> {
            Laser laser = new Laser(null, 100, 100, 50, gamePanelMock);
            List<Brick> bricksInPath = laser.getBricksToDestroy();
            assertFalse("La liste des briques dans le chemin ne doit pas être vide", bricksInPath.isEmpty());
            assertEquals("Il doit y avoir 1 brique dans le chemin", 1, bricksInPath.size());
        });
    }

    @Test
    public void testFindBricksToDestroy() {
        Platform.runLater(() -> {
            Laser laser = new Laser(null, 125, 100, 50, gamePanelMock);
            List<Brick> bricksToDestroy = laser.getBricksToDestroy();
            assertEquals("Il doit y avoir 1 briques à détruire", 1, bricksToDestroy.size());
            assertTrue("La brique 1 doit être marquée pour destruction", bricksToDestroy.contains(brick0));
        });
    }
}
