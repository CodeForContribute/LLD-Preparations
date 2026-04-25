package lld.designpatternsCopy.IteratorCopy;

// Forward iterator
public class PlaylistIterator implements Iterator<String> {

    private final Playlist playlist;
    private int currentIndex = 0;

    public PlaylistIterator(Playlist playlist) {
        this.playlist = playlist;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < playlist.size();
    }

    @Override
    public String next() {
        String song = playlist.get(currentIndex);
        currentIndex++;
        return song;
    }

    @Override
    public void reset() {
        currentIndex = 0;
    }
}
