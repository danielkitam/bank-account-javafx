package src;

import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

import java.util.Objects;
import java.util.Random;

import javafx.geometry.*;

public class RegisterWindow {

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.matches("^(?=.*[A-Z])(?=.*[0-9]).{8,}$");
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^[0-9]{10,15}$");
    }

    // Generate 6-digit OTP
    public static String generateOTP() {
        Random r = new Random();
        int code = 100000 + r.nextInt(900000);
        return String.valueOf(code);
    }

    // Small popup to ask user for OTP
    private String askForOtp(String sentOtp) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Email Verification");
        dialog.setHeaderText("A verification code has been sent to your email.");
        dialog.setContentText("Enter verification code:");

        var result = dialog.showAndWait();
        return result.orElse("");
    }

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Create Account");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Confirm Password");

        Label status = new Label();

        Button registerBtn = new Button("Create Account");
        registerBtn.setOnAction(e -> {
            String username = usernameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String password = passField.getText();
            String confirm = confirmField.getText();

            // Input validation
            if (username.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                status.setText("All fields are required.");
                return;
            }

            if (!password.equals(confirm)) {
                status.setText("Passwords do not match.");
                status.getStyleClass().remove("success");
                return;
            }

            // Check if user already exists
            for (User u : Main.users) {
                if (Objects.equals(u.getUsername(), username)) {
                    status.setText("Username already exists.");
                    return;
                }
                if (Objects.equals(u.getEmail(), email)) {
                    status.setText("Email already registered.");
                    return;
                }
                if (Objects.equals(u.getPhone(), phone)) {
                    status.setText("Phone already registered.");
                    return;
                }
            }

            if (!isValidEmail(email)) {
                status.setText("Invalid email format.");
                status.getStyleClass().setAll("label", "status-error");
                animateStatus(status);

                return;
            }

            if (!isValidPhone(phone)) {
                status.setText("Invalid phone number.");
                return;
            }

            if (!isValidPassword(password)) {
                status.setText("Password must be at least 8 characters, include an uppercase letter and a number.");
                return;
            }

            String otp = generateOTP();

            // send mail
            // EmailService.sendEmail(email, "Your Verification Code", "Your OTP is: " +
            // otp);

            System.out.println("DEBUG OTP (remove later): " + otp);

            String userOtp = askForOtp(otp);

            if (!otp.equals(userOtp)) {
                status.setText("Incorrect verification code.");
                return;
            }

            // Create new user
            User newUser = new User(username, password, phone, email, 0.0);
            Main.users.add(newUser);
            Database.saveUsers(Main.users);

            status.setText("Account created successfully!");
            status.getStyleClass().setAll("label", "success");
            animateStatus(status);

        });

        VBox root = new VBox(10,
                usernameField, emailField,
                phoneField, passField, confirmField,
                registerBtn, status);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 320, 430));
        stage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        root.setOpacity(0);
        playEntranceAnimation(root);

        stage.show();
    }

    private void playEntranceAnimation(VBox root) {

        // Fade in
        FadeTransition fade = new FadeTransition(Duration.millis(700), root);
        fade.setFromValue(0);
        fade.setToValue(1);

        // Slide up
        TranslateTransition slide = new TranslateTransition(Duration.millis(700), root);
        slide.setFromY(30);
        slide.setToY(0);

        fade.play();
        slide.play();
    }

    private void animateStatus(Label status) {
        FadeTransition ft = new FadeTransition(Duration.millis(300), status);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();
    }

}
