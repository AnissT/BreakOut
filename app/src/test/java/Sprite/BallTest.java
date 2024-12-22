package Sprite;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BallTest {

    private Ball ball;

    @Before
    public void setUp() {
        // Initialisation d'un objet Ball pour les tests
        ball = new Ball(100, 100, 20, 5, 5, null, null); // Pas besoin de passer l'image pour ces tests
    }

    @Test
    public void testBallMove() {
        // Avant le mouvement, la balle doit être à la position (100, 100)
        assertEquals(100, ball.getX(), 0.001);
        assertEquals(100, ball.getY(), 0.001);

        // On déplace la balle
        ball.move();

        // Après le mouvement, la balle doit avoir changé de position en fonction de la vélocité
        assertEquals(105, ball.getX(), 0.001); // x = 100 + 5
        assertEquals(105, ball.getY(), 0.001); // y = 100 + 5
    }

    @Test
    public void testBallDestroy() {
        // Avant la destruction, vérifier que la balle a bien une position et une vélocité
        assertEquals(100, ball.getX(), 0.001);
        assertEquals(100, ball.getY(), 0.001);
        assertEquals(5, ball.getXVelocity(), 0.001);
        assertEquals(5, ball.getYVelocity(), 0.001);

        // Détruire la balle
        ball.destroy();

        // Vérifier que la balle est détruite (coordonnées et vitesse réinitialisées)
        assertEquals(-1, ball.getX(), 0.001);
        assertEquals(-1, ball.getY(), 0.001);
        assertEquals(0, ball.getXVelocity(), 0.001);
        assertEquals(0, ball.getYVelocity(), 0.001);
    }

    @Test
    public void testBallBounds() {
        // Vérifier que les bounds renvoient un Ellipse2D avec les bonnes dimensions
        assertNotNull(ball.getBounds());
        assertEquals(100, ball.getBounds().getX(), 0.001);
        assertEquals(100, ball.getBounds().getY(), 0.001);
        assertEquals(20, ball.getBounds().getWidth(), 0.001);
        assertEquals(20, ball.getBounds().getHeight(), 0.001);
    }

    @Test
    public void testBallSettersAndGetters() {
        // Vérifier les setters et getters pour la vélocité et le diamètre

        // Tester les setters et getters de vélocité
        ball.setXVelocity(10);
        ball.setYVelocity(10);
        assertEquals(10, ball.getXVelocity(), 0.001);
        assertEquals(10, ball.getYVelocity(), 0.001);

        // Tester les setters et getters de diamètre
        ball.setDiameter(25);
        assertEquals(25, ball.getDiameter(), 0.001);
    }
}
