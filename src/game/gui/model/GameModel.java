package game.gui.model;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import game.engine.Battle;
import game.engine.BattlePhase;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.TitanRegistry;
import game.engine.weapons.WeaponRegistry;
import javafx.beans.property.*;

/**
 * Model class that wraps the Battle engine and provides observable properties
 * for the GUI
 */
public class GameModel {

    public enum GameMode {
        EASY(3, 250, 15),
        HARD(5, 125, 20);

        private final int initialLanes;
        private final int initialResourcesPerLane;
        private final int titanSpawnDistance;

        GameMode(int initialLanes, int initialResourcesPerLane, int titanSpawnDistance) {
            this.initialLanes = initialLanes;
            this.initialResourcesPerLane = initialResourcesPerLane;
            this.titanSpawnDistance = titanSpawnDistance;
        }

        public int getInitialLanes() {
            return initialLanes;
        }

        public int getInitialResourcesPerLane() {
            return initialResourcesPerLane;
        }

        public int getTitanSpawnDistance() {
            return titanSpawnDistance;
        }
    }

    // Observable properties for the GUI
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final IntegerProperty numberOfTurns = new SimpleIntegerProperty(1);
    private final IntegerProperty resourcesGathered = new SimpleIntegerProperty(0);
    private final ObjectProperty<BattlePhase> battlePhase = new SimpleObjectProperty<>(BattlePhase.EARLY);
    private final BooleanProperty gameOver = new SimpleBooleanProperty(false);
    private final ObjectProperty<Lane> selectedLane = new SimpleObjectProperty<>();

    // The actual game engine
    private Battle battle;
    private GameMode currentMode;

    /**
     * Initialize a new game with the specified mode
     */
    public void initializeGame(GameMode mode) throws IOException {
        this.currentMode = mode;

        try {
            // Create new battle instance
            battle = new Battle(
                    1, // initial numberOfTurns
                    0, // initial score
                    mode.getTitanSpawnDistance(),
                    mode.getInitialLanes(),
                    mode.getInitialResourcesPerLane());

            // Manually set the initial resources to ensure they're correct
            int initialResources = mode.getInitialLanes() * mode.getInitialResourcesPerLane();
            resourcesGathered.set(initialResources);

            // Update other observable properties
            updatePropertiesFromBattle();

            // Add initial titans to make the game interesting
            battle.refillApproachingTitans();
            battle.passTurn(); // This will add some titans to lanes

        } catch (Exception e) {
            System.err.println("Error during game initialization: " + e.getMessage());
            e.printStackTrace();
            battle = null;
            throw e;
        }
    }

    /**
     * Update all observable properties from the current battle state
     */
    private void updatePropertiesFromBattle() {
        if (battle != null) {
            score.set(battle.getScore());
            numberOfTurns.set(battle.getNumberOfTurns());
            resourcesGathered.set(battle.getResourcesGathered());
            battlePhase.set(battle.getBattlePhase());
            gameOver.set(battle.isGameOver());
        }
    }

    /**
     * Pass the current turn
     */
    public void passTurn() {
        if (battle != null && !battle.isGameOver()) {
            battle.passTurn();
            updatePropertiesFromBattle();
        }
    }

    /**
     * Purchase a weapon for the specified lane
     */
    public void purchaseWeapon(int weaponCode, Lane lane) throws InsufficientResourcesException, InvalidLaneException {
        if (battle != null && !battle.isGameOver()) {
            battle.purchaseWeapon(weaponCode, lane);
            updatePropertiesFromBattle();
        }
    }

    /**
     * Get the weapon shop registry
     */
    public Map<Integer, WeaponRegistry> getWeaponShop() {
        if (battle != null) {
            try {
                return battle.getWeaponFactory().getWeaponShop();
            } catch (Exception e) {
                return new HashMap<>();
            }
        }
        return new HashMap<>();
    }

    /**
     * Get the titans registry
     */
    public HashMap<Integer, TitanRegistry> getTitansArchives() {
        if (battle != null) {
            return battle.getTitansArchives();
        }
        return new HashMap<>();
    }

    // Getters for the battle and observable properties
    public Battle getBattle() {
        return battle;
    }

    public GameMode getCurrentMode() {
        return currentMode;
    }

    public IntegerProperty scoreProperty() {
        return score;
    }

    public IntegerProperty numberOfTurnsProperty() {
        return numberOfTurns;
    }

    public IntegerProperty resourcesGatheredProperty() {
        return resourcesGathered;
    }

    public ObjectProperty<BattlePhase> battlePhaseProperty() {
        return battlePhase;
    }

    public BooleanProperty gameOverProperty() {
        return gameOver;
    }

    public ObjectProperty<Lane> selectedLaneProperty() {
        return selectedLane;
    }

    public int getScore() {
        return score.get();
    }

    public int getNumberOfTurns() {
        return numberOfTurns.get();
    }

    public int getResourcesGathered() {
        return resourcesGathered.get();
    }

    public BattlePhase getBattlePhase() {
        return battlePhase.get();
    }

    public boolean isGameOver() {
        return gameOver.get();
    }

    public Lane getSelectedLane() {
        return selectedLane.get();
    }

    public void setSelectedLane(Lane lane) {
        selectedLane.set(lane);
    }
}
