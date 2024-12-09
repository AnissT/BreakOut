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
        // Appelle le constructeur de la superclasse avec une image de fond
        super(null, "GameOver");

        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant
        try {
            Image background = new Image(WelcomePanel.class.getResourceAsStream("/graphics/GameOverImage.jpeg"));
            setBackground(background);

        } catch (Exception e) {
            System.out.println("l'image du nackground ne peut etre charge");

        }

        // Création d'un texte indiquant "Game Over"
        Text label = new Text("Game Over");
        label.setId("GameOver"); // Attribue un identifiant au texte

        // Création d'une animation de rotation pour le texte
        RotateTransition rotate = new RotateTransition(Duration.seconds(1), label);
        rotate.setByAngle(360); // Effectue une rotation de 360 degrés
        rotate.play(); // Démarre l'animation

        // Création d'un bouton pour redémarrer le jeu
        Button btn = new Button("Restart the Game");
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
    }
}
