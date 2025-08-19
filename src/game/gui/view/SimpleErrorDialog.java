package game.gui.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Simple error dialog as alternative to Alert
 */
public class SimpleErrorDialog {

    public static void showError(String title, String message) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(title);
        dialog.setResizable(false);

        Label messageLabel = new Label(message);
        messageLabel.setWrapText(true);
        messageLabel.setMaxWidth(400);
        messageLabel.setStyle("-fx-text-fill: #333333; -fx-font-size: 14px;");

        Button okButton = new Button("OK");
        okButton.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; " +
                "-fx-padding: 10 20 10 20; -fx-background-radius: 6;");
        okButton.setOnAction(e -> dialog.close());

        VBox layout = new VBox(20);
        layout.getChildren().addAll(messageLabel, okButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #ffffff;");

        Scene scene = new Scene(layout, 450, 200);
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}
