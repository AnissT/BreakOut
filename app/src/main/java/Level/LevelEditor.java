package Level;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.List;
import java.util.ArrayList;

/*
 *@author Zhang Wenxiang
 */
import Sprite.*;

public class LevelEditor extends Application{

    private static final int TILE_SIZE = 50;
    //number of tiles at width and height
    private static final int GRID_WIDTH = 10;
    private static final int GRID_HEIGHT = 10;

    public List<Brick> bricks = new ArrayList<>();


    @Override
    public void start(Stage primaryStage) throws Exception {
        
        NormalBrick brick1 = new NormalBrick(TILE_SIZE, TILE_SIZE, TILE_SIZE, TILE_SIZE);
        bricks.add(brick1);

        BorderPane root = new BorderPane();

        Canvas canvas = new Canvas(GRID_WIDTH * TILE_SIZE, GRID_HEIGHT * TILE_SIZE);
        GraphicsContext gc = canvas.getGraphicsContext2D(); 

        drawGrid(gc);
        drawBricks(gc);

        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> handleMouseClick(e, gc));

        VBox sideMenu = new VBox();
        Button saveButton = new Button("Save Level");
        saveButton.setOnAction(e -> saveLevel());

        Button loadButton = new Button("Load Level");
        loadButton.setOnAction(e -> loadLevel(gc));

        Button clearButton = new Button("Clear Level");
        clearButton.setOnAction(e -> clearLevel(gc));

        sideMenu.getChildren().addAll(saveButton, loadButton, clearButton);

        root.setCenter(canvas);
        root.setRight(sideMenu);

        root.setCenter(canvas);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);

        primaryStage.setTitle("Level Editor");
        primaryStage.show();
    }


    /*
     * Generates or destroys brick object in the clicked grid
     */
    private void handleMouseClick(MouseEvent e, GraphicsContext gc) {
        int x = (int) (e.getX() / TILE_SIZE) * TILE_SIZE;
        int y = (int) (e.getY() / TILE_SIZE) * TILE_SIZE;
    
        boolean brickExists = false;
        Brick clickedBrick = null;
    
        for (Brick brick : bricks) {
            if (brick.getX() == x && brick.getY() == y) {
                brickExists = true;
                clickedBrick = brick;
                break;
            }
        }
    
        if (brickExists) {
            bricks.remove(clickedBrick);
        } else {
            NormalBrick newBrick = new NormalBrick(x, y, TILE_SIZE, TILE_SIZE);
            bricks.add(newBrick);
        }
    
        
        drawGrid(gc);
        drawBricks(gc);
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

    /*
     * Draws all the bricks
     */
    private void drawBricks(GraphicsContext gc) {
        for (Brick brick : bricks) {
            brick.draw(gc);
        }
    }
    
    /*
     * 
     * imports a level
     */
    public void loadLevel(GraphicsContext gc) {
        //TODO: implement the function
        System.out.println("Loading level");
    }

    /*
     * saves current design of the level
     */
    public void saveLevel() {
        //TODO: implement the function\
        System.out.println("Saving Level");
    }

    /*
     * clears all bricks in current level
     */
    private void clearLevel(GraphicsContext gc) {

        bricks.clear();

        drawGrid(gc);
        drawBricks(gc);
    }

    public static void main(String[] args){
        
        launch(args);
    }
    
}
