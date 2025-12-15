package src;

import java.util.List;
import java.util.Objects;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
//import javafx.scene.control.Labeled;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
//import javafx.scene.control.Alert;
//import javafx.scene.control.Alert.AlertType;

public class Main extends Application {

    // private Account account = new Account("admin", 1000.0);
    public static List<User> users = Database.loadUsers();

    @Override
    public void start(Stage primeStage) {
        primeStage.setTitle("Bank APP");

        // Create login form components
        Label titleLabel = new Label("Login");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username / Email / Phone");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Button loginButton = new Button("Login");
        Button registerButton = new Button("Register");
        Button forgotPasswordBtn = new Button("Forgot Password?");

        Label statusLabel = new Label();

        // Create VBox layout and add components
        VBox root = new VBox(10);
        root.setStyle("-fx-padding: 20;");
        root.getChildren().addAll(titleLabel, usernameField, passwordField, loginButton, registerButton,
                forgotPasswordBtn, statusLabel);

        // Set action for the login button
        loginButton.setOnAction(e -> {
            String identifier = usernameField.getText();
            String password = passwordField.getText();

            if (identifier.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                return;
            }

            User foundUser = null;

            for (User user : Main.users) {
                boolean match = Objects.equals(user.getUsername(), identifier) ||
                        Objects.equals(user.getEmail(), identifier) ||
                        Objects.equals(user.getPhone(), identifier);

                if (match) {
                    foundUser = user;
                    break;
                }
            }

            if (foundUser == null) {
                statusLabel.setText("No account found with that username/email/phone.");
                return;
            }

            if (!foundUser.getPassword().equals(password)) {
                statusLabel.setText("Incorrect password.");
                return;
            }

            // SUCCESS
            statusLabel.setText("Login successful!");
            new Dashboard(foundUser).show();
            primeStage.close();

        });

        registerButton.setOnAction(e -> {
            new RegisterWindow().show();
        });

        forgotPasswordBtn.setOnAction(e -> {
            new PasswordResetWindow().show();
        });

        Scene scene = new Scene(root, 400, 500);
        primeStage.setScene(scene);
        primeStage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        primeStage.show();
    }

    // private void showAlert(String message) {
    // Alert alert = new Alert(AlertType.INFORMATION);
    // alert.setContentText(message);
    // alert.setHeaderText(null);
    // alert.showAndWait();
    // }

    public static void main(String[] args) {
        launch(args);
    }
}