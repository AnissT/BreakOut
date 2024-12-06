package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPanel extends javafx.scene.layout.StackPane {
    // Panneau de fin de jeu
    protected GameOver gameOver;
    protected int actualLevel;

    // Panneau de jeu
    protected GamePanel gamePanel;

    // Panneau d'accueil
    protected WelcomePanel welcomePanel;

    // Panneau de victoire
    protected WinnerPanel winnerPanel;

    // Constructeur qui initialise les panneaux et configure leur visibilité
    public StackPanel(WelcomePanel welcomePanel) {
        this.welcomePanel = welcomePanel;
        // Lien des panneaux avec le StackPane
        welcomePanel.setStackPanel(this);
        // Initialisation des états de visibilité
        welcomePanel.setVisible(true); // Affiche le panneau d'accueil au départ
        // Ajoute tous les panneaux au StackPane
        this.getChildren().addAll(welcomePanel);
    }

    // Change l'affichage du WelcomePanel vers le GamePanel
    public void changeWelcomeTogame() {
        actualLevel = welcomePanel.getSeleceted_level();
        if (actualLevel > 0 && actualLevel < 10) {
            System.out.println("Iam in changewelcometo game");
            System.out.println(actualLevel);
            welcomePanel.setVisible(false);
            gamePanel = new GamePanel(actualLevel);
            gamePanel.setStackPanel(this);
            gamePanel.getToolBar().setStackPanel(this);
            gamePanel.setVisible(true); // Affiche le panneau de jeu
            getChildren().add(gamePanel);

        }
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        if (winnerPanel == null) {
            winnerPanel = new WinnerPanel();
            winnerPanel.setStackPanel(this);
            getChildren().add(winnerPanel);
        }
        gamePanel = null;
        winnerPanel.setVisible(true); // Affiche le panneau de victoire

    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        if (gameOver == null) {
            gameOver = new GameOver();
            getChildren().add(gameOver);
        }
        gameOver.setStackPanel(this);
        gamePanel = null;
        gameOver.setVisible(true); // Affiche le panneau de fin de jeu
    }

    public void changeWinnerOrLoserToWelcome() {
        gameOver.setVisible(false);
        winnerPanel.setVisible(false);
        welcomePanel.setVisible(true);

    }

    public void quit() {
        actualLevel = 0;
        gamePanel = null;
        welcomePanel.setVisible(true);
        getChildren().add(welcomePanel);

    }

    public void nextLevel() {
        gamePanel = new GamePanel(actualLevel + 1);
        gamePanel.setStackPanel(this);
        gamePanel.getToolBar().setStackPanel(this);
        gamePanel.setVisible(true);

    }

    public void restart() {
        gamePanel = new GamePanel(actualLevel);
        gamePanel.setVisible(true);
        gamePanel.setStackPanel(this);
        gamePanel.getToolBar().setStackPanel(this);
        getChildren().add(gamePanel);
    }
}