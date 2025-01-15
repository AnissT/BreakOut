package panels;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;

/**
 * La classe GamePanelToolBar crée une barre d'outils personnalisée pour le jeu.
 * Elle affiche un score à gauche et des boutons pour quitter le jeu et ouvrir
 * les paramètres à droite.
 * La barre d'outils utilise un style visuel futuriste avec des couleurs néon et
 * une police moderne.
 */
public class GamePanelToolBar extends SuperClassPanel {

    // Référence au GamePanel pour accéder au score
    protected GamePanel gamePanel;

    // Définition des dimensions de la barre d'outils
    public double WIDTH = 960;
    public double HEIGHT = 30;

    // Déclarer une variable Text pour le score
    private Text scoreText;

    // Texte pour afficher les vies
    private Text livesText;

    /**
     * Constructeur de la classe GamePanelToolBar.
     * Initialise les composants visuels de la barre d'outils, y compris le score et
     * les boutons.
     */
    public GamePanelToolBar() {
        // Appel du constructeur parent de SuperClassPanel avec un titre "toolbar"
        super(null, "toolbar");

        // Définir la taille préférée du panneau
        setPrefHeight(HEIGHT);
        setPrefWidth(WIDTH);

        // Positionner le panneau à l'angle supérieur gauche
        setLayoutX(0);
        setLayoutY(0);

        // Appliquer un fond sombre et un effet de dégradé futuriste
        setStyle(
                "-fx-background-color: #1a1a1a; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,255,255,0.7), 10, 0, 0, 0);");

        // Initialisation du texte pour afficher le score avec une police futuriste et
        // une couleur néon
        scoreText = new Text("Score : 0000");
        scoreText.setFont(Font.font("Audiowide", 20)); // Police futuriste Audiowide
        scoreText.setFill(Color.LIME); // Couleur du texte en vert néon
        scoreText.setStyle("-fx-min-width: 100px;"); // Fixer une largeur minimale pour éviter le redimensionnement

        // Initialisation du texte pour afficher les vies
        livesText = new Text("Vies : 2");
        livesText.setFont(Font.font("Audiowide", 20));
        livesText.setFill(Color.CYAN); // Couleur différente pour les vies
        livesText.setStyle("-fx-min-width: 100px;");

        // Création d'un bouton "Quitter la partie"
        Button quit = new Button("Quitter la partie");
        quit.setId("quit");
        quit.setStyle("-fx-background-color: #ff0000; -fx-text-fill: white; -fx-font-size: 14px;");
        quit.setOnAction(event -> {
            quit.requestFocus(); // Donner le focus au bouton
            System.out.println(getStackPanel()); // Afficher l'objet StackPanel dans la console
            getStackPanel().quit(); // Appeler la méthode quit pour quitter le jeu
            gamePanel.timeline.stop();
        });

        // Création d'un bouton "parametres"
        Button parameters = new Button("Paramètres");
        parameters.setStyle("-fx-background-color: #00bfff; -fx-text-fill: white; -fx-font-size: 14px;");
        parameters.setOnAction(e -> {
            parameters.requestFocus(); // Donner le focus au bouton
            System.out.println("Je suis dans la méthode paramètres");
        });

        // Création d'un conteneur HBox pour aligner les éléments horizontalement
        HBox hbox = new HBox();
        hbox.getChildren().addAll(scoreText, livesText, quit, parameters);
        hbox.setSpacing(30);
        hbox.setPrefHeight(HEIGHT);

        getChildren().add(hbox);
    }

    /**
     * Met à jour le texte du score affiché dans la barre d'outils.
     * 
     * @param score Le score actuel du jeu à afficher
     */
    public void updateScoreDisplay(int score) {
        scoreText.setText("Score : " + score);
    }

    /**
     * Met à jour l'affichage des vies dans la barre d'outils.
     * 
     * @param lives Le nombre de vies restantes à afficher.
     */
    public void updateLivesDisplay(int lives) {
        livesText.setText("Vies : " + lives);
    }
}
