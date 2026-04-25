package lld.designpatterns.adapter;

// ADAPTER - wraps MP4Player and makes it conform to MediaPlayer interface
public class MP4PlayerAdapter implements MediaPlayer {
    private final MP4Player mp4Player;

    public MP4PlayerAdapter(MP4Player mp4Player) {
        this.mp4Player = mp4Player;
    }

    @Override
    public void play(String filename) {
        // Translate the call: play() -> playMP4()
        mp4Player.playMP4(filename);
    }
}
