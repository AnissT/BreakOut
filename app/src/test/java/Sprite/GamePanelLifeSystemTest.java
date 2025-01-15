package Sprite;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import Sprite.Bonus;
import Sprite.Bonus.TYPE_BONUS;
import panels.GamePanel;
import panels.GamePanel;


public class GamePanelLifeSystemTest {

    private GamePanel gamePanel;

    @Before
    public void setup() {
        gamePanel = new GamePanel(1); // Initialise le GamePanel avec le niveau 1
    }

    @Test
    public void testInitialLives() {
        assertEquals(2, gamePanel.getLives());
    }

    @Test
    public void testLoseLifeWhenAllBallsOut() {
        for (Ball ball : gamePanel.getBalls()) {
            ball.setY(gamePanel.getHeight() + 100); // Déplace les balles en dehors de l'écran
        }
        gamePanel.checkBallOutOfBounds();
        assertEquals(1, gamePanel.getLives());
    }

    @Test
    public void testResetBallsAndPaddleAfterLosingLife() {
        for (Ball ball : gamePanel.getBalls()) {
            ball.setY(gamePanel.getHeight() + 100); // Déplace les balles en dehors de l'écran
        }
        gamePanel.checkBallOutOfBounds();
        assertFalse(gamePanel.getBalls().isEmpty());
        assertEquals(450, gamePanel.getPaddle().getX(), 0.0001);
        assertEquals(450 - gamePanel.getToolBar().HEIGHT, gamePanel.getPaddle().getY(), 0.0001);
    }

    @Test
    public void testGameOverWhenNoLivesLeft() {
        gamePanel.setLives(1); // Définit les vies à 1
        for (Ball ball : gamePanel.getBalls()) {
            ball.setY(gamePanel.getHeight() + 100); // Déplace les balles en dehors de l'écran
        }
        gamePanel.checkBallOutOfBounds();
        assertEquals(0, gamePanel.getLives());
        assertTrue(gamePanel.isLosing());
    }

    @Test
    public void testAddLifeWithOneUpBonus() {
        int initialLives = gamePanel.getLives();
        Bonus oneUpBonus = new Bonus(0, 0, 20, 20, TYPE_BONUS.ONE_UP);
        gamePanel.activateBonus(oneUpBonus); // Active le bonus
        assertEquals(initialLives + 1, gamePanel.getLives()); // Vérifie que les vies ont augmenté de 1
    }

    
}