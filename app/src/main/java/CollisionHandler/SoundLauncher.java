package CollisionHandler;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundLauncher {
    public static void play(String FilePath) {
        try {
            Media media = new Media(FilePath);
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
            System.err.println("loading sound from sound file ");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
