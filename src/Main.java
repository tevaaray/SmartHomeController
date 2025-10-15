import facade.SmartHomeFacade;
import subsystems.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LightSystem lights = new LightSystem();
        MusicSystem music = new MusicSystem();
        AirConditioner ac = new AirConditioner();
        Curtains curtains = new Curtains();

        SmartHomeFacade home = new SmartHomeFacade(lights, music, ac, curtains);
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SMART HOME CONTROLLER ===");
        System.out.println("Choose a mode:");
        System.out.println("1 - Morning Mode 🌅");
        System.out.println("2 - Relax Mode 🏠");
        System.out.println("3 - Shutdown 🌙");
        System.out.print("Your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> home.startMorningMode();
            case 2 -> home.startRelaxMode();
            case 3 -> home.shutdownHouse();
            default -> System.out.println("Invalid option ❌");
        }
    }
}
