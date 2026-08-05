package Logic;

public class Patient extends User {
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String healthHistory;
    private String insuranceID;
    private PatientRecord patientRecord;

    public Patient(String firstName, String lastName, String email, String phoneNumber, String healthHistory, String insuranceID, String userID, String password, Role role) {
        super(userID, password, role);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.healthHistory = healthHistory;
        this.insuranceID = insuranceID;
    }

    public void viewCTScanResults() {
        System.out.println("Logging in to view CT scan results...");
        login();
    }

    public void login() {
        System.out.println("Logging in...");
    }

    public void setPatientRecord(PatientRecord record) { this.patientRecord = record; }
}
