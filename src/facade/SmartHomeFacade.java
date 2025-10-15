package facade;

import subsystems.*;

// Facade class – provides a simple unified interface to multiple subsystems
public class SmartHomeFacade {
    private LightSystem lights;
    private MusicSystem music;
    private AirConditioner ac;
    private Curtains curtains;

    public SmartHomeFacade(LightSystem lights, MusicSystem music, AirConditioner ac, Curtains curtains) {
        this.lights = lights;
        this.music = music;
        this.ac = ac;
        this.curtains = curtains;
    }

    // High-level operation – “Relax Mode”
    public void startRelaxMode() {
        System.out.println("\n🏠 Starting Relax Mode...");
        lights.dim(40);
        curtains.close();
        ac.on();
        ac.setTemperature(22);
        music.play("Evening Chill");
        System.out.println("✅ Relax Mode activated.\n");
    }

    // Another high-level operation – “Morning Mode”
    public void startMorningMode() {
        System.out.println("\n🌅 Starting Morning Mode...");
        lights.on();
        curtains.open();
        ac.off();
        music.play("Morning Energy");
        System.out.println("✅ Morning Mode activated.\n");
    }

    // Shutdown operation
    public void shutdownHouse() {
        System.out.println("\n🌙 Shutting down house...");
        music.stop();
        lights.off();
        curtains.close();
        ac.off();
        System.out.println("✅ All systems off.\n");
    }
}
