package panels;

import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

/** @author bettouche rayane */
public class SuperClassPanel extends Pane {

    protected Image background;
    protected StackPane stackPane;

    public StackPane getStackPane() {
        return stackPane;
    }

    public void setStackPane(StackPane stackPane) {
        this.stackPane = stackPane;
    }

    /**
     * @param image l'image du fond qui vas apparaitre à l'arriere plan
     * @param id    C'est l'identifiant unique donne a l'element pour lui faire
     *              referencec en css
     */
    public SuperClassPanel(Image image, String id) {
        this.getStylesheets().add("/css/Panel.css");
        this.background = image;
        this.setId(id);
        this.setOnKeyPressed(event -> {
            int res = Keypressed(event);
            if (res == 2) {
                changePanel(new GamePanel());
            }
        });
        this.setOnKeyReleased(event -> {

        });
        this.setFocused(true);
    }

    /**
     * @param newPane C'est le nouveau paneau a afficher a la place du paneau actuel
     */
    public void changePanel(Pane newPane) {
        this.getChildren().clear();
        this.getChildren().add(newPane);

    }

    /**
     * @param event l'evenement clavier qui est declenché lorsque une touche clavier
     *              est presseé
     * @return
     */
    public int Keypressed(KeyEvent event) {
        if (event.getCode() == KeyCode.RIGHT)
            return 1;
        else if (event.getCode() == KeyCode.LEFT)
            return -1;
        else if (event.getCode() == KeyCode.ENTER)
            return 2;
        return 0;
    }

    public boolean Keyrealeased(KeyEvent event) {
        return event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.LEFT;
    }

    /**
     * @param background c'est un setter pour changer l'image du background
     */
    public void setBackground(Image background) {
        this.background = background;
    }
}
