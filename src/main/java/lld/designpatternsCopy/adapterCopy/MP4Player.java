package lld.designpatternsCopy.adapterCopy;

// Another third-party class with Incompatible Interface
public class MP4Player {
    public void playMP4(String filename) {
        System.out.println(" MP4Player: Playing MP4 video -> " + filename);
    }
}
