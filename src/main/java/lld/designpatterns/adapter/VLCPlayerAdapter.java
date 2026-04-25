package lld.designpatterns.adapter;

// ADAPTER - wraps VLCPlayer and makes it conform to MediaPlayer interface
// This is an OBJECT ADAPTER (uses composition, not inheritance)
public class VLCPlayerAdapter implements MediaPlayer {
    private final VLCPlayer vlcPlayer;

    public VLCPlayerAdapter(VLCPlayer vlcPlayer) {
        this.vlcPlayer = vlcPlayer;
    }

    @Override
    public void play(String filename) {
        // Translate the call: play() -> playVLC()
        vlcPlayer.playVLC(filename);
    }
}
