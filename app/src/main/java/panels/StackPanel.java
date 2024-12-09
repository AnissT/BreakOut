package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;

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
            gamePanel = new GamePanel(actualLevel);
            transitionPanel(this.welcomePanel, gamePanel);

        }
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        winnerPanel = new WinnerPanel();
        transitionPanel(gamePanel, winnerPanel);
    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        gameOver = new GameOver();
        transitionPanel(gamePanel, gameOver);

    }

    public void changeWinnerOrLoserToWelcome() {
        welcomePanel = new WelcomePanel();
        if (winnerPanel != null)
            transitionPanel(winnerPanel, welcomePanel);
        else
            transitionPanel(gameOver, welcomePanel);

    }

    public void quit() {
        welcomePanel = new WelcomePanel();
       
        transitionPanel(gamePanel, welcomePanel);

    }

    public void nextLevel() {

        gamePanel = new GamePanel(actualLevel + 1);
        gamePanel.getToolBar().setStackPanel(this);

        transitionPanel(winnerPanel, gamePanel);
        ;

    }

    public void restart() {

        gamePanel = new GamePanel(actualLevel);
       
        transitionPanel(gameOver, gamePanel);
    }

    void transitionPanel(SuperClassPanel current, SuperClassPanel replacepane) {
        if (current == null) {
            System.out.println("le paneau courant est null" + current);
            return;
        }
        if (replacepane == null)

        {
            System.out.println("le paneau a remplacer est null");
            return;
        }
        if (getChildren().contains(current)) {
            current = null;
            getChildren().clear();
            replacepane.setStackPanel(this);
            replacepane.setVisible(true);
            getChildren().add(replacepane);
        }
    }
}