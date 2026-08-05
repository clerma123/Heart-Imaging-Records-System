package UI;

import Logic.Appointment;
import Logic.PatientRecord;
import Logic.User;
import Logic.Receptionist;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class PatientIntakePanel {
    private Receptionist user;

    public PatientIntakePanel(User user) {
        this.user = (Receptionist) user;
    }

    public void show(Stage stage) {
        stage.setTitle("Patient Intake Form");

        Label title = new Label("Patient Intake Form");
        Label errorLabel = new Label();

        TextField firstNameField = new TextField();
        Label firstNameLabel = new Label("First Name: ");

        TextField lastNameField = new TextField();
        Label lastNameLabel = new Label("Last Name: ");

        TextField emailField = new TextField();
        Label emailLabel = new Label("Email: ");

        TextField phoneNumberField = new TextField();
        Label phoneNumberLabel = new Label("Phone Number: ");

        TextField healthHistoryField = new TextField();
        Label healthHistoryLabel = new Label("Health History: ");

        TextField insuranceIDField = new TextField();
        Label insuranceIDLabel = new Label("Insurance ID: ");

        Button saveButton = new Button("Save");

        saveButton.setOnAction(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String email = emailField.getText();
            String phoneNumber = phoneNumberField.getText();
            String healthHistory = healthHistoryField.getText();
            String insuranceID = insuranceIDField.getText();

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() || healthHistory.isEmpty() || insuranceID.isEmpty()) {
                errorLabel.setText("Please fill in all fields.");
                return;
            }

            PatientRecord newRecord = new PatientRecord(
                    firstName,
                    lastName,
                    email,
                    phoneNumber,
                    healthHistory,
                    insuranceID
            );
            try {
                String patientID = user.generatePatientID();
                newRecord.storePatientInformation(patientID);
                Appointment appointment = user.scheduleExam(patientID);
                appointment.scheduleCTScan();
            } catch (Exception ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Failed to save patient information");
                alert.setContentText("An error occurred while saving patient information, please try again.");
                alert.showAndWait();
                return;
            }

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Patient information saved successfully");
            alert.setContentText("Patient information has been saved successfully!");
            alert.showAndWait();
            stage.close();
        });

        GridPane grid = new GridPane();

        grid.add(title, 1, 0);
        grid.add(firstNameLabel, 0, 2);
        grid.add(firstNameField, 1, 2);
        grid.add(lastNameLabel, 0, 3);
        grid.add(lastNameField, 1, 3);
        grid.add(emailLabel, 0, 4);
        grid.add(emailField, 1, 4);
        grid.add(phoneNumberLabel, 0, 5);
        grid.add(phoneNumberField, 1, 5);
        grid.add(healthHistoryLabel, 0, 6);
        grid.add(healthHistoryField, 1, 6);
        grid.add(insuranceIDLabel, 0, 7);
        grid.add(insuranceIDField, 1, 7);
        grid.add(saveButton, 2, 7);
        grid.add(errorLabel, 1, 8);

        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        Scene scene = new Scene(grid);
        stage.setScene(scene);
        stage.show();

    }
}
