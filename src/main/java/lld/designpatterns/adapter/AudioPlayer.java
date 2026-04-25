package lld.designpatterns.adapter;

// Existing class that plays MP3 files
public class AudioPlayer implements MediaPlayer {
    @Override
    public void play(String filename) {
        if (filename.endsWith(".mp3")) {
            System.out.println("  AudioPlayer: Playing MP3 file -> " + filename);
        } else {
            System.out.println("  AudioPlayer: Format not supported -> " + filename);
        }
    }
}
