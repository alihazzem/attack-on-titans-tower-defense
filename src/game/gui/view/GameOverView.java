package game.gui.view;

import game.gui.controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Game over screen showing final score and options to restart
 */
public class GameOverView {
    
    private final int finalScore;
    private final GameController controller;
    private VBox root;
    
    public GameOverView(int finalScore, GameController controller) {
        this.finalScore = finalScore;
        this.controller = controller;
        initializeView();
    }
    
    private void initializeView() {
        root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.getStyleClass().add("game-over-screen");
        
        // Game Over title
        Label gameOverLabel = new Label("GAME OVER");
        gameOverLabel.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        gameOverLabel.getStyleClass().add("game-over-title");
        
        // Defeat message
        Label defeatLabel = new Label("All your walls have been destroyed!");
        defeatLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 18));
        defeatLabel.getStyleClass().add("defeat-message");
        
        // Final score
        Label scoreLabel = new Label("Final Score: " + finalScore);
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        scoreLabel.getStyleClass().add("final-score");
        
        // Performance message
        Label performanceLabel = new Label(getPerformanceMessage(finalScore));
        performanceLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 16));
        performanceLabel.getStyleClass().add("performance-message");
        
        // Return button
        Button returnButton = new Button("Return to Start Screen");
        returnButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        returnButton.getStyleClass().add("return-button");
        returnButton.setOnAction(e -> controller.returnToStartScreen());
        
        root.getChildren().addAll(
            gameOverLabel,
            defeatLabel,
            scoreLabel,
            performanceLabel,
            returnButton
        );
    }
    
    private String getPerformanceMessage(int score) {
        if (score >= 1000) {
            return "Outstanding! You're a true defender of humanity!";
        } else if (score >= 500) {
            return "Excellent defense! The Survey Corps would be proud!";
        } else if (score >= 250) {
            return "Good effort! You held the line as long as you could!";
        } else if (score >= 100) {
            return "Not bad for a recruit! Keep training!";
        } else {
            return "The titans were too strong this time. Try again!";
        }
    }
    
    public VBox getRoot() {
        return root;
    }
}
