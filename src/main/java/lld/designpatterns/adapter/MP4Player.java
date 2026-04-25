package lld.designpatterns.adapter;

// Another third-party class with INCOMPATIBLE interface
public class MP4Player {
    public void playMP4(String filename) {
        System.out.println("  MP4Player: Playing MP4 video -> " + filename);
    }
}
