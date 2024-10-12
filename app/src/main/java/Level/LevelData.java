package Level;

import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Files;

import java.util.List;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import Sprite.Brick;

/*
 * @author Zhang Wenxiang
 */

public class LevelData {
    
    private List<Brick> bricks;

    /**
     * @param bricks List of bricks that contain level info
     */
    public LevelData(List<Brick> bricks) {
        this.bricks = bricks;
    }

    /**
     * @return returns a list containing level info
     */
    public List<Brick> getLevel() {
        return this.bricks;
    }

    /**
     * Saves the current level's brick data to a JSON file.
     *
     * @param filePath The file path to save the level data.
     */
    public void saveLevel(String filePath) {
        Gson gson = new Gson();
        String json = gson.toJson(bricks);  // Serialize bricks to JSON
        try {
            Files.write(Paths.get(filePath), json.getBytes());
            System.out.println("Level saved to " + filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Loads current level's data from a JSON file.
     * 
     * @param filePath The filePath to save the level data.
     */
    public void loadLevel(String filePath) {
        try {
            String json = new String(Files.readAllBytes(Paths.get(filePath)));
            Gson gson = new Gson();

            bricks = gson.fromJson(json, new TypeToken<List<Brick>>() {}.getType());
            System.out.println("Loaded level from" + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
