package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPanel extends javafx.scene.layout.StackPane {
    // Panneau de fin de jeu
    private GameOver gameOver;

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
        if (welcomePanel.getSeleceted_level() > 0 && welcomePanel.getSeleceted_level() < 10) {
            gamePanel = new GamePanel(welcomePanel.getSeleceted_level());
            getChildren().add(gamePanel);
            gamePanel.setStackPanel(this);
            welcomePanel.setVisible(false); // Cache le panneau d'accueil
            gamePanel.setVisible(true); // Affiche le panneau de jeu

        }
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        // Crée une transition de pause de 1 seconde avant de montrer le panneau de
        // victoire

        WinnerPanel winnerPanel = new WinnerPanel();
        winnerPanel.setStackPanel(this);
        getChildren().add(winnerPanel);

        PauseTransition pauseTransition = new PauseTransition(Duration.millis(500));
        pauseTransition.play(); // Démarre la pause
        gamePanel.setVisible(false);
        getChildren().remove(gamePanel);
        winnerPanel.setVisible(true); // Affiche le panneau de victoire
    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        gameOver = new GameOver();
        gameOver.setStackPanel(this);
        getChildren().add(gameOver);
        getChildren().remove(gamePanel);
        gamePanel.setVisible(false); // Cache le panneau de jeu
        gameOver.setVisible(true); // Affiche le panneau de fin de jeu
    }

    public void changeWinnerOrLoserToWelcome() {
        this.getChildren().clear();
        this.getScene().setRoot(new StackPanel(new WelcomePanel()));
    }

    public void quit() {
        gamePanel.setVisible(false);
        welcomePanel.setVisible(true);
        getChildren().remove(gamePanel);

    }

    public void nextLevel() {
        winnerPanel.setVisible(false);
        gamePanel = new GamePanel(gamePanel.getLevel() + 1);
        getChildren().add(gamePanel);
        gamePanel.setVisible(true);
    }

    public void restart() {
        gamePanel = new GamePanel(welcomePanel.getSeleceted_level());
        getChildren().add(gamePanel);

        getChildren().remove(gameOver);
        gamePanel.setVisible(true);
    }
}