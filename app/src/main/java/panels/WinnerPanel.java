package panels;

import javafx.animation.RotateTransition;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.util.Duration;
import javafx.scene.control.TextInputDialog;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WinnerPanel extends SuperClassPanel {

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

    private int score;  // Variable pour stocker le score

    /**
     * Constructeur du panneau WinnerPanel avec un score spécifique.
     * @param score Le score du joueur à afficher sur l'écran de victoire.
     */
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
        Button returnTowelcome = new Button("Retour à l'accueil");
        returnTowelcome.setId("NextLevel");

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

        // Ajout de la question pour savoir si l'utilisateur veut sauvegarder son score
        Text saveText = new Text("Voulez-vous sauvegarder votre score ?");
        saveText.setLayoutX(50);
        saveText.setLayoutY(400);
        saveText.setId("Save");

        // Création des boutons "Oui" et "Non"
        Button btnYes = new Button("Oui");
        btnYes.setId("NextLevel");
        btnYes.setLayoutX(450);
        btnYes.setLayoutY(380);

        Button btnNo = new Button("Non");
        btnNo.setId("NextLevel");
        btnNo.setLayoutX(700);
        btnNo.setLayoutY(380);

        // Ajout des éléments au panneau
        this.getChildren().addAll(saveText, btnYes, btnNo);

        // Action pour le bouton "Oui"
        btnYes.setOnAction(event -> {
            // Masquer les éléments "Voulez-vous sauvegarder votre score ?"
            saveText.setVisible(false);
            btnYes.setVisible(false);
            btnNo.setVisible(false);

            // Afficher une boîte de dialogue pour saisir le nom
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Sauvegarde du Score");
            dialog.setHeaderText("Veuillez entrer votre nom :");
            dialog.showAndWait().ifPresent(name -> {
                // Enregistrer le score dans le fichier texte
                saveScoreToFile(name);
            });
        });

        // Action pour le bouton "Non"
        btnNo.setOnAction(event -> {
            // Masquer tous les éléments
            saveText.setVisible(false);
            btnYes.setVisible(false);
            btnNo.setVisible(false);
        });
    }

    /**
     * Enregistre le score dans un fichier texte avec le format : Nom, Score, Niveau, Date.
     * @param name Le nom du joueur à sauvegarder avec son score.
     */
    private void saveScoreToFile(String name) {
        // Création du fichier highscore.txt et ajout des informations de score
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("highscore.txt", true))) {
            // Récupération de la date actuelle
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Enregistrement du score avec le format : Nom Score Niveau Date
            writer.write(name + "      " + score +  "      " + date);  // "1" ici représente le niveau actuel
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();  // En cas d'erreur d'écriture dans le fichier
        }
    }
}
