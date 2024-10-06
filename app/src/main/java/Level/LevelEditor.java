package Level;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/*
 *@author Zhang Wenxiang
 */

public class LevelEditor extends Application{

    private static final int TILE_SIZE = 50;
    //number of tiles at width and height
    private static final int GRID_WIDTH = 25;
    private static final int GRID_HEIGHT = 25;


    @Override
    public void start(Stage primaryStage) throws Exception {
        
        BorderPane root = new BorderPane();

        Canvas canvas = new Canvas(GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE);
        GraphicsContext gc = canvas.getGraphicsContext2D(); 

        drawGrid(gc);

        root.setCenter(canvas);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);

        primaryStage.setTitle("Level Editor");
        primaryStage.show();
    }

    /*
     * Draws the grid in the editor
     */
    private void drawGrid(GraphicsContext gc) {

        gc.clearRect(0, 0, GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);

        for (int i = 0; i <= GRID_WIDTH; i++) {
            gc.strokeLine(i * TILE_SIZE, 0, i * TILE_SIZE, GRID_HEIGHT * TILE_SIZE);
        }
        for (int i = 0; i <= GRID_HEIGHT; i++) {
            gc.strokeLine(0, i * TILE_SIZE, GRID_WIDTH * TILE_SIZE, i * TILE_SIZE);
        }

    }

    public static void main(String[] args){
        launch(args);
    }
    
}
