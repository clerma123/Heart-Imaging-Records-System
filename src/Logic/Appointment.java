package Logic;

import java.time.LocalDate;

public class Appointment {
    private String appointmentID;
    private String patientID;
    private LocalDate appointmentDate;

    public Appointment(String appointmentID, String patientID, LocalDate appointmentDate) {
        this.appointmentID = appointmentID;
        this.patientID = patientID;
        this.appointmentDate = appointmentDate;
    }

    public void scheduleCTScan() {
        System.out.println("Scheduling CT scan...");
    }

    public void provideAppointmentInfo() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Appointment ID: " + appointmentID);
    }
}
