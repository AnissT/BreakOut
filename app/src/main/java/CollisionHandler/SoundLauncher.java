package CollisionHandler;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
/*Cette calsse servira comme objet qui se chargera du lancement des differents sons lors du jeu  */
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
