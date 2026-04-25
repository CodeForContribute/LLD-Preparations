package lld.designpatternsCopy.IteratorCopy;

// reverse iterator -> same interface, different traversal !
public class ReversePlaylistIterator implements Iterator<String> {

    private Playlist playlist;
    private int currentIndex;

    public ReversePlaylistIterator(Playlist playlist) {
        this.playlist = playlist;
        this.currentIndex = playlist.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return this.currentIndex >= 0;
    }

    @Override
    public String next() {
        String song = this.playlist.get(currentIndex);
        currentIndex--;
        return song;
    }

    @Override
    public void reset() {
        currentIndex = playlist.size() - 1;
    }
}
