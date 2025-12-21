package src;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WithdrawWindow {

    private User user;

    public WithdrawWindow(User user) {
        this.user = user;
    }

    public void show() {
        Stage stage = new Stage();

        TextField amountField = new TextField();
        amountField.setPromptText("Enter amount to withdraw");

        Button withdrawButton = new Button("Withdraw");
        Label status = new Label();

        withdrawButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount <= 0) {
                    status.setText("Amount must be greater than 0");
                } else if (amount > user.getAccount().getBalance()) {
                    status.setText("Error: Insufficient funds. Balance: $" + user.getAccount().getBalance());
                } else {
                    user.getAccount().withdraw(amount);
                    status.setText("Withdrawal successful! New balance: $" + user.getAccount().getBalance());
                    Database.saveUsers(Main.users);
                }
            } catch (NumberFormatException ex) {
                status.setText("Invalid amount");
            }
        });

        VBox box = new VBox(10, amountField, withdrawButton, status);
        stage.setScene(new Scene(box, 300, 150));
        stage.setTitle("Withdraw Money");
        stage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.show();
    }
}
