package game.gui.view;

import game.gui.controller.GameController;
import game.gui.model.GameModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/**
 * Start screen view with game mode selection and instructions
 */
public class StartScreenView {

    private final GameController controller;
    private BorderPane root;

    public StartScreenView(GameController controller) {
        this.controller = controller;
        initializeView();
    }

    private void initializeView() {
        root = new BorderPane();
        root.getStyleClass().add("start-screen");

        // Title
        Label titleLabel = new Label("ATTACK ON TITANS");
        titleLabel.getStyleClass().add("title");

        Label subtitleLabel = new Label("Tower Defense Strategy Game");
        subtitleLabel.getStyleClass().add("subtitle");

        VBox titleBox = new VBox(15, titleLabel, subtitleLabel);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(40));

        // Game mode selection
        Label modeLabel = new Label("Choose Your Battle:");
        modeLabel.setFont(Font.font("System", FontWeight.BOLD, 20));
        modeLabel.getStyleClass().add("subtitle");

        Button easyButton = new Button("EASY MODE");
        easyButton.getStyleClass().add("mode-button");
        easyButton.setOnAction(e -> {
            controller.startGame(GameModel.GameMode.EASY);
        });

        Button hardButton = new Button("HARD MODE");
        hardButton.getStyleClass().add("mode-button");
        hardButton.setOnAction(e -> {
            controller.startGame(GameModel.GameMode.HARD);
        });

        // Mode descriptions
        VBox easyDescription = createModeDescription("Easy Mode",
                "3 Defensive Lanes\n250 Resources per Lane\nGradual Difficulty Increase\nPerfect for Beginners");

        VBox hardDescription = createModeDescription("Hard Mode",
                "5 Defensive Lanes\n125 Resources per Lane\nIntense Challenge\nFor Experienced Players");

        HBox modeSelection = new HBox(40);
        modeSelection.setAlignment(Pos.CENTER);

        VBox easyBox = new VBox(15, easyButton, easyDescription);
        easyBox.setAlignment(Pos.CENTER);

        VBox hardBox = new VBox(15, hardButton, hardDescription);
        hardBox.setAlignment(Pos.CENTER);

        modeSelection.getChildren().addAll(easyBox, hardBox);

        // Instructions button
        Button instructionsButton = new Button("How to Play");
        instructionsButton.getStyleClass().add("instructions-button");
        instructionsButton.setOnAction(e -> {
            showInstructions();
        });

        VBox modeBox = new VBox(25, modeLabel, modeSelection, instructionsButton);
        modeBox.setAlignment(Pos.CENTER);
        modeBox.setPadding(new Insets(30));

        // Layout
        VBox centerContent = new VBox(40, titleBox, modeBox);
        centerContent.setAlignment(Pos.CENTER);

        // Footer
        Label footerLabel = new Label("Defend humanity's last stronghold against the Titan invasion!");
        footerLabel.getStyleClass().add("subtitle");
        footerLabel.setFont(Font.font("System", FontWeight.NORMAL, 14));

        VBox footer = new VBox(footerLabel);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(20));

        root.setCenter(centerContent);
        root.setBottom(footer);
    }

    private VBox createModeDescription(String title, String description) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        titleLabel.getStyleClass().add("subtitle");

        Text descText = new Text(description);
        descText.setFont(Font.font("System", 13));
        descText.getStyleClass().add("mode-description");

        VBox box = new VBox(10, titleLabel, descText);
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("mode-info");
        box.setPadding(new Insets(20));
        box.setMaxWidth(250);

        return box;
    }

    private void showInstructions() {
        InstructionsView instructionsView = new InstructionsView();
        instructionsView.show(controller.getPrimaryStage());
    }

    public BorderPane getRoot() {
        return root;
    }
}
