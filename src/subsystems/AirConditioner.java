package subsystems;

// Subsystem class – manages temperature
public class AirConditioner {
    public void on() {
        System.out.println("❄️ Air Conditioner ON");
    }

    public void setTemperature(int temp) {
        System.out.println("🌡️ Temperature set to " + temp + "°C");
    }

    public void off() {
        System.out.println("❄️ Air Conditioner OFF");
    }
}
