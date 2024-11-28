package Sprite;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import panels.GamePanel;

import java.util.List;

@RunWith(MockitoJUnitRunner.class) // Utilisation de MockitoJUnitRunner pour l'initialisation des mocks
public class LaserTest {

    @Mock
    private GamePanel gamePanelMock;

    @Mock
    private Brick brick0;
    @Mock
    private Brick brick1;
    @Mock
    private Brick brick2;

    Brick[][] grid;


    @Before
    public void setUp() {
        // Mock du comportement du game panel
        when(gamePanelMock.getHeight()).thenReturn(600.0); // Mock de la hauteur du game panel
        // Préparation des données simulées pour les briques
        grid = new Brick[10][10];

        when(brick0.getY()).thenReturn(300.0);
        when(brick0.getX()).thenReturn(100.0);  // Simuler getX() pour brick1
        when(brick0.getWidth()).thenReturn(50.0); // Simuler getWidth() pour brick1
        when(brick0.isBroken()).thenReturn(false);
        
        // Simuler le comportement des méthodes getY(), getX(), et getWidth() pour les briques
        when(brick1.getY()).thenReturn(200.0);
        when(brick1.getX()).thenReturn(100.0);  // Simuler getX() pour brick1
        when(brick1.getWidth()).thenReturn(50.0); // Simuler getWidth() pour brick1
        when(brick1.isBroken()).thenReturn(false);

        when(brick2.getY()).thenReturn(200.0);
        when(brick2.getX()).thenReturn(150.0);  // Simuler getX() pour brick2
        when(brick2.getWidth()).thenReturn(50.0); // Simuler getWidth() pour brick2
        when(brick2.isBroken()).thenReturn(false);

        // Setup de la grille avec des briques
        for (int i = 0; i < 10; i++){
            for (int j = 0; j < 10; j++){
                grid[i][j] = brick0;
            }
        }
        grid[0][0] = brick1;
        grid[1][1] = brick2;

        when(gamePanelMock.getGridbrick()).thenReturn(grid);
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
        assertEquals("Il doit y avoir 2 briques à détruire", 2, bricksToDestroy.size());  // Vérifie qu'il y a 2 briques
        assertTrue("La brique 1 doit être marquée pour destruction", bricksToDestroy.contains(brick1));  // Vérifie que brick1 est bien marquée pour destruction
        assertTrue("La brique 2 doit être marquée pour destruction", bricksToDestroy.contains(brick2));  // Vérifie que brick2 est bien marquée pour destruction
    }
}
