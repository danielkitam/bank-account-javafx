package src;

import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Random;

import javafx.geometry.*;

public class PasswordResetWindow {

    private User foundUser = null;

    // Generate OTP
    private String generateOTP() {
        Random r = new Random();
        int code = 100000 + r.nextInt(900000);
        return String.valueOf(code);
    }

    // Popup for OTP
    private String askForOtp(String otp) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Simulated OTP");
        alert.setHeaderText("Your OTP code is: " + otp);
        alert.setContentText("This simulates an email or SMS. Click OK to continue.");
        alert.showAndWait();

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Enter OTP");
        dialog.setHeaderText("Enter the verification code you received:");
        dialog.setContentText("OTP:");

        var result = dialog.showAndWait();
        return result.orElse("");
    }

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Reset Password");

        TextField identifierField = new TextField();
        identifierField.setPromptText("Email or Phone Number");

        PasswordField newPasswordField = new PasswordField();
        newPasswordField.setPromptText("New Password");

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm New Password");

        Label statusLabel = new Label();

        Button verifyBtn = new Button("Verify Account");
        Button resetBtn = new Button("Reset Password");

        newPasswordField.setDisable(true);
        confirmField.setDisable(true);
        resetBtn.setDisable(true);

        // Step 1: Verify identity
        verifyBtn.setOnAction(e -> {
            String id = identifierField.getText();
            foundUser = null;

            for (User u : Main.users) {
                if (u.getEmail().equals(id) || u.getPhone().equals(id)) {
                    foundUser = u;
                    break;
                }
            }

            if (foundUser == null) {
                statusLabel.setText("No account found with that info.");
                return;
            }

            statusLabel.setText("Account verified. Enter new password.");
            newPasswordField.setDisable(false);
            confirmField.setDisable(false);
            resetBtn.setDisable(false);
        });

        // Step 2: Reset password
        resetBtn.setOnAction(e -> {
            if (foundUser == null)
                return;

            String newPass = newPasswordField.getText();
            String confirm = confirmField.getText();

            if (!newPass.equals(confirm)) {
                statusLabel.setText("Passwords do not match.");
                return;
            }

            // Simulate OTP
            String otp = generateOTP();
            String userOtp = askForOtp(otp);

            if (!otp.equals(userOtp)) {
                statusLabel.setText("Incorrect verification code.");
                return;
            }

            foundUser.setPassword(newPass);
            Database.saveUsers(Main.users);

            statusLabel.setText("Password updated successfully!");
        });

        VBox root = new VBox(10,
                identifierField,
                verifyBtn,
                newPasswordField,
                confirmField,
                resetBtn,
                statusLabel);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 320, 430));
        stage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        stage.show();
    }
}
