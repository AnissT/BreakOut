package panels;

import javafx.animation.ScaleTransition;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class Icones extends BorderPane {

    // Déclaration des variables pour le chemin de l'image et l'état de clic
    protected String image_Path;
    protected boolean is_clicked;

    // Constructeur de la classe Icones
    public Icones(int x, int y, int height, int width, String image_Path) {
        this.image_Path = image_Path;

        try {
            // Chargement de l'image à partir du chemin donné
            Image image = new Image(Icones.class.getResourceAsStream(image_Path));
            ImageView imageView = new ImageView(image); // Crée un ImageView pour afficher l'image
            imageView.setFitHeight(height); // Définit la hauteur de l'image
            imageView.setFitWidth(width);   // Définit la largeur de l'image

            // Ajoute l'ImageView au centre du BorderPane
            this.setCenter(imageView);
        } catch (Exception e) {
            // Gestion des exceptions en cas de problème lors du chargement de l'image
            e.printStackTrace();
        }

        // Ajout de la classe CSS "Icones" pour appliquer un style dans le fichier CSS
        this.getStyleClass().add("Icones");

        // Définir les dimensions du BorderPane
        setPrefHeight(height);
        setPrefWidth(width);

        // Positionnement de l'icône dans la scène à des coordonnées spécifiques
        setLayoutX(x);
        setLayoutY(y);

        // Application d'un effet DropShadow pour un léger ombrage autour de l'icône
        DropShadow dropShadow = new DropShadow(1, 3, 3, Color.GRAY);
        setEffect(dropShadow);

        // Création d'un effet Glow (lueur) pour l'icône
        Glow glow = new Glow(0); // Initialement, la lueur est désactivée (niveau 0)

        // Ajout d'un gestionnaire d'événements pour le clic sur l'icône
        setOnMouseClicked(e -> {
            glow.setLevel(0.2); // Augmenter la lueur à 0.2 lorsqu'on clique sur l'icône
            this.setEffect(glow); // Appliquer l'effet de lueur sur l'icône
        });
    }
}
