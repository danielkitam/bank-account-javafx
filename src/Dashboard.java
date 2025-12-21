package src;

import javafx.scene.Scene;
//import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Dashboard {

    private User user;

    public Dashboard(User user) {
        this.user = user;

    }

    public void show() {
        Stage dashboardStage = new Stage();
        dashboardStage.setTitle("Bank Dashboard");

        Label welcomeLabel = new Label("Welcome to Dashboard!");
        Button checkBalanceButton = new Button("Check Balance");
        Button depositButton = new Button("Deposit");
        Button withdrawButton = new Button("Withdraw");
        Button exitButton = new Button("Exit");

        checkBalanceButton.setOnAction(event -> {
            Stage balStage = new Stage();
            Label balanceLabel = new Label("Current Balance: $" + user.getAccount().getBalance());
            balStage.setScene(new Scene(new VBox(balanceLabel), 250, 100));

            balStage.show();
        });

        depositButton.setOnAction(event -> {
            new DepositWindow(user).show();
        });

        withdrawButton.setOnAction(event -> {
            new WithdrawWindow(user).show();
        });

        exitButton.setOnAction(event -> {
            dashboardStage.close();
        });

        VBox dashboardRoot = new VBox(10);
        dashboardRoot.setStyle("-fx-padding: 20;");
        dashboardRoot.getChildren().addAll(welcomeLabel, checkBalanceButton, depositButton, withdrawButton, exitButton);

        Scene dashboardScene = new Scene(dashboardRoot, 300, 250);
        dashboardStage.setScene(dashboardScene);
        dashboardStage.getScene().getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        dashboardStage.show();
    }
}
