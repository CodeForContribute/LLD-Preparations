package lld.designpatternsCopy.adapterCopy;

public class AudioPlayer implements MediaPlayer {

    @Override
    public void play(String filename) {
        if (filename.endsWith(".mp3")) {
            System.out.println(" AudioPlayer: Playing MP3 file -> " + filename);
        } else {
            System.out.println(" AudioPlayer: Format not supported -> " + filename);
        }
    }
}
