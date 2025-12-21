package src;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DepositWindow {

    private User user;

    public DepositWindow(User user) {
        this.user = user;
    }

    public void show() {
        Stage stage = new Stage();

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount to deposit");

        Button depositButton = new Button("Deposit");
        Label status = new Label();

        depositButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    status.setText("Amount must be greater than 0");
                    return;
                }
                user.getAccount().deposit(amount);
                status.setText("Deposit successful!");
                Database.saveUsers(Main.users);

            } catch (Exception ex) {
                status.setText("Invalid amount");
            }
        });

        VBox box = new VBox(10, amountField, depositButton, status);
        stage.setScene(new Scene(box, 250, 150));
        stage.setTitle("Deposit Money");
        stage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.show();
    }
}
