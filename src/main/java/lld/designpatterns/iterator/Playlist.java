package lld.designpatterns.iterator;

import java.util.ArrayList;
import java.util.List;

// Concrete collection - stores songs, provides iterators
public class Playlist implements IterableCollection<String> {
    private final String name;
    private final List<String> songs = new ArrayList<>();

    public Playlist(String name) {
        this.name = name;
    }

    public void addSong(String song) {
        songs.add(song);
    }

    public int size() { return songs.size(); }
    public String get(int index) { return songs.get(index); }
    public String getName() { return name; }

    @Override
    public Iterator<String> createIterator() {
        return new PlaylistIterator(this);
    }

    @Override
    public Iterator<String> createReverseIterator() {
        return new ReversePlaylistIterator(this);
    }
}
