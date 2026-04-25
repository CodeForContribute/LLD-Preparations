package lld.designpatternsCopy.adapterCopy;

public class Demo {
    public static void main(String[] args) {
        System.out.println(" ==== Without Adapter (incompatible) ====");
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("song.mp3");
        // can't handle this
        audioPlayer.play("movies.mp4");

        System.out.println("\n==== With Adapters (compatible!) ===");
        // All three are now MediaPlayer - client code is uniform
        MediaPlayer mp3 = new AudioPlayer();
        MediaPlayer vlc = new VLCPlayerAdapter(new VLCPlayer());
        MediaPlayer mp4 = new MP4PlayerAdapter(new MP4Player());

        String[] files = {"song.mp3", "movie.vlc", "clip.mp4"};
        MediaPlayer[] players = {mp3, vlc, mp4};
        for (int i = 0; i < players.length; i++) {
            players[i].play(files[i]);
        }

        /*
         * KEY INSIGHTS:
         * 1. Adapter wraps an incompatible object to make it compatible
         * 2. Client code works with the TARGET interface (MediaPlayer)
         * 3. No changes to existing classes - Open/Closed Principle!
         * 4. Object Adapter (composition) > Class Adapter (inheritance)
         *    - Composition is more flexible, works with subclasses too
         *
         * vs Decorator: Both wrap objects, but:
         *   Adapter  = changes the INTERFACE (makes incompatible compatible)
         *   Decorator = keeps SAME interface, adds behavior
         *
         * vs Facade:
         *   Adapter = wraps ONE object to change its interface
         *   Facade  = wraps an ENTIRE SUBSYSTEM to simplify it
         */
    }
}
