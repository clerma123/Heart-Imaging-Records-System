package UI;

import Logic.Login;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenuPanel {
    private Login loginManager;

    public MainMenuPanel(Login loginManager) {
    this.loginManager = loginManager;
    }

    public void show(Stage stage) {
        stage.setTitle("Main Menu");

        Label Welcomelabel = new Label("Welcome to Heart Health Imaging and Recording System");

        Button patientIntakeButton = new Button("Patient Intake");
        Button CTViewButton = new Button("CT Scan Tech View");
        Button patientViewButton = new Button("Patient View");
        Button doctorViewButton = new Button("Doctor View");

        patientIntakeButton.setOnAction(e -> {
            openLoginPrompt("patientIntake");
        });

        CTViewButton.setOnAction(e -> {
            openLoginPrompt("CTTech");
        });

        patientViewButton.setOnAction(e -> {
            openLoginPrompt("patientView");
        });

        doctorViewButton.setOnAction(e -> {
            openLoginPrompt("doctorView");
        });

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);
        layout.getChildren().addAll(Welcomelabel, patientIntakeButton, CTViewButton, patientViewButton, doctorViewButton);

        Scene scene = new Scene(layout);
        stage.setScene(scene);
        stage.show();

    }

    public void openLoginPrompt(String panelRequest){
        Stage stage = new Stage();

        if (panelRequest.equals("patientView")) {
            PatientViewPanel patientViewPanel = new PatientViewPanel();
            patientViewPanel.show(stage);
        }

        else {
            LoginPanel loginPanel = new LoginPanel(loginManager, panelRequest);
            loginPanel.show(stage);
        }
    }
}
