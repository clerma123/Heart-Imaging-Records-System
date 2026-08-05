package UI;

import Logic.CTTest;
import Logic.PatientRecord;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.util.Optional;

public class PatientViewPanel {
    private PatientRecord patientRecord;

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

        stage.setTitle("Patient View");

        Label title = new Label("Hello " + patientRecord.getFirstName() + " " + patientRecord.getLastName());

        Label totalCACScore = new Label("The total Agatston CAC score " + testRecord.getTotaCACScore());
        Label LMScore = new Label("LM score " + testRecord.getLMScore());
        Label LADScore = new Label("LAD score " + testRecord.getLADScore());
        Label LCXScore = new Label("LCX score " + testRecord.getLCXScore());
        Label RCAScore = new Label("RCA score " + testRecord.getRCAScore());
        Label PDAScore = new Label("PDA score " + testRecord.getPDAScore());

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(10));
        layout.setSpacing(10);
        layout.setAlignment(javafx.geometry.Pos.CENTER);
        layout.getChildren().addAll(title, totalCACScore, LMScore, LADScore, LCXScore, RCAScore, PDAScore);

        Scene scene = new Scene(layout);
        stage.setScene(scene);
        stage.show();
    }

    public CTTest findCTTestRecord() {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Find Test Record");
        dialog.setHeaderText("Enter Your Patient ID");
        dialog.setContentText("Patient ID: ");

        Optional<String> result = dialog.showAndWait();

        CTTest testRecord = null;

        if (result.isPresent()) {
            String patientID = result.get();
            patientRecord = PatientRecord.getPatientInformation(patientID);
            testRecord = CTTest.getCACScores(patientID);
        }

        return testRecord;
    }
}
