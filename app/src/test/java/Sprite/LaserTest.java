package Sprite;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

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



    @Before
    public void setUp() {
        // Utiliser notre TestGamePanel au lieu du mock
        gamePanelMock =  mock(GamePanel.class);
        gamePanelMock.setPrefHeight(400.0);
        
        brick0 = mock(Brick.class);
        brick1 = mock(Brick.class);
        brick2 = mock(Brick.class);

        // Préparation des données simulées pour les briques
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
    }

    @Test
    public void testLaserCreation() {
        Laser laser = new Laser(100, 100, 50, gamePanelMock); // Création de l'objet laser
        // Vérification que le laser est créé avec les bons paramètres
        assertNotNull("Le laser ne doit pas être nul", laser);  // Vérifie que l'objet laser n'est pas nul
        assertEquals("La position X du laser doit être 100", 100, laser.getX(), 0.001);  // Vérifie la position X du laser
        assertEquals("La position Y du laser doit être 100", 100, laser.getY(), 0.001);  // Vérifie la position Y du laser
        assertEquals("La largeur du laser doit être 50", 50, laser.getWidth(), 0.001);  // Vérifie la largeur du laser
    }

    @Test
    public void testLaserPathAndBricks() {
        Laser laser = new Laser(100, 100, 50, gamePanelMock); // Création de l'objet laser

        List<Brick> bricksInPath = laser.getBricksToDestroy();
        assertFalse("La liste des briques dans le chemin ne doit pas être vide", bricksInPath.isEmpty());  // Vérifie que la liste n'est pas vide
        assertEquals("Il doit y avoir 1 brique dans le chemin", 1, bricksInPath.size());  // Vérifie qu'il y a bien une brique
    }

    @Test
    public void testLaserDestructionAfterTime() throws InterruptedException {
        // Création d'un laser qui sera détruit après un court délai
        Laser laserWithTimeout = new Laser(100, 100, 50, gamePanelMock);

        // Vérifie que le laser n'est pas détruit immédiatement
        assertFalse("Le laser ne doit pas être détruit immédiatement", laserWithTimeout.isDestroy());

        // Laisser le laser vivre pendant 2 secondes (équivalent à timeLife en secondes)
        Thread.sleep((long) (Laser.timeLife * 1000));  // Attendre 2 secondes (simule la durée de vie du laser)

        // Après 2 secondes, le laser doit être détruit
        assertTrue("Le laser doit être détruit après timeLife", laserWithTimeout.isDestroy());
    }

    @Test
    public void testFindBricksToDestroy() {

        // Ajout des briques dans le chemin du laser
        Laser laser = new Laser(125, 100, 50, gamePanelMock); // Création de l'objet laser

        // Vérification que les briques correctes sont dans la liste des briques à détruire
        List<Brick> bricksToDestroy = laser.getBricksToDestroy();
        assertEquals("Il doit y avoir 1 briques à détruire", 1, bricksToDestroy.size());  // Vérifie qu'il y a 1 briques
        assertTrue("La brique 1 doit être marquée pour destruction", bricksToDestroy.contains(brick0));  // Vérifie que brick0 est bien marquée pour destruction
    }
}
