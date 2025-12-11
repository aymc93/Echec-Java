package Echec;

import javax.sound.sampled.*;
import java.io.File;

public class supp {
    public static void playAudio(String filePath) {
        Thread thread = new Thread(() -> {
            try {
                // Charge le fichier depuis les ressources
                File audioFile = new File(supp.class.getResource(filePath).toURI());
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();

                FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                volumeControl.setValue(-40.0f);

                // Attend que l'audio se termine de jouer
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        thread.setDaemon(true); // Permet au thread de s'arrêter lorsque le programme principal se termine
        thread.start();
    }
    public class AudioOnEnter {
        public static void playAudio(String resourcePath) {
            Thread thread = new Thread(() -> {
                try {
                    // Chargement de l'audio depuis les ressources
                    AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                            AudioOnEnter.class.getResource(resourcePath)
                    );

                    Clip clip = AudioSystem.getClip();
                    clip.open(audioStream);

                    FloatControl volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    volumeControl.setValue(100.0f);

                    clip.start(); // Joue la musique
                    clip.addLineListener(event -> {
                        if (event.getType() == LineEvent.Type.STOP) {
                            clip.close();
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            thread.setDaemon(true);
            thread.start();
        }
    }
}
