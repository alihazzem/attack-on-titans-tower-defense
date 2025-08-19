package game.engine;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

import game.engine.base.Wall;
import game.engine.dataloader.DataLoader;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.Titan;
import game.engine.titans.TitanRegistry;
import game.engine.weapons.Weapon;
import game.engine.weapons.factory.FactoryResponse;
import game.engine.weapons.factory.WeaponFactory;

public class Battle {
	private static final int[][] PHASES_APPROACHING_TITANS = {
			{ 1, 1, 1, 2, 1, 3, 4 },
			{ 2, 2, 2, 1, 3, 3, 4 },
			{ 4, 4, 4, 4, 4, 4, 4 }
	}; // order of the types of titans (codes) during each phase
	private static final int WALL_BASE_HEALTH = 10000;

	private int numberOfTurns;
	private int resourcesGathered;
	private BattlePhase battlePhase;
	private int numberOfTitansPerTurn; // initially equals to 1
	private int score; // Number of Enemies Killed
	private int titanSpawnDistance;
	private final WeaponFactory weaponFactory;
	private final HashMap<Integer, TitanRegistry> titansArchives;
	private final ArrayList<Titan> approachingTitans; // treated as a Queue
	private final PriorityQueue<Lane> lanes;
	private final ArrayList<Lane> originalLanes;

	public Battle(int numberOfTurns, int score, int titanSpawnDistance, int initialNumOfLanes,
			int initialResourcesPerLane) throws IOException {
		super();
		this.numberOfTurns = numberOfTurns;
		this.battlePhase = BattlePhase.EARLY;
		this.numberOfTitansPerTurn = 1;
		this.score = score;
		this.titanSpawnDistance = titanSpawnDistance;
		this.resourcesGathered = initialResourcesPerLane * initialNumOfLanes;
		this.weaponFactory = new WeaponFactory();
		this.titansArchives = DataLoader.readTitanRegistry();
		this.approachingTitans = new ArrayList<Titan>();
		this.lanes = new PriorityQueue<>();
		this.originalLanes = new ArrayList<>();
		this.initializeLanes(initialNumOfLanes);
	}

	public int getNumberOfTurns() {
		return numberOfTurns;
	}

	public void setNumberOfTurns(int numberOfTurns) {
		this.numberOfTurns = numberOfTurns;
	}

	public int getResourcesGathered() {
		return resourcesGathered;
	}

	public void setResourcesGathered(int resourcesGathered) {
		this.resourcesGathered = resourcesGathered;
	}

	public BattlePhase getBattlePhase() {
		return battlePhase;
	}

	public void setBattlePhase(BattlePhase battlePhase) {
		this.battlePhase = battlePhase;
	}

	public int getNumberOfTitansPerTurn() {
		return numberOfTitansPerTurn;
	}

	public void setNumberOfTitansPerTurn(int numberOfTitansPerTurn) {
		this.numberOfTitansPerTurn = numberOfTitansPerTurn;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getTitanSpawnDistance() {
		return titanSpawnDistance;
	}

	public void setTitanSpawnDistance(int titanSpawnDistance) {
		this.titanSpawnDistance = titanSpawnDistance;
	}

	public WeaponFactory getWeaponFactory() {
		return weaponFactory;
	}

	public HashMap<Integer, TitanRegistry> getTitansArchives() {
		return titansArchives;
	}

	public ArrayList<Titan> getApproachingTitans() {
		return approachingTitans;
	}

	public PriorityQueue<Lane> getLanes() {
		return lanes;
	}

	public ArrayList<Lane> getOriginalLanes() {
		return originalLanes;
	}

	private void initializeLanes(int numOfLanes) {
		for (int i = 0; i < numOfLanes; i++) {
			Wall w = new Wall(WALL_BASE_HEALTH);
			Lane l = new Lane(w);

			this.getOriginalLanes().add(l);
			this.getLanes().add(l);
		}
	}

	public void refillApproachingTitans() {

		int[] phaseTitanCodes;

		switch (battlePhase) {
			case EARLY:
				phaseTitanCodes = new int[] { 1, 1, 1, 2, 1, 3, 4 };
				break;

			case INTENSE:
				phaseTitanCodes = new int[] { 2, 2, 2, 1, 3, 3, 4 };
				break;

			case GRUMBLING:
				phaseTitanCodes = new int[] { 4, 4, 4, 4, 4, 4, 4 };
				break;

			default:
				return;
		}

		for (int i = 0; i < phaseTitanCodes.length; i++) {
			TitanRegistry titan = titansArchives.get(phaseTitanCodes[i]);
			if (titan != null) {
				Titan newTitan = titan.spawnTitan(titanSpawnDistance);
				approachingTitans.add(newTitan);
			}
		}
	}

	public void purchaseWeapon(int weaponCode, Lane lane) throws InsufficientResourcesException,
			InvalidLaneException {

		if (!lane.isLaneLost() && lanes.contains(lane)) {
			FactoryResponse response = weaponFactory.buyWeapon(resourcesGathered, weaponCode);
			Weapon purchasedWeapon = response.getWeapon();
			int remainingResources = response.getRemainingResources();

			resourcesGathered = remainingResources;
			lane.addWeapon(purchasedWeapon);

			// Don't perform turn immediately - let user decide when to advance
			// performTurn();
		} else
			throw new InvalidLaneException("Weapons can only be added to active lanes.");

	}

	public void passTurn() {
		performTurn();
	}

	private void addTurnTitansToLane() {

		if (approachingTitans.isEmpty()) {
			refillApproachingTitans();
		}

		BattlePhase currentPhase = battlePhase;

		for (int i = 0; i < numberOfTitansPerTurn; i++) {
			Lane lane = lanes.peek();
			lane.addTitan(approachingTitans.remove(0));

			if (currentPhase != battlePhase)
				return;

			if (approachingTitans.isEmpty())
				refillApproachingTitans();
		}
	}

	private void moveTitans() {
		PriorityQueue<Lane> Helper = new PriorityQueue<>();

		while (!lanes.isEmpty())
			Helper.add(lanes.remove());

		while (!Helper.isEmpty()) {
			Lane lane = Helper.remove();
			lane.moveLaneTitans();
			lanes.add(lane);
		}
	}

	private int performWeaponsAttacks() {
		int totalResources = 0;

		PriorityQueue<Lane> Helper = new PriorityQueue<>();

		while (!lanes.isEmpty()) {
			Lane lane = lanes.peek();
			if (lane.getWeapons() != null && !lane.isLaneLost()) {
				int resourcesFromLane = lane.performLaneWeaponsAttacks();
				totalResources += resourcesFromLane;

				if (resourcesFromLane > 0) {
					score += resourcesFromLane;
					resourcesGathered += resourcesFromLane;
				}

				Helper.add(lanes.remove());
			}
		}

		while (!Helper.isEmpty())
			lanes.add(Helper.remove());

		return totalResources;
	}

	private int performTitansAttacks() {
		int totalResources = 0;
		PriorityQueue<Lane> Helper = new PriorityQueue<>();

		while (!lanes.isEmpty()) {
			Lane lane = lanes.peek();
			if (lane.getTitans() != null) {
				int resourcesFromLane = lane.performLaneTitansAttacks();
				totalResources += resourcesFromLane;

				if (resourcesFromLane == 0) {
					Helper.add(lanes.remove());
				} else
					lanes.remove();
			}
		}
		while (!Helper.isEmpty())
			lanes.add(Helper.remove());

		return totalResources;
	}

	private void updateLanesDangerLevels() {

		for (int i = 0; i < lanes.size(); i++) {

			Lane lane = lanes.poll();
			lane.updateLaneDangerLevel();
			lanes.add(lane);
		}

	}

	private void finalizeTurns() {

		numberOfTurns++;

		if (numberOfTurns < 15 && numberOfTurns > 0)
			setBattlePhase(BattlePhase.EARLY);

		else if (numberOfTurns < 30 && numberOfTurns >= 15)
			setBattlePhase(BattlePhase.INTENSE);

		else {
			battlePhase = BattlePhase.GRUMBLING;
			if (numberOfTurns > 30 && numberOfTurns % 5 == 0) {
				numberOfTitansPerTurn *= 2;
			}
		}

	}

	private void performTurn() {

		moveTitans();
		performWeaponsAttacks();
		performTitansAttacks();
		addTurnTitansToLane();
		updateLanesDangerLevels();
		finalizeTurns();

	}

	public boolean isGameOver() {
		PriorityQueue<Lane> Helper = new PriorityQueue<>();

		while (!lanes.isEmpty())
			Helper.add(lanes.remove());

		int totalLanes = 0;
		int lostLanes = 0;

		while (!Helper.isEmpty()) {
			Lane lane = Helper.remove();
			totalLanes++;
			if (lane.isLaneLost()) {
				lostLanes++;
			}
			lanes.add(lane);
		}

		return (lostLanes == totalLanes && totalLanes > 0);
	}

}
