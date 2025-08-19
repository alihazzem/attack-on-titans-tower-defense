package game.gui.view.components;

import java.util.PriorityQueue;

import game.engine.lanes.Lane;
import game.engine.titans.AbnormalTitan;
import game.engine.titans.ArmoredTitan;
import game.engine.titans.ColossalTitan;
import game.engine.titans.PureTitan;
import game.engine.titans.Titan;
import game.engine.weapons.PiercingCannon;
import game.engine.weapons.SniperCannon;
import game.engine.weapons.VolleySpreadCannon;
import game.engine.weapons.WallTrap;
import game.engine.weapons.Weapon;
import game.gui.controller.GameController;
import game.gui.model.GameModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Visual representation of a single lane showing wall, titans, and weapons
 */
public class LaneView {

    private final Lane lane;
    private final GameModel gameModel;
    private final GameController controller;
    private BorderPane root;

    // UI Components
    private Label wallHealthLabel;
    private Label dangerLevelLabel;
    private GridPane laneGrid;
    private VBox weaponsBox;
    private Button selectLaneButton;

    // Grid dimensions
    private static final int GRID_WIDTH = 20;
    private static final int GRID_HEIGHT = 3;
    private static final int CELL_SIZE = 25;

    public LaneView(Lane lane, GameModel gameModel, GameController controller) {
        this.lane = lane;
        this.gameModel = gameModel;
        this.controller = controller;
        initializeView();
    }

    private void initializeView() {
        root = new BorderPane();
        root.getStyleClass().add("lane-view");
        root.setPadding(new Insets(5));

        // Lane info panel
        VBox laneInfo = createLaneInfoPanel();

        // Lane grid for titans
        laneGrid = createLaneGrid();

        // Weapons panel
        weaponsBox = createWeaponsPanel();

        root.setLeft(laneInfo);
        root.setCenter(laneGrid);
        root.setRight(weaponsBox);

        updateDisplay();
    }

    private VBox createLaneInfoPanel() {
        int laneIndex = gameModel.getBattle().getOriginalLanes().indexOf(lane) + 1;
        Label laneLabel = new Label("Lane " + laneIndex);
        laneLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));

        wallHealthLabel = new Label("Wall: " + lane.getLaneWall().getCurrentHealth());
        wallHealthLabel.getStyleClass().add("wall-health");

        dangerLevelLabel = new Label("Danger: " + lane.getDangerLevel());
        dangerLevelLabel.getStyleClass().add("danger-level");

        selectLaneButton = new Button("Select Lane");
        selectLaneButton.getStyleClass().add("select-lane-button");
        selectLaneButton.setOnAction(e -> controller.handleLaneSelection(lane));

        VBox infoPanel = new VBox(5);
        infoPanel.getChildren().addAll(laneLabel, wallHealthLabel, dangerLevelLabel, selectLaneButton);
        infoPanel.setAlignment(Pos.CENTER_LEFT);
        infoPanel.setPadding(new Insets(5));
        infoPanel.setMinWidth(100);

        return infoPanel;
    }

    private GridPane createLaneGrid() {
        GridPane grid = new GridPane();
        grid.getStyleClass().add("lane-grid");
        grid.setHgap(1);
        grid.setVgap(1);
        grid.setPadding(new Insets(5));

        // Initialize grid cells with modern colors
        for (int row = 0; row < GRID_HEIGHT; row++) {
            for (int col = 0; col < GRID_WIDTH; col++) {
                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);
                cell.setFill(Color.web("#F5F5F5")); // Light gray
                cell.setStroke(Color.web("#E0E0E0")); // Lighter border
                cell.setStrokeWidth(0.5);
                grid.add(cell, col, row);
            }
        }

        // Add wall at the left end with modern styling
        Rectangle wall = new Rectangle(CELL_SIZE, GRID_HEIGHT * CELL_SIZE + (GRID_HEIGHT - 1));
        wall.setFill(Color.web("#8D6E63")); // Modern brown
        wall.setStroke(Color.web("#5D4037")); // Darker brown
        wall.setStrokeWidth(3);
        grid.add(wall, 0, 0, 1, GRID_HEIGHT);

        return grid;
    }

    private VBox createWeaponsPanel() {
        Label weaponsLabel = new Label("Weapons:");
        weaponsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        VBox weaponsPanel = new VBox(5);
        weaponsPanel.getChildren().add(weaponsLabel);
        weaponsPanel.setAlignment(Pos.TOP_LEFT);
        weaponsPanel.setPadding(new Insets(5));
        weaponsPanel.setMinWidth(120);
        weaponsPanel.getStyleClass().add("weapons-panel");

        return weaponsPanel;
    }

    /**
     * Update the display with current lane state
     */
    public void updateDisplay() {
        updateLaneInfo();
        updateTitansDisplay();
        updateWeaponsDisplay();
    }

    private void updateLaneInfo() {
        wallHealthLabel.setText("Wall: " + lane.getLaneWall().getCurrentHealth());
        dangerLevelLabel.setText("Danger: " + lane.getDangerLevel());

        // Update wall health color with modern colors
        double healthPercent = (double) lane.getLaneWall().getCurrentHealth() / lane.getLaneWall().getBaseHealth();
        if (healthPercent > 0.7) {
            wallHealthLabel.setTextFill(Color.web("#4CAF50")); // Modern green
        } else if (healthPercent > 0.3) {
            wallHealthLabel.setTextFill(Color.web("#FF9800")); // Modern orange
        } else {
            wallHealthLabel.setTextFill(Color.web("#F44336")); // Modern red
        }

        // Update danger level color with modern colors
        if (lane.getDangerLevel() > 50) {
            dangerLevelLabel.setTextFill(Color.web("#F44336")); // Modern red
        } else if (lane.getDangerLevel() > 20) {
            dangerLevelLabel.setTextFill(Color.web("#FF9800")); // Modern orange
        } else {
            dangerLevelLabel.setTextFill(Color.web("#4CAF50")); // Modern green
        }

        // Disable select button for lost lanes
        selectLaneButton.setDisable(lane.isLaneLost());
        if (lane.isLaneLost()) {
            root.getStyleClass().add("lost-lane");
        } else {
            root.getStyleClass().remove("lost-lane");
        }
    }

    private void updateTitansDisplay() {
        // Clear existing titans from grid
        laneGrid.getChildren()
                .removeIf(node -> GridPane.getColumnIndex(node) != null && GridPane.getColumnIndex(node) > 0 &&
                        (node instanceof Circle || node instanceof StackPane));

        // Add current titans
        PriorityQueue<Titan> titans = new PriorityQueue<>(lane.getTitans());
        int row = 1; // Center row for titans

        while (!titans.isEmpty() && row < GRID_HEIGHT) {
            Titan titan = titans.poll();
            int distance = titan.getDistance();

            // Convert distance to grid position (distance 0 = column 1, max distance =
            // column 19)
            int maxDistance = gameModel.getCurrentMode().getTitanSpawnDistance();
            int col = Math.max(1, Math.min(GRID_WIDTH - 1,
                    GRID_WIDTH - 1 - (distance * (GRID_WIDTH - 2) / maxDistance)));

            StackPane titanDisplay = createTitanCircle(titan);
            laneGrid.add(titanDisplay, col, row);

            row++;
            if (row >= GRID_HEIGHT)
                row = 1; // Wrap to next row if needed
        }
    }

    private StackPane createTitanCircle(Titan titan) {
        StackPane titanStack = new StackPane();
        titanStack.setPrefSize(CELL_SIZE - 2, CELL_SIZE - 2);

        Circle circle = new Circle(CELL_SIZE / 3);
        String titanType = "?";

        // Set color, size, and type based on titan type
        if (titan instanceof PureTitan) {
            circle.setFill(Color.web("#1976D2")); // Darker blue for contrast
            circle.setRadius(CELL_SIZE / 4);
            titanType = "P";
        } else if (titan instanceof AbnormalTitan) {
            circle.setFill(Color.web("#7B1FA2")); // Darker purple
            circle.setRadius(CELL_SIZE / 3);
            titanType = "A";
        } else if (titan instanceof ArmoredTitan) {
            circle.setFill(Color.web("#455A64")); // Darker blue-gray
            circle.setRadius(CELL_SIZE / 3);
            titanType = "R";
        } else if (titan instanceof ColossalTitan) {
            circle.setFill(Color.web("#C62828")); // Darker red
            circle.setRadius(CELL_SIZE / 2.5);
            titanType = "C";
        }

        circle.setStroke(Color.WHITE);
        circle.setStrokeWidth(2);

        // Add type label
        Label typeLabel = new Label(titanType);
        typeLabel.setTextFill(Color.WHITE);
        typeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 8));

        // Add health indicator
        double healthPercent = (double) titan.getCurrentHealth() / titan.getBaseHealth();
        Rectangle healthBar = new Rectangle(CELL_SIZE - 6, 2);
        healthBar.setWidth((CELL_SIZE - 6) * healthPercent);
        healthBar.setFill(healthPercent > 0.6 ? Color.LIME : healthPercent > 0.3 ? Color.YELLOW : Color.RED);
        healthBar.setTranslateY(CELL_SIZE / 3.5);

        titanStack.getChildren().addAll(circle, typeLabel, healthBar);
        return titanStack;
    }

    private void updateWeaponsDisplay() {
        // Clear existing weapons and "No weapons deployed" messages (keep only the
        // "Weapons:" label)
        weaponsBox.getChildren().removeIf(node -> {
            if (node instanceof Label) {
                String text = ((Label) node).getText();
                if (text.equals("Weapons:")) {
                    return false; // Keep the "Weapons:" label
                } else if (text.equals("[ ] No weapons deployed")) {
                    return true; // Remove "No weapons deployed" messages
                }
            }
            // Remove weapon items (HBox containers)
            return true;
        });

        // Add current weapons with better visual representation
        for (int i = 0; i < lane.getWeapons().size(); i++) {
            Weapon weapon = lane.getWeapons().get(i);

            HBox weaponBox = new HBox(5);
            weaponBox.setAlignment(Pos.CENTER_LEFT);
            weaponBox.getStyleClass().add("weapon-item");

            // Weapon icon/symbol
            Label weaponIcon = new Label(getWeaponIcon(weapon));
            weaponIcon.setFont(Font.font("Arial", FontWeight.BOLD, 12));
            weaponIcon.setTextFill(getWeaponColor(weapon));
            weaponIcon.setMinWidth(20);

            // Weapon info
            Label weaponInfo = new Label(getWeaponDisplayName(weapon));
            weaponInfo.setFont(Font.font("Arial", 9));
            weaponInfo.setTextFill(Color.web("#e0e0e0"));

            weaponBox.getChildren().addAll(weaponIcon, weaponInfo);
            weaponsBox.getChildren().add(weaponBox);
        }

        // Only show "No weapons deployed" if there are actually no weapons
        if (lane.getWeapons().isEmpty()) {
            Label noWeaponsLabel = new Label("[ ] No weapons deployed");
            noWeaponsLabel.getStyleClass().add("no-weapons");
            noWeaponsLabel.setFont(Font.font("Arial", 10));
            noWeaponsLabel.setTextFill(Color.web("#888888"));
            weaponsBox.getChildren().add(noWeaponsLabel);
        }
    }

    private String getWeaponDisplayName(Weapon weapon) {
        if (weapon instanceof PiercingCannon) {
            return "Piercing Cannon (" + weapon.getDamage() + ")";
        } else if (weapon instanceof SniperCannon) {
            return "Sniper Cannon (" + weapon.getDamage() + ")";
        } else if (weapon instanceof VolleySpreadCannon) {
            VolleySpreadCannon vsc = (VolleySpreadCannon) weapon;
            return "Volley Cannon (" + weapon.getDamage() + ", " +
                    vsc.getMinRange() + "-" + vsc.getMaxRange() + ")";
        } else if (weapon instanceof WallTrap) {
            return "Wall Trap (" + weapon.getDamage() + ")";
        }
        return "Unknown Weapon";
    }

    private String getWeaponIcon(Weapon weapon) {
        if (weapon instanceof PiercingCannon) {
            return "[P]"; // Piercing
        } else if (weapon instanceof SniperCannon) {
            return "[S]"; // Sniper
        } else if (weapon instanceof VolleySpreadCannon) {
            return "[V]"; // Volley
        } else if (weapon instanceof WallTrap) {
            return "[T]"; // Trap
        }
        return "[W]"; // Default weapon
    }

    private Color getWeaponColor(Weapon weapon) {
        if (weapon instanceof PiercingCannon) {
            return Color.web("#4CAF50"); // Green
        } else if (weapon instanceof SniperCannon) {
            return Color.web("#2196F3"); // Blue
        } else if (weapon instanceof VolleySpreadCannon) {
            return Color.web("#FF9800"); // Orange
        } else if (weapon instanceof WallTrap) {
            return Color.web("#9C27B0"); // Purple
        }
        return Color.web("#607D8B"); // Default gray
    }

    /**
     * Set the selection state of this lane
     */
    public void setSelected(boolean selected) {
        if (selected) {
            root.getStyleClass().add("selected-lane");
        } else {
            root.getStyleClass().remove("selected-lane");
        }
    }

    public Lane getLane() {
        return lane;
    }

    public BorderPane getRoot() {
        return root;
    }
}
