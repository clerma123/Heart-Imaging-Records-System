package Logic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PatientRecord {
    private String patientID;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String healthHistory;
    private String insuranceID;

    public PatientRecord(String firstName, String lastName, String email, String phoneNumber, String healthHistory, String insuranceID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.healthHistory = healthHistory;
        this.insuranceID = insuranceID;
    }

    public void storePatientInformation(String patientID) throws IOException {
        Files.write(
                Path.of("Patient_Records/" + patientID + "_PatientInfo.txt"),
                List.of(patientID, firstName, lastName, email, phoneNumber, healthHistory, insuranceID)
        );
        this.patientID = patientID;
    }

    public static PatientRecord getPatientInformation(String patientID) {
        Path recordFile = Path.of("Patient_Records/" + patientID + "_PatientInfo.txt");

        //Return null if there is no record with that patientID
        if (!Files.exists(recordFile)) {
            return null;
        }

        try {
            List<String> patientInfo = Files.readAllLines(recordFile);
            return new PatientRecord(patientInfo.get(1),
                    patientInfo.get(2),
                    patientInfo.get(3),
                    patientInfo.get(4),
                    patientInfo.get(5),
                    patientInfo.get(6)
            );
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getHealthHistory() { return healthHistory; }
    public String getInsuranceID() { return insuranceID; }
}
