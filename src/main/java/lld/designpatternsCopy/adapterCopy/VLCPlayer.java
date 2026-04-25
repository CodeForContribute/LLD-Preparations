package lld.designpatternsCopy.adapterCopy;

// Third-Party / legacy class with INCOMPATIBLE interface
// It uses playVLC() not play() -> can't be used where MediaPlayer is expected.
public class VLCPlayer {
    public void playVLC(String filename) {
        System.out.println(" VLCPlayer: Playing VLC format -> " + filename);
    }
}
