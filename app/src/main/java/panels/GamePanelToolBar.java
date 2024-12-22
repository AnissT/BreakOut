package panels;

import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class GamePanelToolBar extends SuperClassPanel {

    // Déclaration de la variable pour stocker le nombre de chances
    private int chances;
    protected GamePanel gamePanel;

    // Getter pour le nombre de chances
    public int getChances() {
        return chances;
    }

    // Setter pour le nombre de chances
    public void setChances(int chances) {
        this.chances = chances;
    }

    // Déclaration de la variable pour stocker le score
    private int score;

    // Getter pour le score
    public int getScore() {
        return score;
    }

    // Setter pour le score
    public void setScore(int score) {
        this.score = score;
    }

    // Définition des dimensions de la barre d'outils
    public double WIDTH = 960;
    public double HEIGHT = 30;

    // Constructeur de la classe GamePanelToolBar
    public GamePanelToolBar() {
        // Appel du constructeur parent de SuperClassPanel avec un titre "toolbar"
        super(null, "toolbar");

        // Définir la taille préférée du panneau
        setPrefHeight(HEIGHT);
        setPrefWidth(WIDTH);

        // Initialisation du score à 0 et des chances à 3
        score = 0;
        chances = 3;

        // Positionner le panneau à l'angle supérieur gauche
        setLayoutX(0);
        setLayoutY(0);

        // Création d'un texte pour afficher le score
        Text text = new Text("Score :" + score);
        text.setFont(new Font(20)); // Définition de la taille de la police

        // Création d'un bouton "Quitter la partie"
        Button quit = new Button("Quitter la partie");

        // Création d'un bouton "parametres"
        Button parameters = new Button("parametres");

        // Définir l'action lorsque le bouton "Quitter la partie" est cliqué
        quit.setOnAction(event -> {
            quit.requestFocus(); // Donner le focus au bouton
            System.out.println(getStackPanel()); // Afficher l'objet StackPanel dans la console
            getStackPanel().quit(); // Appeler la méthode quit pour quitter le jeu
            gamePanel.timeline.stop();

        });

        // Définir l'action lorsque le bouton "parametres" est cliqué
        parameters.setOnAction(e -> {
            parameters.requestFocus(); // Donner le focus au bouton
            System.out.println("je suis dans la methode parametre"); // Afficher un message dans la console
        });

        // Création d'un conteneur HBox pour aligner les éléments horizontalement
        HBox hbox = new HBox();
        // Ajouter le texte (score) et les boutons dans l'HBox
        hbox.getChildren().addAll(text, quit, parameters);
        hbox.setSpacing(30); // Espacement entre les éléments dans l'HBox
        hbox.setPrefHeight(HEIGHT); // Définir la hauteur préférée de l'HBox

        // Ajouter l'HBox au panneau principal
        getChildren().add(hbox);
    }
}
