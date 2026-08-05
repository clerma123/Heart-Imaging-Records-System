package UI;

import Logic.Login;
import Logic.Role;
import Logic.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginPanel {
    private Login loginManager;
    private String panelRequest;

    public LoginPanel(Login loginManager, String panelRequest) {

        this.loginManager = loginManager;
        this.panelRequest = panelRequest;
    }

    public void show(Stage stage) {
        stage.setTitle("Login");

        Label title = new Label("Enter User ID and Password");

        TextField userID = new TextField();
        userID.setPromptText("Enter User ID");

        PasswordField password = new PasswordField();
        password.setPromptText("Enter Password:");

        Button loginButton = new Button("Login");
        Label errorMessage = new Label();

        loginButton.setOnAction(e -> {
            String userIDText = userID.getText();
            String passwordText = password.getText();

            User user = loginManager.authenticateUser(userIDText, passwordText);

            if (user != null) {
                if (panelRequest.equals("patientIntake")) {
                    if (user.getRole() != Role.RECEPTIONIST) {
                        permissionDeniedAlert();
                    }
                    else {
                        PatientIntakePanel patientIntakePanel = new PatientIntakePanel(user);
                        patientIntakePanel.show(stage);
                    }
                }

                if (panelRequest.equals("doctorView")) {
                    if (user.getRole() != Role.DOCTOR) {
                        permissionDeniedAlert();
                    }
                    else {
                        DoctorViewPanel doctorViewPanel = new DoctorViewPanel(user);
                        doctorViewPanel.show(stage);
                    }
                }

                if (panelRequest.equals("CTTech")) {
                    if (user.getRole() != Role.TECHNICIAN) {
                        permissionDeniedAlert();
                    }
                    else {
                        CTTechPanel CTTechPanel = new CTTechPanel(user);
                        CTTechPanel.show(stage);
                    }
                }
            } else {
                errorMessage.setText("Invalid User ID or Password");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.setSpacing(10);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(title, userID, password, loginButton, errorMessage);

        Scene scene = new Scene(layout, 300, 250);
        stage.setScene(scene);
        stage.show();
    }

    public void permissionDeniedAlert(){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Permission Denied");
        alert.setHeaderText("You do not have permission to access this feature.");
        alert.showAndWait();
    }
}