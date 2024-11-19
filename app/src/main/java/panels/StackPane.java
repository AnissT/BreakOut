package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPane extends javafx.scene.layout.StackPane {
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
    public StackPane(WinnerPanel winnerPanel, GameOver gameOver, GamePanel gamePanel, WelcomePanel welcomePanel) {
        this.gameOver = gameOver;
        this.gamePanel = gamePanel;
        this.winnerPanel = winnerPanel;
        this.welcomePanel = welcomePanel;

        // Lien des panneaux avec le StackPane
        gameOver.setStackPane(this);
        gamePanel.setStackPane(this);
        winnerPanel.setStackPane(this);
        welcomePanel.setStackPane(this);

        // Initialisation des états de visibilité
        welcomePanel.setVisible(true); // Affiche le panneau d'accueil au départ
        gameOver.setVisible(false); // Cache le panneau de fin de jeu
        gamePanel.setVisible(false); // Cache le panneau de jeu
        winnerPanel.setVisible(false); // Cache le panneau de victoire

        // Arrête la timeline du panneau de jeu
        gamePanel.getTimeline().stop();

        // Ajoute tous les panneaux au StackPane
        this.getChildren().addAll(gameOver, welcomePanel, winnerPanel, gamePanel);
    }

    // Change l'affichage du WelcomePanel vers le GamePanel
    public void changeWelcomeTogame() {
        if (this.gamePanel == null) {
            GamePanel pane = new GamePanel();
            pane.setStackPane(this);
            gamePanel = pane;
            this.getChildren().add(gamePanel);
        }
        welcomePanel.setVisible(false); // Cache le panneau d'accueil
        gamePanel.setVisible(true); // Affiche le panneau de jeu
        gamePanel.getTimeline().play(); // Démarre la timeline du jeu
        gamePanel.requestFocus(); // Demande le focus pour le panneau de jeu
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        // Crée une transition de pause de 1 seconde avant de montrer le panneau de
        // victoire
        PauseTransition pauseTransition = new PauseTransition(Duration.millis(1000));
        pauseTransition.play(); // Démarre la pause
        gamePanel.setVisible(false);
        winnerPanel.setVisible(true); // Affiche le panneau de victoire
        winnerPanel.requestFocus(); // Demande le focus pour le panneau de victoire
    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        gamePanel.setVisible(false); // Cache le panneau de jeu
        gameOver.setVisible(true); // Affiche le panneau de fin de jeu
        gameOver.requestFocus(); // Demande le focus pour le panneau de fin de jeu
    }

    public void changeWinnerOrLoserToWelcome() {
        this.getScene().setRoot(new StackPane(new WinnerPanel(), new GameOver(), new GamePanel(), new WelcomePanel()));
    }
}