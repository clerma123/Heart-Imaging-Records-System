package UI;

import Logic.CTTest;
import Logic.HeartSpecialist;
import Logic.PatientRecord;
import Logic.User;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.util.Optional;

public class DoctorViewPanel {
    private HeartSpecialist user;
    private PatientRecord patientRecord;

    public DoctorViewPanel(User user) {
        this.user = (HeartSpecialist) user;
    }

    public void show(Stage stage) {
        CTTest testRecord = findCTTestRecord();

        if (patientRecord == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Patient ID Not Found");
            alert.setHeaderText("Wrong Patient ID");
            alert.setContentText("No patient record found for the given Patient ID. Please check the Patient ID and try again.");
            alert.showAndWait();
            return;
        }

        if (testRecord == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("CT Test Record Not Found");
            alert.setHeaderText("No CT Test Record Found");
            alert.setContentText("The data for the CT Test is not available quite yet. Please contact the CT Technician for assistance.");
            alert.showAndWait();
            return;
        }

        stage.setTitle("Doctor View");

        Button riskButton = new Button("Determine Risk");

        Label totalCACScore = new Label("The total Agatston CAC score ");
        Label totalCACScoreResult = new Label(testRecord.getTotaCACScore());
        Label LMScore = new Label("LM score " + testRecord.getLMScore());
        Label LADScore = new Label("LAD score " + testRecord.getLADScore());
        Label LCXScore = new Label("LCX score " + testRecord.getLCXScore());
        Label RCAScore = new Label("RCA score " + testRecord.getRCAScore());
        Label PDAScore = new Label("PDA score " + testRecord.getPDAScore());

        TextArea riskArea = new TextArea("RISK");
        riskArea.setEditable(false);
        riskArea.setWrapText(true);

        riskButton.setOnAction(e -> {
            String riskResult = user.determineRisk();
            riskArea.setText(riskResult);
        });

        GridPane layout = new GridPane();
        layout.setPadding(new Insets(10));

        layout.add(totalCACScore, 0, 0);
        layout.add(totalCACScoreResult, 1, 0);
        layout.add(LMScore, 0, 1);
        layout.add(LADScore, 0, 2);
        layout.add(LCXScore, 0, 3);
        layout.add(RCAScore, 0, 4);
        layout.add(PDAScore, 0, 5);
        layout.add(riskButton, 1, 6);
        layout.add(riskArea, 2, 1, 1, 5);

        layout.setHgap(10);
        layout.setVgap(10);

        Scene scene = new Scene(layout);
        stage.setScene(scene);
        stage.show();
    }

    public CTTest findCTTestRecord() {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Find Test Record");
        dialog.setHeaderText("Enter The Patient ID");
        dialog.setContentText("Patient ID: ");

        Optional<String> result = dialog.showAndWait();

        CTTest testRecord = null;

        if (result.isPresent()) {
            String patientID = result.get();
            user.reviewCTScanResults(patientID);
            patientRecord = PatientRecord.getPatientInformation(patientID);
            testRecord = CTTest.getCACScores(patientID);
        }

        return testRecord;
    }
}
