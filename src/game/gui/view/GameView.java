package game.gui.view;

import java.util.ArrayList;
import java.util.List;

import game.engine.lanes.Lane;
import game.gui.controller.GameController;
import game.gui.model.GameModel;
import game.gui.view.components.LaneView;
import game.gui.view.components.WeaponShopView;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Main game view showing the complete game interface
 */
public class GameView {

    private final GameModel gameModel;
    private final GameController controller;
    private BorderPane root;

    // UI Components
    private Label scoreLabel;
    private Label turnsLabel;
    private Label phaseLabel;
    private Label resourcesLabel;
    private Label selectedLaneLabel;
    private Button passTurnButton;

    // Game components
    private WeaponShopView weaponShopView;
    private VBox lanesContainer;
    private List<LaneView> laneViews;

    public GameView(GameModel gameModel, GameController controller) {
        this.gameModel = gameModel;
        this.controller = controller;
        this.laneViews = new ArrayList<>();
        initializeView();
        bindProperties();
    }

    private void initializeView() {
        root = new BorderPane();
        root.getStyleClass().add("game-view");

        // Create top panel with game info
        VBox topPanel = createTopPanel();

        // Create center panel with lanes
        VBox centerPanel = createCenterPanel();

        // Create right panel with weapon shop
        VBox rightPanel = createRightPanel();

        root.setTop(topPanel);
        root.setCenter(centerPanel);
        root.setRight(rightPanel);
    }

    private VBox createTopPanel() {
        // Game status info
        scoreLabel = new Label("Score: 0");
        scoreLabel.getStyleClass().add("game-info");
        scoreLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        turnsLabel = new Label("Turn: 1");
        turnsLabel.getStyleClass().add("game-info");
        turnsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        phaseLabel = new Label("Phase: EARLY");
        phaseLabel.getStyleClass().add("game-info");
        phaseLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        resourcesLabel = new Label("Resources: 0");
        resourcesLabel.getStyleClass().add("game-info");
        resourcesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        HBox gameInfoBox = new HBox(30, scoreLabel, turnsLabel, phaseLabel, resourcesLabel);
        gameInfoBox.setAlignment(Pos.CENTER);
        gameInfoBox.setPadding(new Insets(10));
        gameInfoBox.getStyleClass().add("game-info-panel");

        // Control buttons
        passTurnButton = new Button("Pass Turn");
        passTurnButton.getStyleClass().add("control-button");
        passTurnButton.setOnAction(e -> controller.handlePassTurn());

        Button returnButton = new Button("Return to Start");
        returnButton.getStyleClass().add("control-button");
        returnButton.setOnAction(e -> controller.returnToStartScreen());

        HBox controlsBox = new HBox(20, passTurnButton, returnButton);
        controlsBox.setAlignment(Pos.CENTER);
        controlsBox.setPadding(new Insets(10));

        // Selected lane info
        selectedLaneLabel = new Label("No lane selected");
        selectedLaneLabel.getStyleClass().add("selected-lane-info");
        selectedLaneLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        VBox topPanel = new VBox(10);
        topPanel.getChildren().addAll(gameInfoBox, controlsBox, selectedLaneLabel);
        topPanel.setPadding(new Insets(10));
        topPanel.getStyleClass().add("top-panel");

        return topPanel;
    }

    private VBox createCenterPanel() {
        Label lanesTitle = new Label("Battle Lanes");
        lanesTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        lanesTitle.getStyleClass().add("section-title");

        lanesContainer = new VBox(10);
        lanesContainer.setPadding(new Insets(10));
        lanesContainer.getStyleClass().add("lanes-container");

        // Create lane views
        createLaneViews();

        // Create scrollable container for lanes
        ScrollPane lanesScrollPane = new ScrollPane(lanesContainer);
        lanesScrollPane.setFitToWidth(true);
        lanesScrollPane.setPrefHeight(600);
        lanesScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        lanesScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        lanesScrollPane.getStyleClass().add("lanes-scroll");

        VBox centerPanel = new VBox(10, lanesTitle, lanesScrollPane);
        centerPanel.setPadding(new Insets(10));

        return centerPanel;
    }

    private VBox createRightPanel() {
        Label shopTitle = new Label("Weapon Shop");
        shopTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        shopTitle.getStyleClass().add("section-title");

        weaponShopView = new WeaponShopView(gameModel, controller);

        VBox rightPanel = new VBox(10, shopTitle, new Separator(), weaponShopView.getRoot());
        rightPanel.setPadding(new Insets(10));
        rightPanel.getStyleClass().add("weapon-shop-panel");
        rightPanel.setMinWidth(350);
        rightPanel.setMaxWidth(350);

        // Make sure weapon shop is updated when view is created
        weaponShopView.updateDisplay();

        return rightPanel;
    }

    private void createLaneViews() {
        laneViews.clear();
        lanesContainer.getChildren().clear();

        if (gameModel.getBattle() != null) {
            for (Lane lane : gameModel.getBattle().getOriginalLanes()) {
                LaneView laneView = new LaneView(lane, gameModel, controller);
                laneViews.add(laneView);
                lanesContainer.getChildren().add(laneView.getRoot());
            }
        }
    }

    private void bindProperties() {
        // Set initial values immediately
        scoreLabel.setText("Score: " + gameModel.getScore());
        turnsLabel.setText("Turn: " + gameModel.getNumberOfTurns());
        phaseLabel.setText("Phase: " + gameModel.getBattlePhase());
        resourcesLabel.setText("Resources: " + gameModel.getResourcesGathered());

        // Bind game info labels to model properties for future updates
        gameModel.scoreProperty().addListener((obs, oldVal, newVal) -> {
            scoreLabel.setText("Score: " + newVal);
        });

        gameModel.numberOfTurnsProperty().addListener((obs, oldVal, newVal) -> {
            turnsLabel.setText("Turn: " + newVal);
        });

        gameModel.battlePhaseProperty().addListener((obs, oldVal, newVal) -> {
            phaseLabel.setText("Phase: " + newVal);
        });

        gameModel.resourcesGatheredProperty().addListener((obs, oldVal, newVal) -> {
            resourcesLabel.setText("Resources: " + newVal);
        });

        gameModel.selectedLaneProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                int laneIndex = gameModel.getBattle().getOriginalLanes().indexOf(newVal) + 1;
                selectedLaneLabel.setText("Selected Lane: " + laneIndex +
                        " (Wall Health: " + newVal.getLaneWall().getCurrentHealth() +
                        ", Danger: " + newVal.getDangerLevel() + ")");
            } else {
                selectedLaneLabel.setText("No lane selected");
            }
        });

        // Disable pass turn button when game is over
        gameModel.gameOverProperty().addListener((obs, oldVal, newVal) -> passTurnButton.setDisable(newVal));
    }

    /**
     * Update the entire display
     */
    public void updateDisplay() {
        // Update all lane views
        for (int i = 0; i < laneViews.size(); i++) {
            LaneView laneView = laneViews.get(i);
            laneView.updateDisplay();
        }

        // Update weapon shop
        weaponShopView.updateDisplay();

        // Force refresh of game info labels
        scoreLabel.setText("Score: " + gameModel.getScore());
        turnsLabel.setText("Turn: " + gameModel.getNumberOfTurns());
        phaseLabel.setText("Phase: " + gameModel.getBattlePhase());
        resourcesLabel.setText("Resources: " + gameModel.getResourcesGathered());
    }

    /**
     * Update lane selection highlighting
     */
    public void updateLaneSelection() {
        Lane selectedLane = gameModel.getSelectedLane();
        for (LaneView laneView : laneViews) {
            laneView.setSelected(laneView.getLane() == selectedLane);
        }
    }

    public BorderPane getRoot() {
        return root;
    }
}
