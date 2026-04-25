package lld.designpatterns.iterator;

public class Demo {
    public static void main(String[] args) {
        Playlist playlist = new Playlist("Road Trip Mix");
        playlist.addSong("Bohemian Rhapsody - Queen");
        playlist.addSong("Hotel California - Eagles");
        playlist.addSong("Stairway to Heaven - Led Zeppelin");
        playlist.addSong("Comfortably Numb - Pink Floyd");

        System.out.println("═══ Forward Iterator ═══");
        Iterator<String> it = playlist.createIterator();
        int track = 1;
        while (it.hasNext()) {
            System.out.println("  Track " + track++ + ": " + it.next());
        }

        System.out.println("\n═══ Reverse Iterator ═══");
        Iterator<String> reverseIt = playlist.createReverseIterator();
        track = playlist.size();
        while (reverseIt.hasNext()) {
            System.out.println("  Track " + track-- + ": " + reverseIt.next());
        }

        System.out.println("\n═══ Uniform Iteration (client doesn't care about direction) ═══");
        printAll("Forward", playlist.createIterator());
        printAll("Reverse", playlist.createReverseIterator());

        /*
         * KEY INSIGHTS:
         * 1. Same hasNext()/next() interface regardless of data structure
         * 2. Collection can provide MULTIPLE iterator types (forward, reverse, filtered)
         * 3. Iteration logic is SEPARATED from the collection itself
         * 4. This is the pattern behind:
         *    - Java's for-each loop (Iterable + Iterator)
         *    - JDBC ResultSet.next()
         *    - Stream API's lazy iteration
         * 5. Single Responsibility: collection stores data, iterator traverses it
         */
    }

    // This method works with ANY iterator - doesn't know about Playlist internals
    static void printAll(String label, Iterator<String> iterator) {
        System.out.print("  " + label + ": ");
        while (iterator.hasNext()) {
            System.out.print("[" + iterator.next() + "] ");
        }
        System.out.println();
    }
}
