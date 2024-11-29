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

    protected StackPanel stackPane; // Référence au StackPane associé
    protected Canvas canvas;
    protected GraphicsContext gc;

    public Canvas getCanvas() {
        return canvas;
    }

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
     * identifiant.
     * 
     * @param image L'image du fond qui apparaîtra à l'arrière-plan.
     * @param id    L'identifiant unique donné à l'élément pour lui faire référence
     *              en CSS.
     */
    public SuperClassPanel(Image image, String id) {
        try {
            this.getStylesheets().add("/css/Panel.css"); // Ajoute la feuille de style CSS
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
        this.canvas = new Canvas();
        gc = canvas.getGraphicsContext2D();
        getChildren().add(canvas);
        this.setId(id); // Définit l'identifiant du panneau

    }

    /**
     * Vérifie si les touches droite ou gauche sont relâchées.
     * 
     * @param event L'événement clavier déclenché lors du relâchement d'une touche.
     * @return true si une touche d'intérêt est relâchée, false sinon.
     */
    public boolean Keyrealeased(KeyEvent event) {
        return event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.LEFT;
    }

}
