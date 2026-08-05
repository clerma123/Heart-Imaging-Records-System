package UI;

import Logic.CTScanTechnician;
import Logic.CTTest;
import Logic.User;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.io.IOException;

public class CTTechPanel {
    private CTScanTechnician user;

    public CTTechPanel(User user) {
        this.user = (CTScanTechnician) user;
    }

    public void show(Stage stage) {
        stage.setTitle("CT Scan Technician");

        Label patientIDLabel = new Label("Patient ID: ");
        TextField patientIDField = new TextField();

        Label totalCACLabel = new Label("The total Agatston CAC score");
        TextField totalCACField = new TextField();

        Label CACTitleLabel = new Label("Vessel level Agatston CAC score");

        Label LMLabel = new Label("LM: ");
        TextField LMField = new TextField();

        Label LADLabel = new Label("LAD: ");
        TextField LADField = new TextField();

        Label LCXLabel = new Label("LCX: ");
        TextField LCXField = new TextField();

        Label RCALabel = new Label("RCA: ");
        TextField RCAField = new TextField();

        Label PDALabel = new Label("PDA: ");
        TextField PDAField = new TextField();

        Button saveButton = new Button("Save");

        user.performCTScan();
        int[] CACScores = user.recordCACScore();
        totalCACField.setText(String.valueOf(CACScores[5]));
        LMField.setText(String.valueOf(CACScores[0]));
        LADField.setText(String.valueOf(CACScores[1]));
        LCXField.setText(String.valueOf(CACScores[2]));
        RCAField.setText(String.valueOf(CACScores[3]));
        PDAField.setText(String.valueOf(CACScores[4]));

        saveButton.setOnAction(e -> {
            String patientID = patientIDField.getText();
            try {
                int totalCAC = Integer.parseInt(totalCACField.getText());
                int LM = Integer.parseInt(LMField.getText());
                int LAD = Integer.parseInt(LADField.getText());
                int LCX = Integer.parseInt(LCXField.getText());
                int RCA = Integer.parseInt(RCAField.getText());
                int PDA = Integer.parseInt(PDAField.getText());

                CTTest newTest = new CTTest(
                        patientID,
                        totalCAC,
                        LM,
                        LAD,
                        LCX,
                        RCA,
                        PDA
                );

                user.saveCTScanResults(newTest);
            } catch (NumberFormatException ex1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Invalid input");
                alert.setContentText("Please enter a valid integer for the Agatston CAC scores.");
                alert.showAndWait();
                return;
            } catch (IOException ex2) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Failed to save data");
                alert.setContentText("An error occurred while saving the data, please try again.");
                alert.showAndWait();
                return;
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Data saved successfully");
            alert.setContentText("CT Scan data has been saved successfully!");
            alert.showAndWait();
            stage.close();
        });

        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));

        gridPane.add(patientIDLabel, 0, 0);
        gridPane.add(patientIDField, 2, 0);
        gridPane.add(totalCACLabel, 0, 1);
        gridPane.add(totalCACField, 2, 1);
        gridPane.add(CACTitleLabel, 0, 2);
        gridPane.add(LMLabel, 0, 3);
        gridPane.add(LMField, 1, 3);
        gridPane.add(LADLabel, 0, 4);
        gridPane.add(LADField, 1, 4);
        gridPane.add(LCXLabel, 0, 5);
        gridPane.add(LCXField, 1, 5);
        gridPane.add(RCALabel, 0, 6);
        gridPane.add(RCAField, 1, 6);
        gridPane.add(PDALabel, 0, 7);
        gridPane.add(PDAField, 1, 7);
        gridPane.add(saveButton, 2, 7);

        gridPane.setHgap(10);
        gridPane.setVgap(10);

        Scene scene = new Scene(gridPane);
        stage.setScene(scene);
        stage.show();
    }
}
