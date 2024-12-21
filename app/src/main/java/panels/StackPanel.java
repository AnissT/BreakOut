package panels;

import javafx.util.Duration;
import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPanel extends javafx.scene.layout.StackPane {
    // Panneau de fin de jeu
    protected GameOver gameOver = new GameOver();
    // Niveau actuel du jeu
    protected int actualLevel;

    // Panneau d'accueil
    protected WelcomePanel welcomePanel = new WelcomePanel();
    protected GamePanel gamePanel;
    // Panneau de victoire
    protected WinnerPanel winnerPanel = new WinnerPanel();

    // Constructeur qui initialise les panneaux et configure leur visibilité
    public StackPanel() {

        welcomePanel.setStackPanel(this);
        this.getChildren().add(welcomePanel);
    }

    // Change l'affichage du WelcomePanel vers le GamePanel
    public void changeWelcomeTogame() {
        actualLevel = welcomePanel.getSeleceted_level(); // Récupère le niveau sélectionné dans le WelcomePanel
        if (actualLevel > 0 && actualLevel < 10) {
            System.out.println("je suis dans la fonction de transition de welcome to game");
            getChildren().clear();
            gamePanel = new GamePanel(actualLevel);
            gamePanel.setStackPanel(this);
            ;
            gamePanel.toolBar.setStackPanel(this);
            getChildren().add(gamePanel);
        }
    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        winnerPanel.setStackPanel(this); // Lie le panneau de victoire au StackPanel
        getChildren().clear();
        getChildren().add(winnerPanel); // Ajoute le panneau de victoire au StackPane

    }

    // Change l'affichage du GamePanel vers le GameOver
    public void changeGameToLoser() {
        gameOver.setStackPanel(this); // Lie le panneau de fin de jeu au StackPanel
        getChildren().add(gameOver); // Ajoute le panneau de fin de jeu au StackPane
        gameOver.setVisible(true); // Affiche le panneau de fin de jeu
    }

    // Affiche le WelcomePanel après une victoire ou une défaite
    public void changeWinnerOrLoserToWelcome() {
        // Masque le panneau de fin de jeu ou de victoire si présent
        getChildren().clear();
        getChildren().add(welcomePanel);// Affiche le panneau d'accueil
    }

    // Quitte le jeu et retourne au WelcomePanel
    public void quit() {
        actualLevel = 0; // Réinitialise le niveau
        getChildren().clear();
        getChildren().add(welcomePanel);// Affiche le panneau d'accueil
    }

    // Passe au niveau suivant du jeu
    public void nextLevel() {
        gamePanel = new GamePanel(actualLevel + 1); // Crée un panneau pour le niveau suivant
        gamePanel.setStackPanel(this); // Lie le panneau de jeu au StackPanel
        gamePanel.toolBar.setStackPanel(this); // Lie la barre d'outils du panneau de jeu
        getChildren().clear();
        getChildren().add(gamePanel); // Affiche le panneau du niveau suivant
    }

    // Redémarre le jeu en réinitialisant le panneau de jeu au niveau actuel
    public void restart() {
        gamePanel = new GamePanel(actualLevel); // Crée un panneau pour le niveau actuel
        gamePanel.setStackPanel(this); // Lie le panneau de jeu au StackPanel
        gamePanel.toolBar.setStackPanel(this); // Lie la barre d'outils du panneau de jeu
        // Ajoute le panneau de jeu au StackPane
        getChildren().clear();

        getChildren().add(gamePanel);
    }
}
