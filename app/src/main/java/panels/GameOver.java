package panels;

import javafx.util.Duration;
import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.text.Text;

/* Classe représentant le panneau de fin de jeu */
public class GameOver extends SuperClassPanel {

    // Constructeur de la classe GameOver
    public GameOver() {
        // Appelle le constructeur de la superclasse avec une image de fond (null ici car pas d'image définie)
        super(null, "GameOver");

<<<<<<< HEAD
        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant
        try {
            Image background = new Image(WelcomePanel.class.getResourceAsStream("/graphics/GameOverImage.jpeg"));
            setBackground(background);

        } catch (Exception e) {
            System.out.println("l'image du nackground ne peut etre charge");

        }

        // Création d'un texte indiquant "Game Over"
=======
        // Création d'un texte pour afficher "Game Over"
>>>>>>> c57245f561b346052b4e5604a46cfd0a05fc5b0b
        Text label = new Text("Game Over");
        label.setId("GameOver"); // Attribue un identifiant au texte pour l'utilisation dans les fichiers CSS

        // Création d'une animation de rotation pour le texte
        RotateTransition rotate = new RotateTransition(Duration.seconds(1), label);
        rotate.setByAngle(360); // Effectue une rotation de 360 degrés
        rotate.play(); // Démarre l'animation de rotation sur le texte "Game Over"

        // Création d'un bouton pour redémarrer le jeu
        Button btn = new Button("Restart the Game");
<<<<<<< HEAD
        btn.setId("Restart"); // Attribue un identifiant au bouton
        btn.setDefaultButton(true);
        btn.setOnAction(event -> {
            this.getStackPanel().changeWinnerOrLoserToWelcome();
            ;
        });
        // Positionnement du texte et du bouton
        label.setLayoutX(200);
        label.setLayoutY(220);
        btn.setLayoutX(320);
        btn.setLayoutY(300);

        // Ajoute le texte et le bouton au panneau
        this.getChildren().addAll(label, btn);
=======
        // Création d'un bouton pour revenir à l'accueil
        Button returntowelcomButton = new Button("Retour a l'accueil");
        returntowelcomButton.setId("return"); // Attribue un identifiant au bouton "Retour à l'accueil"

        // Création d'un conteneur HBox pour disposer les boutons horizontalement
        HBox hbox = new HBox(returntowelcomButton, btn);
        hbox.setSpacing(100); // Espacement de 100 pixels entre les boutons

        // Attribuer un identifiant CSS au bouton de redémarrage
        btn.setId("Restart");

        // Action à effectuer lorsqu'on clique sur le bouton "Retour à l'accueil"
        returntowelcomButton.setOnAction(event -> {
            returntowelcomButton.requestFocus(); // Met le focus sur le bouton "Retour à l'accueil"
            // Appelle la méthode changeWinnerOrLoserToWelcome() pour revenir à l'écran d'accueil
            this.getStackPanel().changeWinnerOrLoserToWelcome();
        });

        // Action à effectuer lorsqu'on clique sur le bouton "Restart the Game"
        btn.setOnAction(event -> {
            btn.requestFocus(); // Met le focus sur le bouton de redémarrage
            System.out.println(this.getStackPanel()); // Affiche l'objet StackPanel dans la console pour débogage
            // Appelle la méthode restart() pour redémarrer le jeu
            getStackPanel().restart();
        });

        // Positionnement du texte et des boutons dans la scène
        label.setLayoutX(200); // Position horizontale du texte "Game Over"
        label.setLayoutY(220); // Position verticale du texte "Game Over"
        hbox.setLayoutX(100); // Position horizontale de l'HBox contenant les boutons
        hbox.setLayoutY(300); // Position verticale de l'HBox contenant les boutons

        // Ajoute le texte "Game Over" et l'HBox des boutons au panneau
        getChildren().addAll(label, hbox);
>>>>>>> c57245f561b346052b4e5604a46cfd0a05fc5b0b
    }
}
