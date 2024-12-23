package panels;

import Level.LevelData;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class LevelIcons extends Icones {
    // Déclaration de la variable pour le texte affichant le niveau
    protected Text text;

    // Constructeur de la classe LevelIcons
    public LevelIcons(int x, int y, int width, int height, String path, int level) {
        // Appel du constructeur de la classe parente Icones pour initialiser l'image et
        // la position
        super(x, y, height, width, path);

        // Ajout d'une classe CSS spécifique pour personnaliser l'icône de niveau
        this.getStyleClass().add("LevelIcons");

        // Création du texte affichant le niveau
        this.text = new Text(level + "");
        // Ajout d'une classe CSS pour personnaliser le texte du niveau
        this.text.getStyleClass().add("LevelIconText");

        // Remplacement du contenu central du BorderPane (icône) par le texte du niveau
        this.setCenter(this.text);
    }
}
