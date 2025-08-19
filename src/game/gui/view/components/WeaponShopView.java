package game.gui.view.components;

import java.util.Map;

import game.engine.weapons.WeaponRegistry;
import game.gui.controller.GameController;
import game.gui.model.GameModel;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Weapon shop component showing available weapons and purchase options
 */
public class WeaponShopView {

    private final GameModel gameModel;
    private final GameController controller;
    private VBox root;
    private VBox weaponsContainer;

    public WeaponShopView(GameModel gameModel, GameController controller) {
        this.gameModel = gameModel;
        this.controller = controller;
        initializeView();
        updateDisplay();
    }

    private void initializeView() {
        root = new VBox(10);
        root.getStyleClass().add("weapon-shop");
        root.setPadding(new Insets(10));

        // Instructions
        Label instructionLabel = new Label("Select a lane first, then purchase weapons:");
        instructionLabel.setFont(Font.font("System", FontWeight.BOLD, 13));
        instructionLabel.getStyleClass().add("shop-instruction");
        instructionLabel.setWrapText(true);

        // Weapons container
        weaponsContainer = new VBox(5);
        weaponsContainer.getStyleClass().add("weapons-container");

        ScrollPane scrollPane = new ScrollPane(weaponsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setMaxHeight(400);
        scrollPane.getStyleClass().add("weapons-scroll");

        root.getChildren().addAll(instructionLabel, scrollPane);
    }

    /**
     * Update the weapon shop display
     */
    public void updateDisplay() {
        weaponsContainer.getChildren().clear();

        Map<Integer, WeaponRegistry> weaponShop = gameModel.getWeaponShop();

        if (weaponShop.isEmpty()) {
            Label noWeaponsLabel = new Label("No weapons available - check data loading");
            noWeaponsLabel.getStyleClass().add("weapon-description");
            weaponsContainer.getChildren().add(noWeaponsLabel);
        } else {
            for (Map.Entry<Integer, WeaponRegistry> entry : weaponShop.entrySet()) {
                WeaponRegistry weapon = entry.getValue();
                VBox weaponItem = createWeaponItem(weapon);
                weaponsContainer.getChildren().add(weaponItem);
            }
        }
    }

    private VBox createWeaponItem(WeaponRegistry weapon) {
        VBox weaponBox = new VBox(8);
        weaponBox.getStyleClass().add("weapon-item-shop");
        weaponBox.setPadding(new Insets(15));

        // Weapon name
        Label nameLabel = new Label(weapon.getName());
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        nameLabel.getStyleClass().add("weapon-name");

        // Weapon type
        Label typeLabel = new Label("Type: " + getWeaponTypeName(weapon.getCode()));
        typeLabel.setFont(Font.font("Arial", 12));
        typeLabel.getStyleClass().add("weapon-type");

        // Weapon stats
        Label priceLabel = new Label("Price: " + weapon.getPrice() + " resources");
        priceLabel.setFont(Font.font("Arial", 11));
        priceLabel.getStyleClass().add("weapon-price");

        Label damageLabel = new Label("Damage: " + weapon.getDamage());
        damageLabel.setFont(Font.font("Arial", 11));
        damageLabel.getStyleClass().add("weapon-damage");

        VBox statsBox = new VBox(2, priceLabel, damageLabel);

        // Add range info for VolleySpreadCannon
        if (weapon.getCode() == 3) {
            Label rangeLabel = new Label("Range: " + weapon.getMinRange() + "-" + weapon.getMaxRange());
            rangeLabel.setFont(Font.font("Arial", 11));
            rangeLabel.getStyleClass().add("weapon-range");
            statsBox.getChildren().add(rangeLabel);
        }

        // Weapon description
        Label descriptionLabel = new Label(getWeaponDescription(weapon.getCode()));
        descriptionLabel.setFont(Font.font("Arial", 10));
        descriptionLabel.getStyleClass().add("weapon-description");
        descriptionLabel.setWrapText(true);

        // Purchase button
        Button purchaseButton = new Button("Purchase");
        purchaseButton.getStyleClass().add("purchase-button");
        purchaseButton.setOnAction(e -> handlePurchase(weapon.getCode()));

        // Disable button if insufficient resources or no lane selected
        purchaseButton.disableProperty().bind(
                gameModel.selectedLaneProperty().isNull()
                        .or(gameModel.resourcesGatheredProperty().lessThan(weapon.getPrice()))
                        .or(gameModel.gameOverProperty()));

        weaponBox.getChildren().addAll(nameLabel, typeLabel, statsBox, descriptionLabel, purchaseButton);

        return weaponBox;
    }

    private String getWeaponTypeName(int code) {
        switch (code) {
            case 1:
                return "Piercing Cannon";
            case 2:
                return "Sniper Cannon";
            case 3:
                return "Volley Spread Cannon";
            case 4:
                return "Wall Trap";
            default:
                return "Unknown";
        }
    }

    private String getWeaponDescription(int code) {
        switch (code) {
            case 1:
                return "Attacks up to 5 closest titans in the lane with piercing shots.";
            case 2:
                return "High-precision single target attacks. Perfect for eliminating priority threats.";
            case 3:
                return "Area attack weapon that targets titans within a specific range.";
            case 4:
                return "Defensive trap that only attacks titans that have reached the wall (distance = 0).";
            default:
                return "Unknown weapon type.";
        }
    }

    private void handlePurchase(int weaponCode) {
        if (gameModel.getSelectedLane() != null) {
            controller.handleWeaponPurchase(weaponCode, gameModel.getSelectedLane());
        }
    }

    public VBox getRoot() {
        return root;
    }
}
