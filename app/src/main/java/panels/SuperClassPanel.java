package panels;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

/**
 * Classe de base pour les panneaux du jeu, étendant Pane.
 * Gère l'image de fond et les événements clavier.
 * 
 * @author bettouche rayane
 */
public class SuperClassPanel extends Pane {

    protected StackPanel stackPane; // Référence au StackPane associé à ce panneau
    protected Canvas canvas; // Canvas utilisé pour dessiner des graphiques ou des images
    public GraphicsContext gc; // Contexte graphique du canvas, utilisé pour dessiner

    // Getter pour le canvas
    public Canvas getCanvas() {
        return canvas;
    }

    // Setter pour le canvas
    public void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    // Getter pour le StackPane
    public StackPanel getStackPanel() {
        return stackPane;
    }

    // Setter pour le StackPane
    public void setStackPanel(StackPanel stackPane) {
        this.stackPane = stackPane;
    }

    /**
     * Constructeur pour initialiser le panneau avec une image de fond et un
     * identifiant unique.
     * 
     * @param image L'image de fond qui apparaîtra à l'arrière-plan du panneau.
     * @param id    L'identifiant unique donné à l'élément pour lui faire référence
     *              en CSS.
     */
    public SuperClassPanel(Image image, String id) {
        try {
            // Tente d'ajouter une feuille de style CSS au panneau
            this.getStylesheets().add("/css/Panel.css");
        } catch (NullPointerException e) {
            e.printStackTrace(); // Capture les exceptions si la feuille de style n'existe pas
        }

        // Initialisation du canvas et de son contexte graphique
        this.canvas = new Canvas();
        gc = canvas.getGraphicsContext2D();

        // Ajoute le canvas au panneau
        getChildren().add(canvas);

        // Définit l'identifiant du panneau pour une référence en CSS
        this.setId(id);
    }

    /**
     * Vérifie si les touches droite ou gauche sont relâchées.
     * Cette méthode est utilisée pour détecter les événements de touches
     * directionnelles.
     * 
     * @param event L'événement clavier déclenché lors du relâchement d'une touche.
     * @return true si une touche d'intérêt est relâchée (droite ou gauche), false
     *         sinon.
     */
    public boolean Keyrealeased(KeyEvent event) {
        // Vérifie si l'événement correspond à la touche droite ou gauche
        return event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.LEFT;
    }

    /**
     * Setter pour changer l'image de fond du panneau.
     * 
     * @param background L'image de fond à définir.
     */
    public void setBackground(Image background) {
        this.background = background; // Met à jour l'image de fond
    }

    public Image getBackgroundImage() {
        return background;
    }
}
