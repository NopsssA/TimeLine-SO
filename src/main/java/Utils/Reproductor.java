package Utils;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import java.net.URL;

public class Reproductor {
    private MediaPlayer mediaPlayer;
    private static Reproductor instance;

    private Reproductor() {
        // Constructor privado
    }

    public static Reproductor getInstance() {
        if (instance == null) {
            instance = new Reproductor();
        }
        return instance;
    }

    public void playBackgroundMusic() {
        try {
            URL audioUrl = getClass().getResource("resources/Audio/Wii.mp3");

            if (audioUrl != null) {
                Media media = new Media(audioUrl.toString());
                mediaPlayer = new MediaPlayer(media);

                mediaPlayer.setVolume(0.4);

                mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);

                mediaPlayer.play();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public void dispose() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
    }
}
