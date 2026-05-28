// ===============================
// AudioManager.java
// ===============================

package PlayerGUI;

import javax.sound.sampled.*;
import java.io.File;

public class AudioManager {

    private Clip clip;

    private boolean isPlaying;

    private boolean isLoop;

    // Load Song
    public void loadSong(File file) throws Exception {

        if (clip != null) {

            clip.stop();
            clip.close();
        }

        AudioInputStream audio =
                AudioSystem.getAudioInputStream(file);

        clip = AudioSystem.getClip();

        clip.open(audio);
    }

    // Play
    public void play() {

        if (clip != null) {

            clip.start();

            isPlaying = true;
        }
    }

    // Pause
    public void pause() {

        if (clip != null) {

            clip.stop();

            isPlaying = false;
        }
    }

    // Toggle Play Pause
    public void togglePlayPause() {

        if (isPlaying) {

            pause();

        } else {

            play();
        }
    }

    // Stop
    public void stop() {

        if (clip != null) {

            clip.stop();

            clip.close();
        }
    }

    // Loop
    public void setLoop(boolean loop) {

        isLoop = loop;
    }

    public boolean isLoop() {

        return isLoop;
    }

    // Getters
    public boolean isPlaying() {

        return isPlaying;
    }

    public Clip getClip() {

        return clip;
    }
}