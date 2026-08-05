package Logic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class Receptionist extends User {

    public Receptionist(String userID, String password, Role role) {
        super(userID, password, role);
    }

    public void inputPatientInformation() {
        System.out.println("Inputting patient information...");
    }

    public Appointment scheduleExam(String patientID) {
        LocalDate appointmentDate = LocalDate.now().plusDays(7);
        String appointmentID = patientID + appointmentDate.toString();
        return new Appointment(appointmentID, patientID, appointmentDate);
    }

    public String generatePatientID() {
        try {
            Path recordFolder = Path.of("Patient_Records");

            if (!Files.exists(recordFolder)) {
                Files.createDirectory(recordFolder);
                return "00001";
            }

            long count = Files.list(recordFolder).count();
            return String.format("%05d", count + 1);

         } catch (IOException e) {
             e.printStackTrace();
             return null;
         }
    }
}
