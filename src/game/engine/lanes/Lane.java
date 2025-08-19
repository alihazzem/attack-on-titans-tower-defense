package game.engine.lanes;

import java.nio.charset.MalformedInputException;
import java.util.ArrayList;
import java.util.PriorityQueue;

import game.engine.base.Wall;
import game.engine.titans.AbnormalTitan;
import game.engine.titans.ArmoredTitan;
import game.engine.titans.ColossalTitan;
import game.engine.titans.PureTitan;
import game.engine.titans.Titan;
import game.engine.weapons.PiercingCannon;
import game.engine.weapons.SniperCannon;
import game.engine.weapons.WallTrap;
import game.engine.weapons.Weapon;

public class Lane implements Comparable<Lane>
{
	private final Wall laneWall;
	private int dangerLevel;
	private final PriorityQueue<Titan> titans;
	private final ArrayList<Weapon> weapons;

	public Lane(Wall laneWall)
	{
		super();
		this.laneWall = laneWall;
		this.dangerLevel = 0;
		this.titans = new PriorityQueue<>();
		this.weapons = new ArrayList<>();
	}

	public Wall getLaneWall()
	{
		return this.laneWall;
	}

	public int getDangerLevel()
	{
		return this.dangerLevel;
	}

	public void setDangerLevel(int dangerLevel)
	{
		this.dangerLevel = dangerLevel;
	}

	public PriorityQueue<Titan> getTitans()
	{
		return this.titans;
	}

	public ArrayList<Weapon> getWeapons()
	{
		return this.weapons;
	}

	@Override
	public int compareTo(Lane o)
	{
		return this.dangerLevel - o.dangerLevel;
	}
	
	public void addTitan(Titan titan) {
		titans.add(titan);
	}
	
	public void addWeapon(Weapon weapon) {
		weapons.add(weapon);
		
	}
	
	public void moveLaneTitans() {
		if(!titans.isEmpty()) {
			PriorityQueue<Titan> temp=new PriorityQueue<Titan>();
			while(!titans.isEmpty()) {
				Titan x = titans.peek();
				if(!x.hasReachedTarget()){
			        x.move();
					temp.add(titans.remove());
				}
				else
					temp.add(titans.remove());
			}
			while(!temp.isEmpty()) {
				titans.add(temp.remove());
			}
		}
		else {
			return;
		}
		
	}
	public  int performLaneTitansAttacks() {
		int resourcesgathered = 0;
		
		if(!titans.isEmpty()) {
			PriorityQueue<Titan> temp=new PriorityQueue<>();
			while(!titans.isEmpty()) {
				Titan x = titans.peek();
				if(x.hasReachedTarget()) {
					resourcesgathered = resourcesgathered + x.attack(laneWall);
				    temp.add(titans.remove());
				 
				    if(laneWall.isDefeated()){
				    	resourcesgathered -= 1;
				    	while(!temp.isEmpty()) 
							titans.add(temp.remove());
				    	return resourcesgathered;
						
				    }
				}
				else 
					temp.add(titans.remove());
				
			}
			while(!temp.isEmpty()) {
				titans.add(temp.remove());
			}
			   	
	}
		return resourcesgathered;

}
	
	public int performLaneWeaponsAttacks() {
		
		int resourcesgathered = 0;
		
		if(!weapons.isEmpty()) {
			
		    for(int i=0; i < weapons.size(); i++) {
		    	
		    	Weapon x = weapons.get(i);
		    	
		    	resourcesgathered += x.turnAttack(titans);
		    	
		    }
		}
		
	   return resourcesgathered;
		    
		
	}
	public boolean isLaneLost() {
		
		if(laneWall.getCurrentHealth() <= 0) 
			return true;
		
		return false;
		
	}
	public void updateLaneDangerLevel() {
		
		int dangerlev = 0;
		
		PriorityQueue<Titan> temp = new PriorityQueue<Titan>();
		
		while(!titans.isEmpty()) {
			Titan x = titans.peek();
			dangerlev = dangerlev + x.getDangerLevel();
            temp.add(titans.remove());
		}
		while(!temp.isEmpty()) {
			titans.add(temp.remove());
		}
		
		setDangerLevel(dangerlev);
		
		
	}
	
	public static void main(String[] args) {
		Wall wall = new Wall(100);
		
		Lane lane = new Lane(wall);
		
		
		ColossalTitan titan1 = new ColossalTitan(100,10,10,0,10,10,10);
		PureTitan titan2 = new PureTitan(100,10,10,0,10,10,10);
		ArmoredTitan titan3 = new ArmoredTitan(100,10,10,0,10,10,10);
		AbnormalTitan titan4 = new AbnormalTitan(100,20,10,0,10,10,10);
		AbnormalTitan titan5 = new AbnormalTitan(100,20,10,0,10,10,10);
		
		
		WallTrap trap = new WallTrap(40);
		SniperCannon cannon = new SniperCannon(20);
		PiercingCannon cannon2 = new PiercingCannon(60);
		
		lane.addTitan(titan1);
		lane.addTitan(titan2);
		lane.addTitan(titan3);
		lane.addTitan(titan4);
		lane.addTitan(titan5);
		
		lane.addWeapon(trap);
		lane.addWeapon(cannon);
		lane.addWeapon(cannon2);
		
		lane.updateLaneDangerLevel();
		
		
	}
}

