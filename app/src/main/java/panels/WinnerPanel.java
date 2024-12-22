package panels;

import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class WinnerPanel extends SuperClassPanel {

    private int score;  // Variable pour stocker le score

    public WinnerPanel() {
        // Appel du constructeur parent de SuperClassPanel avec une image et un titre
        super(new Image(WinnerPanel.class.getResourceAsStream("/graphics/WinnerImage.png")), "WinnerPanel");

        // Création du texte "You win" et attribution d'un identifiant CSS
        Text text = new Text("You win");
        text.setId("YouWin");

        // Création du texte "Score:" et attribution d'un identifiant CSS
        Text text1 = new Text("Score:");
        text1.setId("Score");

        // Création d'une animation de rotation pour le texte "You win"
        RotateTransition rotate = new RotateTransition(Duration.seconds(2), text); // animation sur le texte "You win"
        rotate.setByAngle(360); // Rotation d'un tour complet
        rotate.playFrom(Duration.seconds(1)); // L'animation commence après 1 seconde

        // Création du bouton "Next level"
        Button btn = new Button("Next level");
        btn.setId("NextLevel");

        // Création du bouton "Retour à l'accueil"
        Button returnTowelcome = new Button("Retour a l'accueil");
        returnTowelcome.setId("Retour");

        // Création d'un conteneur HBox pour disposer les boutons horizontalement
        HBox hbox = new HBox(returnTowelcome, btn);
        hbox.setSpacing(100); // Espacement entre les boutons

        // Ajout des éléments à la scène : texte "You win", texte "Score:" et HBox avec
        // les boutons
        this.getChildren().addAll(text, text1, hbox);

        // Action à effectuer lorsqu'on clique sur le bouton "Next level"
        btn.setOnAction(event -> {
            btn.requestFocus(); // Demander le focus pour le bouton
            this.getStackPanel().changeWinnerOrLoserToWelcome(); // Changer l'écran actuel pour l'écran d'accueil
        });

        // Action à effectuer lorsqu'on clique sur le bouton "Retour à l'accueil"
        returnTowelcome.setOnAction(event -> {
            returnTowelcome.requestFocus(); // Demander le focus pour le bouton
            getStackPanel().changeWinnerOrLoserToWelcome(); // Changer l'écran actuel pour l'écran d'accueil
        });

        // Positionner l'HBox des boutons dans la scène
        hbox.setLayoutX(200); // Position horizontale
        hbox.setLayoutY(300); // Position verticale

        // Positionner le texte "You win"
        text.setLayoutX(270);
        text.setLayoutY(200);

        // Positionner le texte "Score:"
        text1.setLayoutX(300);
        text1.setLayoutY(250);

    }


    // Constructeur de la classe WinnerPanel, qui prend un score en paramètre
    public WinnerPanel(int score) {
        // Appel du constructeur parent de SuperClassPanel avec une image et un titre
        super(new Image(WinnerPanel.class.getResourceAsStream("/graphics/WinnerImage.png")), "WinnerPanel");

        this.score = score;  // Initialiser le score

        // Création du texte "You win" et attribution d'un identifiant CSS
        Text text = new Text("You win");
        text.setId("YouWin");

        // Création du texte "Score:" et attribution d'un identifiant CSS
        Text text1 = new Text("Score: " + score);  // Afficher le score ici
        text1.setId("Score");

        // Création d'une animation de rotation pour le texte "You win"
        RotateTransition rotate = new RotateTransition(Duration.seconds(2), text); // animation sur le texte "You win"
        rotate.setByAngle(360); // Rotation d'un tour complet
        rotate.playFrom(Duration.seconds(1)); // L'animation commence après 1 seconde

        // Création du bouton "Next level"
        Button btn = new Button("Next level");
        btn.setId("NextLevel");

        // Création du bouton "Retour à l'accueil"
        Button returnTowelcome = new Button("Retour a l'accueil");
        returnTowelcome.setId("Retour");

        // Création d'un conteneur HBox pour disposer les boutons horizontalement
        HBox hbox = new HBox(returnTowelcome, btn);
        hbox.setSpacing(100); // Espacement entre les boutons

        // Ajout des éléments à la scène : texte "You win", texte "Score:" et HBox avec
        // les boutons
        this.getChildren().addAll(text, text1, hbox);

        // Action à effectuer lorsqu'on clique sur le bouton "Next level"
        btn.setOnAction(event -> {
            btn.requestFocus(); // Demander le focus pour le bouton
            this.getStackPanel().changeWinnerOrLoserToWelcome(); // Changer l'écran actuel pour l'écran d'accueil
        });

        // Action à effectuer lorsqu'on clique sur le bouton "Retour à l'accueil"
        returnTowelcome.setOnAction(event -> {
            returnTowelcome.requestFocus(); // Demander le focus pour le bouton
            getStackPanel().changeWinnerOrLoserToWelcome(); // Changer l'écran actuel pour l'écran d'accueil
        });

        // Positionner l'HBox des boutons dans la scène
        hbox.setLayoutX(200); // Position horizontale
        hbox.setLayoutY(300); // Position verticale

        // Positionner le texte "You win"
        text.setLayoutX(270);
        text.setLayoutY(200);

        // Positionner le texte "Score:"
        text1.setLayoutX(300);
        text1.setLayoutY(250);
    }
}

