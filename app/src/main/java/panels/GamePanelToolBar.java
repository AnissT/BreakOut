package panels;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class GamePanelToolBar extends SuperClassPanel {

    private int chances;

    public int getChances() {
        return chances;
    }

    public void setChances(int chances) {
        this.chances = chances;
    }

    private int score;

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public double WIDTH = 960;
    public double HEIGHT = 30;

    public GamePanelToolBar() {
        super(null, "toolbar");
        setPrefHeight(HEIGHT);
        setPrefWidth(WIDTH);
        score = 0;
        setLayoutX(0);
        setLayoutY(0);
        Text text = new Text("Score :" + score);
        chances = 3;
        text.setFont(new Font(20));
        Button quit = new Button("Quitter la partie");
        Button parameters = new Button("parametres");
        quit.setOnAction(event -> {
            quit.requestFocus();
            System.out.println(getStackPanel());
            getStackPanel().quit();
        });
        parameters.setOnAction(e -> {
            parameters.requestFocus();
            System.out.println("je suis dans la methode parametre");
        });
        HBox hbox = new HBox();
        hbox.getChildren().addAll(text, quit, parameters);
        hbox.setSpacing(30);
        hbox.setPrefHeight(HEIGHT);
        getChildren().add(hbox);
    }

}
