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

    protected String image_Path;
    protected boolean is_clicked;

    public Icones(int x, int y, int height, int width, String image_Path) {
        this.image_Path = image_Path;
        try {
            Image image = new Image(Icones.class.getResourceAsStream(image_Path));
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(height);
            imageView.setFitWidth(width);
            this.setCenter(imageView);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.getStyleClass().add("Icones");
        setPrefHeight(height);
        setPrefWidth(width);
        setLayoutX(x);
        setLayoutY(y);
        DropShadow dropShadow = new DropShadow(1, 3, 3, Color.GRAY);
        setEffect(dropShadow);

        Glow glow = new Glow(0);
        setOnMouseClicked(e -> {
            glow.setLevel(0.2);
            this.setEffect(glow);
        

        });
    }

}
