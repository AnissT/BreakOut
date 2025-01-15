package panels;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

// Classe représentant un panneau de type StackPane qui gère les différents états du jeu
public class StackPanel extends javafx.scene.layout.StackPane {
    // Panneau de fin de jeu
    protected GameOver gameOver = new GameOver();

    public GameOver getGameOver() {
        return gameOver;
    }

    public void setGameOver(GameOver gameOver) {
        this.gameOver = gameOver;
    }

    // Niveau actuel du jeu
    protected int actualLevel;

    public int getActualLevel() {
        return actualLevel;
    }

    public void setActualLevel(int actualLevel) {
        this.actualLevel = actualLevel;
    }

    private boolean isDuo;

    public boolean isDuo() {
        return isDuo;
    }

    // Panneau d'accueil
    protected WelcomePanel welcomePanel = new WelcomePanel();

    public WelcomePanel getWelcomePanel() {
        return welcomePanel;
    }

    public void setWelcomePanel(WelcomePanel welcomePanel) {
        this.welcomePanel = welcomePanel;
    }

    protected GamePanel gamePanel;

    public GamePanel getGamePanel() {
        return gamePanel;
    }

    public void setGamePanel(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    // Panneau de victoire
    protected WinnerPanel winnerPanel = new WinnerPanel(0);

    public WinnerPanel getWinnerPanel() {
        return winnerPanel;
    }

    public void setWinnerPanel(WinnerPanel winnerPanel) {
        this.winnerPanel = winnerPanel;
    }

    // Constructeur qui initialise les panneaux et configure leur visibilité
    public StackPanel() {

        welcomePanel.setStackPanel(this);
        this.getChildren().add(welcomePanel);
    }

    // constructeur pour les testes
    public StackPanel(int level) {
        this();
        actualLevel = level;
    }

    // Change l'affichage du WelcomePanel vers le GamePanel
    public void changeWelcomeTogame() {
        actualLevel = welcomePanel.getSeleceted_level(); // Récupère le niveau sélectionné dans le WelcomePanel
        isDuo = welcomePanel.isDuo();
        if (actualLevel > 0 && actualLevel <= 10) {
            System.out.println("je suis dans la fonction de transition de welcome to game");
            System.out.println("multi: " + isDuo);
            getChildren().clear();
            gamePanel = new GamePanel(actualLevel, isDuo);
            gamePanel.setStackPanel(this);
            gamePanel.toolBar.setStackPanel(this);
            getChildren().add(gamePanel);
        }
    }

    // Change l'affichage du WelcomePanel vers le GamePanel
    public void changeWelcomeTogame(String levelPath) {
        actualLevel = welcomePanel.getSeleceted_level(); // Récupère le niveau sélectionné dans le WelcomePanel
        System.out.println("je suis dans la fonction de transition de welcome to game");
        getChildren().clear();
        gamePanel = new GamePanel(actualLevel, isDuo);
        gamePanel.setStackPanel(this);

        gamePanel.toolBar.setStackPanel(this);
        getChildren().add(gamePanel);

    }

    // Change l'affichage du GamePanel vers le WinnerPanel
    public void changeGameTowinner() {
        int score = gamePanel.getScore(); // Récupère le score du GamePanel
        winnerPanel = new WinnerPanel(score); // Crée un WinnerPanel en passant le score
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
        try {
            gamePanel = new GamePanel(actualLevel + 1, isDuo); // Crée un panneau pour le niveau suivant
            gamePanel.setStackPanel(this); // Lie le panneau de jeu au StackPanel
            gamePanel.toolBar.setStackPanel(this); // Lie la barre d'outils du panneau de jeu
            getChildren().clear();
            getChildren().add(gamePanel); // Affiche le panneau du niveau suivant
        } catch (Exception e) {
            warn("Felicitation! Vous etes arrive au dernier niveau du jeu,vous ne pouver pas acceder a des niveaux plus superieurs");
        }
    }

    // Redémarre le jeu en réinitialisant le panneau de jeu au niveau actuel
    public void restart() {
        gamePanel = new GamePanel(actualLevel, isDuo); // Crée un panneau pour le niveau actuel
        gamePanel.setStackPanel(this); // Lie le panneau de jeu au StackPanel
        gamePanel.toolBar.setStackPanel(this); // Lie la barre d'outils du panneau de jeu
        // Ajoute le panneau de jeu au StackPane
        getChildren().clear();

        getChildren().add(gamePanel);
    }

    public static void warn(String message) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setResizable(false);
        alert.setContentText(message);

    }
}
