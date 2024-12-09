package panels;

import java.util.List;

import Level.LevelData;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class LevelIcons extends Icones {
    protected Text text;

    public LevelIcons( int x,int y,int width,int height, String path,int level) {
        super(x, y, height, width, path);
        this.getStyleClass().add("LevelIcons");
        this.text = new Text(level + "");
        this.text.getStyleClass().add("LevelIconText");

        this.setCenter(this.text);

    }

}
