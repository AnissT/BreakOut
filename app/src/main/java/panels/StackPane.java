package panels;

public class StackPane extends javafx.scene.layout.StackPane {
    private GameOver gameOver;

    public GameOver getGameOver() {
        return gameOver;
    }

    public void setGameOver(GameOver gameOver) {
        this.gameOver = gameOver;
    }

    private GamePanel gamePanel;

    public GamePanel getGamePanel() {
        return gamePanel;
    }

    public void setGamePanel(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    private WelcomePanel welcomePanel;

    public WelcomePanel getWelcomePanel() {
        return welcomePanel;
    }

    public void setWelcomePanel(WelcomePanel welcomePanel) {
        this.welcomePanel = welcomePanel;
    }

    private WinnerPanel winnerPanel;

    public WinnerPanel getWinnerPanel() {
        return winnerPanel;
    }

    public void setWinnerPanel(WinnerPanel winnerPanel) {
        this.winnerPanel = winnerPanel;
    }

    public StackPane(WinnerPanel winnerPanel, GameOver gameOver, GamePanel gamePanel, WelcomePanel welcomePanel) {
        this.gameOver = gameOver;
        this.gamePanel = gamePanel;
        this.winnerPanel = winnerPanel;
        this.welcomePanel = welcomePanel;
        gameOver.setStackPane(this);
        gamePanel.setStackPane(this);
        winnerPanel.setStackPane(this);
        welcomePanel.setStackPane(this);
        welcomePanel.setVisible(true);
        gameOver.setVisible(false);
        gamePanel.setVisible(false);
        winnerPanel.setVisible(false);
        this.getChildren().addAll(gameOver, welcomePanel, winnerPanel, gamePanel);
    }

    public void changeWelcomeTogame() {
        welcomePanel.setVisible(false);
        gamePanel.setVisible(true);
        gamePanel.requestFocus();
    }

    public void changeGameTowinner() {
        gamePanel.setVisible(false);
        winnerPanel.setVisible(true);
        winnerPanel.requestFocus();
    }

    public void changeGameToLoser() {
        gamePanel.setVisible(false);
        gameOver.setVisible(true);
        gameOver.requestFocus();
    }
}