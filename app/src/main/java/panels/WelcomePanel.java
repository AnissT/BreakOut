package panels;

import javafx.scene.control.Button;
import javafx.scene.image.Image;

/**
 * Classe représentant le panneau d'accueil du jeu.
 * Affiche une image de bienvenue et un bouton pour démarrer le jeu.
 */
public class WelcomePanel extends SuperClassPanel {

    // Constructeur du panneau d'accueil
    public WelcomePanel() {
        super(null, "Welcome");
        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant
        try {
            Image background = new Image(WelcomePanel.class.getResourceAsStream("/graphics/WelcomeImage.jpeg"));
            setBackground(background);

        } catch (Exception e) {
            System.out.println("l'image du nackground ne peut etre charge");

        }

        // Création d'un bouton pour démarrer le jeu
        Button btn = new Button("Start the game");
        btn.setId("Start_the_game"); // Identifiant CSS pour le bouton
        btn.setLayoutX(400); // Position X du bouton
        btn.setLayoutY(250); // Position Y du bouton
        btn.setDefaultButton(true); // Définit ce bouton comme le bouton par défaut

        // Action à réaliser lorsque le bouton est cliqué
        btn.setOnAction(event -> {
            this.getStackPane().changeWelcomeTogame(); // Change le panneau d'accueil pour le panneau de jeu
        });

        // Ajoute le bouton au panneau
        this.getChildren().add(btn);
    }
}
