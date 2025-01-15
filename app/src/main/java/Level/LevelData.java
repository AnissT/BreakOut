package Level;

import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import Sprite.Bonus;
import Sprite.Bonus.TYPE_BONUS;
import Sprite.Brick;
import Sprite.NormalBrick;
import Sprite.PowerUpBrick;
import Sprite.StrongBrick;

/**
 * @author Zhang Wenxiang
 */

public class LevelData {
    private Random random;

    public static final String LEVEL_PATH = "levels/";
    private int deficulty = 1000 ; 

    public int getDeficulty() {
        return deficulty;
    }

    public void setDeficulty(int deficulty) {
        this.deficulty = deficulty;
    }

    private List<Brick> bricks;

    /**
     * @param bricks List of bricks that contain level info
     */
    public LevelData(List<Brick> bricks) {
        this.bricks = bricks;
        random = new Random();

    }

    public LevelData(List<Brick> bricks, int deficulty) {
        this(bricks);
        this.deficulty = deficulty;
        System.out.println("le niveau de deficulte est " + deficulty);
    }

    /**
     * @return returns a list containing level info
     */
    public List<Brick> getLevel() {
        return this.bricks;
    }

    /**
     * Saves the current level's brick data to a JSON file.
     * Instead of saving the Brick objects directly, it saves the BrickInfo.
     *
     * @param fileName The file name to save the level data.
     */
    public void saveLevel(String fileName) {
        String filePath = fileNameToPath(fileName);

        // Brick -> BrickInfo
        List<BrickInfo> brickInfos = new ArrayList<>();
        for (Brick brick : bricks) {
            brickInfos.add(new BrickInfo(brick));
        }

        // save brickinfo as JSON file
        Gson gson = new Gson();
        String json = gson.toJson(brickInfos);

        try {
            Files.write(Paths.get(filePath), json.getBytes());
            System.out.println("Level saved to " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads current level's data from a JSON file.
     * Reconstructs the Brick objects from BrickInfo.
     *
     * @param fileName The filePath of the level data.
     */
    public void loadLevel(String filePath) {
        try {

            // String filePath = fileNameToPath(fileName);

            String json = new String(Files.readAllBytes(Paths.get(filePath)));
            Gson gson = new Gson();

            // gets brick info from JSON file
            List<BrickInfo> brickInfos = gson.fromJson(json, new TypeToken<List<BrickInfo>>() {
            }.getType());

            // BrickInfo -> Brick
            bricks.clear();
            for (BrickInfo info : brickInfos) {
                Brick brick = createBrickFromInfo(info);
                if (brick != null) {
                    bricks.add(brick);
                }
            }
            System.out.println("Loaded level from " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Converts BrickInfo to actual Brick object.
     *
     * @param info BrickInfo object containing the brick type and geometry.
     * @return The corresponding Brick object.
     */
    private Brick createBrickFromInfo(BrickInfo info) {
        TYPE_BONUS type = Bonus.typeOfTheBrick(random.nextInt(deficulty));
        if (type != null)
            System.out.println("le type du bonus choisie est " + type.name());
        switch (info.getType()) {
            case "NormalBrick":
                return new NormalBrick(info.getX(), info.getY(), info.getWidth(), info.getHeight(), type);
            case "StrongBrick":
                return new StrongBrick(info.getX(), info.getY(), info.getWidth(), info.getHeight(), type);
                case "PowerUpBrick":
                return new PowerUpBrick(info.getX(), info.getY(), info.getWidth(), info.getHeight(), type);
            default:
                System.out.println("Unknown brick type: " + info.getType());
                return null;
        }
    }

    /**
     * 
     * @param fileName name of Level file
     * @return relative path of level file
     */
    private String fileNameToPath(String fileName) {
        return LEVEL_PATH + fileName + ".json";
    }

}
