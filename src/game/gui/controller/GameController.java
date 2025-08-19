package game.gui.controller;

import java.io.IOException;

import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;

import game.gui.model.GameModel;
import game.gui.view.GameOverView;
import game.gui.view.GameView;
import game.gui.view.SimpleErrorDialog;
import game.gui.view.StartScreenView;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main controller that manages the flow between different views and handles
 * user actions
 */
public class GameController {

    private final Stage primaryStage;
    private final GameModel gameModel;

    // Views
    private StartScreenView startScreenView;
    private GameView gameView;
    private GameOverView gameOverView;

    public GameController(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.gameModel = new GameModel();

        // Listen for game over events
        gameModel.gameOverProperty().addListener((obs, wasGameOver, isGameOver) -> {
            if (isGameOver) {
                showGameOverScreen();
            }
        });
    }

    /**
     * Show the start screen
     */
    public void showStartScreen() {
        startScreenView = new StartScreenView(this);
        Scene scene = new Scene(startScreenView.getRoot(), 1200, 800);
        scene.getStylesheets().add(getClass().getResource("/game/gui/styles/application.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Attack on Titans - Main Menu");
        primaryStage.setResizable(true);
        // Don't force maximize - let user choose
    }

    /**
     * Start a new game with the specified mode
     */
    public void startGame(GameModel.GameMode mode) {
        try {
            gameModel.initializeGame(mode);
            showGameView();
        } catch (IOException e) {
            e.printStackTrace();
            showErrorDialog("Game Initialization Error",
                    "Failed to initialize the game: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            showErrorDialog("Game Initialization Error",
                    "Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Show the main game view
     */
    private void showGameView() {
        gameView = new GameView(gameModel, this);
        Scene scene = new Scene(gameView.getRoot(), 1400, 900);
        scene.getStylesheets().add(getClass().getResource("/game/gui/styles/application.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Attack on Titans - Game");
        primaryStage.setResizable(true);
        // Let user control maximize state

        // Force initial display update to ensure all values are shown correctly
        gameView.updateDisplay();
    }

    /**
     * Show the game over screen
     */
    private void showGameOverScreen() {
        gameOverView = new GameOverView(gameModel.getScore(), this);
        Scene scene = new Scene(gameOverView.getRoot(), 800, 600);
        scene.getStylesheets().add(getClass().getResource("/game/gui/styles/application.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Attack on Titans - Game Over");
        primaryStage.setResizable(true);
        // Let user control maximize state
    }

    /**
     * Handle pass turn action
     */
    public void handlePassTurn() {
        try {
            gameModel.passTurn();
            if (gameView != null) {
                gameView.updateDisplay();
            }
        } catch (Exception e) {
            showErrorDialog("Turn Error", "An error occurred while passing the turn: " + e.getMessage());
        }
    }

    /**
     * Handle weapon purchase
     */
    public void handleWeaponPurchase(int weaponCode, Lane lane) {
        try {
            gameModel.purchaseWeapon(weaponCode, lane);

            if (gameView != null) {
                gameView.updateDisplay();
            }
        } catch (InsufficientResourcesException e) {
            showErrorDialog("Insufficient Resources",
                    "You don't have enough resources to purchase this weapon. " +
                            "Resources available: " + e.getResourcesProvided());
        } catch (InvalidLaneException e) {
            showErrorDialog("Invalid Lane",
                    "Cannot purchase weapon for this lane: " + e.getMessage());
        } catch (Exception e) {
            showErrorDialog("Purchase Error",
                    "An error occurred while purchasing the weapon: " + e.getMessage());
        }
    }

    /**
     * Handle lane selection
     */
    public void handleLaneSelection(Lane lane) {
        gameModel.setSelectedLane(lane);

        if (gameView != null) {
            gameView.updateLaneSelection();
        }
    }

    /**
     * Show error dialog
     */
    private void showErrorDialog(String title, String message) {
        // Use custom dialog to avoid JavaFX Alert issues
        SimpleErrorDialog.showError(title, message);
    }

    /**
     * Return to start screen
     */
    public void returnToStartScreen() {
        showStartScreen();
    }

    /**
     * Get the game model
     */
    public GameModel getGameModel() {
        return gameModel;
    }

    /**
     * Get the primary stage
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Clean up resources
     */
    public void cleanup() {
        // Clean up resources if needed
    }
}
