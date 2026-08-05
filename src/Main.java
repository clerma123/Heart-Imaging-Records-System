import Logic.*;
import UI.MainMenuPanel;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main class for the Clinic Management System. This class is the entry point for the application and acts as a driver
 * for the application.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        HeartSpecialist doctor = new HeartSpecialist("WheresThe", "doctor", Role.DOCTOR);
        CTScanTechnician CTScanner = new CTScanTechnician("CT", "Tech", Role.TECHNICIAN);
        Receptionist receptionist = new Receptionist("Receptionist", "123", Role.RECEPTIONIST);

        Login loginManager = new Login();
        loginManager.addUser(doctor);
        loginManager.addUser(CTScanner);
        loginManager.addUser(receptionist);

        MainMenuPanel mainMenuPanel = new MainMenuPanel(loginManager);
        mainMenuPanel.show(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
