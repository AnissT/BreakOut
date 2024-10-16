package panels;

import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

public class SuperClassPanel extends BorderPane {
    protected Image background;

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

    }

    public void changePanel(BorderPane newPane) {
        this.getChildren().clear();
        this.setCenter(newPane);

    }

    public int Keypressed(KeyEvent event) {
        if (event.getCode() == KeyCode.RIGHT)
            return 1;
        else if (event.getCode() == KeyCode.LEFT)
            return -1;
        else if (event.getCode() == KeyCode.ENTER)
            return 2;
        return 0;
    }

    public void setBackground(Image background) {
        this.background = background;
    }
}
