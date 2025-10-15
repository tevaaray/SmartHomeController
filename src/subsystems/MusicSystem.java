package subsystems;

// Subsystem class – controls background music
public class MusicSystem {
    public void play(String playlist) {
        System.out.println("🎵 Playing playlist: " + playlist);
    }

    public void stop() {
        System.out.println("🎵 Music stopped");
    }
}
