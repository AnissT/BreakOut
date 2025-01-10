package Level;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.util.List;
import java.io.File;
import java.util.ArrayList;

import Sprite.*;

/**
 * @author Zhang Wenxiang
 */

public class LevelEditor extends Application {

    private static final int TILE_WIDTH = 80;
    private static final int TILE_HEIGHT = 30;
    // number of tiles at width and height
    private static final int GRID_WIDTH = 12;
    private static final int GRID_HEIGHT = 20;

    public List<Brick> bricks = new ArrayList<>();

    private LevelData levelData = new LevelData(bricks);

    // current selected brick type, normal brick by default
    private String selectedBrickType = "NormalBrick";

    // allows users to give a name to the level files
    // allows users to search a level from the level files
    TextField fileNameInput;
    FileChooser fileChooser;

    @Override
    public void start(Stage primaryStage) throws Exception {

        /*
         * Set ups
         */
        BorderPane root = new BorderPane();

        Canvas canvas = new Canvas(GRID_WIDTH * TILE_WIDTH, GRID_HEIGHT * TILE_HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        drawGrid(gc);
        drawBricks(gc);

        canvas.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> handleMouseClick(e, gc));

        /*
         * creares a brick type selector
         */
        ComboBox<String> brickTypeSelector = new ComboBox<>();
        brickTypeSelector.getItems().addAll("NormalBrick", "StrongBrick", "PowerUpBrick");
        brickTypeSelector.setValue("NormalBrick"); // default choice
        brickTypeSelector.setOnAction(e -> selectedBrickType = brickTypeSelector.getValue());

        /*
         * creates a sideMenu
         */
        VBox sideMenu = new VBox();

        /*
         * components in the frame
         */

        fileChooser = new FileChooser();
        fileChooser.setTitle("Open Level File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"));
        fileChooser.setInitialDirectory(new File(LevelData.LEVEL_PATH));

        fileNameInput = new TextField();
        fileNameInput.setPromptText("Enter file name...");

        Button saveButton = new Button("Save Level");
        saveButton.setOnAction(e -> saveLevel());

        Button loadButton = new Button("Load Level");
        loadButton.setOnAction(e -> loadLevel(gc, primaryStage));

        Button clearButton = new Button("Clear Level");
        clearButton.setOnAction(e -> clearLevel(gc));

        Button playButton = new Button("Play Level");
        playButton.setOnAction(e -> {
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile != null) {
                playLevel(selectedFile);
            } else {
                System.out.println("No level file selected.");
            }
        });

        sideMenu.getChildren().addAll(brickTypeSelector, fileNameInput, saveButton, loadButton, clearButton);

        /*
         * organizes the sidebar and the canvas
         */
        root.setCenter(canvas);
        root.setRight(sideMenu);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);

        primaryStage.setTitle("Level Editor");
        primaryStage.show();
    }

    /**
     * Starts the game with the selected level.
     */
    private void playLevel(File levelFile) {
        if (levelFile.exists() && levelFile.isFile()) {
            try {

            } catch (Exception e) {
                System.out.println("Failed to start the game: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Invalid level file.");
        }
    }

    /**
     * Generates or destroys brick object in the clicked grid
     */
    private void handleMouseClick(MouseEvent e, GraphicsContext gc) {
        int x = (int) (e.getX() / TILE_WIDTH) * TILE_WIDTH;
        int y = (int) (e.getY() / TILE_HEIGHT) * TILE_HEIGHT;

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
            Brick newBrick;
            switch (selectedBrickType) {
                case "NormalBrick":
                    newBrick = new NormalBrick(x, y, TILE_WIDTH, TILE_HEIGHT);
                    break;
                case "StrongBrick":
                    newBrick = new StrongBrick(x, y, TILE_WIDTH, TILE_HEIGHT);
                    break;
                case "PowerUpBrick":
                    newBrick = new PowerUpBrick(x, y, TILE_WIDTH, TILE_HEIGHT);
                    break;
                default:
                    newBrick = new NormalBrick(x, y, TILE_WIDTH, TILE_WIDTH);
                    break;
            }

            bricks.add(newBrick);
        }

        drawGrid(gc);
        drawBricks(gc);
    }

    /**
     * Draws the grid in the editor
     */
    private void drawGrid(GraphicsContext gc) {

        gc.clearRect(0, 0, GRID_WIDTH * TILE_WIDTH, GRID_HEIGHT * TILE_HEIGHT);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);

        for (int i = 0; i <= GRID_WIDTH; i++) {
            gc.strokeLine(i * TILE_WIDTH, 0, i * TILE_WIDTH, GRID_HEIGHT * TILE_HEIGHT);
        }
        for (int i = 0; i <= GRID_HEIGHT; i++) {
            gc.strokeLine(0, i * TILE_HEIGHT, GRID_WIDTH * TILE_WIDTH, i * TILE_HEIGHT);
        }
    }

    /**
     * Draws all the bricks
     */
    private void drawBricks(GraphicsContext gc) {
        for (Brick brick : bricks) {
            brick.draw(gc);
        }
    }

    /**
     * 
     * imports a level
     */
    public void loadLevel(GraphicsContext gc, Stage primaryStage) {

        File selectedFile = fileChooser.showOpenDialog(primaryStage);
        if (selectedFile != null) {
            String filePath = selectedFile.getAbsolutePath();
            levelData.loadLevel(filePath);

            drawGrid(gc);
            drawBricks(gc);
        } else {
            System.out.println("No file selected.");
        }

        System.out.println("Loading level");
    }

    /**
     * saves current design of the level
     */
    public void saveLevel() {
        System.out.println(bricks);

        String fileName = fileNameInput.getText().trim();

        System.out.println(fileName);
        if (!fileName.isEmpty()) {
            levelData.saveLevel(fileName);
            System.out.println("Saved Level " + fileName);
        } else {

            // TODO : change this log into a warning window or something
            System.out.println("Please enter a valid file name.");
        }

        System.out.println("Saving Level " + fileName);
    }

    /**
     * clears all bricks in current level
     */
    private void clearLevel(GraphicsContext gc) {

        bricks.clear();

        drawGrid(gc);
        drawBricks(gc);
    }

    public static void main(String[] args) {
        File file = new File(LevelData.LEVEL_PATH);
        System.out.println("Levels stored in: " + file.getAbsolutePath());
        launch(args);
    }

}
