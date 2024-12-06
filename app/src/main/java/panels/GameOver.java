package panels;

import javafx.util.Duration;
import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

/* Classe représentant le panneau de fin de jeu */
public class GameOver extends SuperClassPanel {

    // Constructeur de la classe GameOver
    public GameOver() {
        // Appelle le constructeur de la superclasse avec une image de fond
        super(null, "GameOver");

        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant

        // Création d'un texte indiquant "Game Over"
        Text label = new Text("Game Over");
        label.setId("GameOver"); // Attribue un identifiant au texte

        // Création d'une animation de rotation pour le texte
        RotateTransition rotate = new RotateTransition(Duration.seconds(100), label);
        rotate.setByAngle(360); // Effectue une rotation de 360 degrés
        rotate.play(); // Démarre l'animation

        // Création d'un bouton pour redémarrer le jeu
        Button btn = new Button("Restart the Game");
        Button returntowelcomButton = new Button("Retour a l'accueil");
        returntowelcomButton.setId("return");
        HBox hbox = new HBox(returntowelcomButton, btn);
        hbox.setSpacing(100);
        btn.setId("Restart"); // Attribue un identifiant au bouton
        returntowelcomButton.setOnAction(event -> {
            returntowelcomButton.requestFocus();
            System.out.println("je suis dans la transition de over a  acceuil");
            this.getStackPanel().changeWinnerOrLoserToWelcome();

        });
        btn.setOnAction(event -> {
            btn.requestFocus();
            System.out.println(this.getStackPanel());
            getStackPanel().restart();
        });

        // Positionnement du texte et du bouton
        label.setLayoutX(200);
        label.setLayoutY(220);
        hbox.setLayoutX(100);
        hbox.setLayoutY(300);

        // Ajoute le texte et le bouton au panneau
        getChildren().addAll(label, hbox);
    }
}
