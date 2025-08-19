package game.gui.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * Comprehensive instructions dialog with modern styling
 */
public class InstructionsView {

        private Stage instructionsStage;

        public void show(Stage parentStage) {
                instructionsStage = new Stage();
                instructionsStage.initModality(Modality.APPLICATION_MODAL);
                instructionsStage.initOwner(parentStage);
                instructionsStage.initStyle(StageStyle.DECORATED);
                instructionsStage.setTitle("How to Play - Attack on Titans");
                instructionsStage.setResizable(false);

                VBox root = createInstructionsContent();
                Scene scene = new Scene(root, 700, 600);
                scene.getStylesheets().add(getClass().getResource("/game/gui/styles/application.css").toExternalForm());

                instructionsStage.setScene(scene);
                instructionsStage.showAndWait();
        }

        private VBox createInstructionsContent() {
                VBox root = new VBox(20);
                root.getStyleClass().add("instructions-dialog");
                root.setPadding(new Insets(25));
                root.setAlignment(Pos.TOP_CENTER);

                // Title
                Label titleLabel = new Label("HOW TO PLAY");
                titleLabel.getStyleClass().add("instructions-title");
                titleLabel.setAlignment(Pos.CENTER);

                // Create scrollable content
                VBox contentBox = new VBox(15);
                contentBox.setPadding(new Insets(10));

                // Game Objective
                contentBox.getChildren().add(createSection("OBJECTIVE",
                                "Defend your walls from approaching Titans by strategically purchasing and placing weapons in your lanes. "
                                                +
                                                "Survive as long as possible and achieve the highest score!"));

                // Getting Started
                contentBox.getChildren().add(createSection("GETTING STARTED",
                                "1. Choose your difficulty: Easy Mode (3 lanes, 250 resources each) or Hard Mode (5 lanes, 125 resources each)\n"
                                                +
                                                "2. Each lane has a wall that Titans will try to destroy\n" +
                                                "3. You start with resources that you can spend on weapons\n" +
                                                "4. Your goal is to prevent all walls from being destroyed"));

                // How to Play
                contentBox.getChildren().add(createSection("HOW TO PLAY",
                                "• SELECT A LANE: Click 'Select Lane' button on any active lane (highlighted in blue)\n"
                                                +
                                                "• BUY WEAPONS: Choose weapons from the shop on the right side\n" +
                                                "• PASS TURN: Click 'Pass Turn' to progress the game and see Titans move\n"
                                                +
                                                "• MONITOR: Watch Titan movements, wall health, and danger levels\n" +
                                                "• EARN RESOURCES: Defeat Titans to gain more resources for purchasing weapons"));

                // Titans Guide
                contentBox.getChildren().add(createSection("TITANS GUIDE",
                                "PURE TITAN: Basic Titan with standard abilities\n" +
                                                "ABNORMAL TITAN: Attacks twice if the first attack doesn't kill the target\n"
                                                +
                                                "ARMORED TITAN: Takes only 25% damage (75% damage reduction)\n" +
                                                "COLOSSAL TITAN: Accelerates each turn, speed increases by 1"));

                // Weapons Guide
                contentBox.getChildren().add(createSection("WEAPONS GUIDE",
                                "PIERCING CANNON: Attacks up to 5 closest Titans in the lane\n" +
                                                "SNIPER CANNON: High-precision single target attacks\n" +
                                                "VOLLEY SPREAD CANNON: Area attack within specified range\n" +
                                                "WALL TRAP: Only attacks Titans that have reached the wall (distance = 0)"));

                // Game Phases
                contentBox.getChildren().add(createSection("GAME PHASES",
                                "EARLY PHASE (Turns 1-14): Easier Titan waves, good time to build defenses\n" +
                                                "INTENSE PHASE (Turns 15-29): More challenging Titan combinations\n" +
                                                "GRUMBLING PHASE (Turn 30+): Colossal Titans dominate, Titans per turn doubles every 5 turns"));

                // Visual Guide
                contentBox.getChildren().add(createSection("VISUAL GUIDE",
                                "• TITANS:\n" +
                                                "  P = Pure Titan (Blue) - Basic enemy\n" +
                                                "  A = Abnormal Titan (Purple) - Fast and unpredictable\n" +
                                                "  R = Armored Titan (Gray) - High defense\n" +
                                                "  C = Colossal Titan (Red) - Massive damage\n" +
                                                "  Health bars show titan condition (Green/Yellow/Red)\n\n" +
                                                "• WEAPONS:\n" +
                                                "  [P] = Piercing Cannon (Green) - Penetrates multiple targets\n" +
                                                "  [S] = Sniper Cannon (Blue) - Long range precision\n" +
                                                "  [V] = Volley Spread (Orange) - Area damage\n" +
                                                "  [T] = Wall Trap (Purple) - Defends at wall\n\n" +
                                                "• SELECTED LANE: Highlighted with blue border\n" +
                                                "• WALL HEALTH: Green = Healthy, Orange = Damaged, Red = Critical\n" +
                                                "• DANGER LEVEL: Shows how threatening the lane is"));

                // Tips and Strategy
                contentBox.getChildren().add(createSection("TIPS & STRATEGY",
                                "• Monitor each lane's danger level - focus on the most threatened lanes\n" +
                                                "• Different weapons are effective against different Titan types\n" +
                                                "• Use Piercing Cannons [P] for groups of weak Titans\n" +
                                                "• Use Sniper Cannons [S] for high-value targets at distance\n" +
                                                "• Use Volley Spread [V] for area damage against clusters\n" +
                                                "• Place Wall Traps [T] as last line of defense\n" +
                                                "• Plan your purchases carefully - resources are limited"));

                ScrollPane scrollPane = new ScrollPane(contentBox);
                scrollPane.setFitToWidth(true);
                scrollPane.setPrefHeight(450);
                scrollPane.getStyleClass().add("weapons-scroll");

                // Close button
                Button closeButton = new Button("Got it! Let's Play!");
                closeButton.getStyleClass().add("control-button");
                closeButton.setOnAction(e -> instructionsStage.close());

                HBox buttonBox = new HBox();
                buttonBox.setAlignment(Pos.CENTER);
                buttonBox.getChildren().add(closeButton);

                root.getChildren().addAll(titleLabel, scrollPane, buttonBox);
                return root;
        }

        private VBox createSection(String title, String content) {
                VBox section = new VBox(8);

                Label titleLabel = new Label(title);
                titleLabel.getStyleClass().add("instructions-section");
                titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));

                Text contentText = new Text(content);
                contentText.getStyleClass().add("instructions-text");
                contentText.setTextAlignment(TextAlignment.LEFT);
                contentText.setWrappingWidth(620);
                contentText.setFont(Font.font("System", 13));

                section.getChildren().addAll(titleLabel, contentText);
                return section;
        }
}
