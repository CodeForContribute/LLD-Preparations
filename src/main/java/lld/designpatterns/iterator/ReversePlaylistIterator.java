package lld.designpatterns.iterator;

// Reverse iterator - same interface, different traversal!
public class ReversePlaylistIterator implements Iterator<String> {
    private final Playlist playlist;
    private int currentIndex;

    public ReversePlaylistIterator(Playlist playlist) {
        this.playlist = playlist;
        this.currentIndex = playlist.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return currentIndex >= 0;
    }

    @Override
    public String next() {
        String song = playlist.get(currentIndex);
        currentIndex--;
        return song;
    }

    @Override
    public void reset() {
        currentIndex = playlist.size() - 1;
    }
}
