package game.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import game.gui.controller.GameController;

public class AttackOnTitansApplication extends Application {

    private GameController gameController;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Attack on Titans - Tower Defense");
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);

        // Initialize the game controller with the primary stage
        gameController = new GameController(primaryStage);

        // Show the start screen
        gameController.showStartScreen();

        primaryStage.show();
    }

    @Override
    public void stop() {
        // Clean up resources when application closes
        if (gameController != null) {
            gameController.cleanup();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
