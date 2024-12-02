package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPanel extends javafx.scene.layout.StackPane {
    // Panneau de fin de jeu
    private GameOver gameOver;
    private int actualLevel;

    public GameOver getGameOver() {
        return gameOver;
    }

    public void setGameOver(GameOver gameOver) {
        this.gameOver = gameOver;
    }

    // Panneau de jeu
    private GamePanel gamePanel;

    public GamePanel getGamePanel() {
        return gamePanel;
    }

    public void setGamePanel(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    // Panneau d'accueil
    private WelcomePanel welcomePanel;

    public WelcomePanel getWelcomePanel() {
        return welcomePanel;
    }

    public void setWelcomePanel(WelcomePanel welcomePanel) {
        this.welcomePanel = welcomePanel;
    }

    // Panneau de victoire
    private WinnerPanel winnerPanel;

    public WinnerPanel getWinnerPanel() {
        return winnerPanel;
    }

    public void setWinnerPanel(WinnerPanel winnerPanel) {
        this.winnerPanel = winnerPanel;
    }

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
            System.out.println(actualLevel);
            gamePanel = new GamePanel(actualLevel);
            getChildren().clear();
            getChildren().add(gamePanel);
            gamePanel.setStackPanel(this);
            gamePanel.getToolBar().setStackPanel(this);
            gamePanel.setVisible(true); // Affiche le panneau de jeu

        }
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        // Crée une transition de pause de 1 seconde avant de montrer le panneau de
        // victoire
        WinnerPanel winnerPanel = new WinnerPanel();
        winnerPanel.setStackPanel(this);
        getChildren().clear();
        getChildren().add(winnerPanel);
        winnerPanel.setVisible(true); // Affiche le panneau de victoire
    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        gameOver = new GameOver();
        gameOver.setStackPanel(this);
        getChildren().clear();
        getChildren().add(gameOver);
        gameOver.setVisible(true); // Affiche le panneau de fin de jeu
    }

    public void changeWinnerOrLoserToWelcome() {
        this.getChildren().clear();
        welcomePanel = new WelcomePanel();
        welcomePanel.setVisible(true);
        getChildren().add(welcomePanel);

    }

    public void quit() {
        actualLevel = 0;
        getChildren().clear();
        welcomePanel = new WelcomePanel();

        welcomePanel.setStackPanel(this);

        welcomePanel.setVisible(true);
        getChildren().add(welcomePanel);

    }

    public void nextLevel() {
        gamePanel = new GamePanel(actualLevel + 1);
        gamePanel.setStackPanel(this);
        gamePanel.getToolBar().setStackPanel(this);
        gamePanel.setVisible(true);
        getChildren().add(gamePanel);

    }

    public void restart() {
        gamePanel = new GamePanel(actualLevel);
        getChildren().clear();
        gamePanel.setVisible(true);
        gamePanel.setStackPanel(this);
        gamePanel.getToolBar().setStackPanel(this);
        getChildren().add(gamePanel);
    }
}