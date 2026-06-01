import javax.sound.sampled.Clip;
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            // carico audio
            Audio scream = new Audio();
            Audio screamCutted = new Audio();
            screamCutted.setFile("assets/audio/scream_cutted.wav");
            scream.setFile("assets/audio/ggg.wav");

            // loopposa
            scream.clip.loop(Clip.LOOP_CONTINUOUSLY);
            screamCutted.clip.loop(Clip.LOOP_CONTINUOUSLY);

            // creazione della jwindow
            ScaryImage si = new ScaryImage();

            // avvio degli audio
            screamCutted.play();
            scream.play();

        });

    }
}