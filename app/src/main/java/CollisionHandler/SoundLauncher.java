package CollisionHandler;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class SoundLauncher {
    public static void play(String FilePath) {
        try {
            Media media = new Media(FilePath);
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            System.err.println("loading sound from sound file ");
            mediaPlayer.play();

        } catch (Exception e) {
            System.out.println("les fichiers audios ne sont pas resolu");
        }
    }
}
