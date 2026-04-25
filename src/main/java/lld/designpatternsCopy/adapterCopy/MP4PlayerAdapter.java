package lld.designpatternsCopy.adapterCopy;

public class MP4PlayerAdapter implements MediaPlayer {

    private final MP4Player mp4Player;

    public MP4PlayerAdapter(MP4Player mp4Player) {
        this.mp4Player = mp4Player;
    }

    @Override
    public void play(String filename) {
        this.mp4Player.playMP4(filename);
    }
}
