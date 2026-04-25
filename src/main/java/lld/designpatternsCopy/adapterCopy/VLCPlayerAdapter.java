package lld.designpatternsCopy.adapterCopy;

public class VLCPlayerAdapter implements MediaPlayer {
    private final VLCPlayer vlcPlayer;

    public VLCPlayerAdapter(VLCPlayer vlcPlayer) {
        this.vlcPlayer = vlcPlayer;
    }

    @Override
    public void play(String filename) {
        // Translate the call: play() -> playVLC()
        this.vlcPlayer.playVLC(filename);
    }
}
