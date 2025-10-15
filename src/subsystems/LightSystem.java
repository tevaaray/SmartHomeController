package subsystems;

// Subsystem class – controls lights
public class LightSystem {
    public void on() {
        System.out.println("💡 Lights are ON");
    }

    public void off() {
        System.out.println("💡 Lights are OFF");
    }

    public void dim(int level) {
        System.out.println("💡 Lights dimmed to " + level + "% brightness");
    }
}
