package game.engine.weapons;

import game.engine.titans.PureTitan;
import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class VolleySpreadCannon extends Weapon
{
	public static final int WEAPON_CODE = 3;

	private final int minRange;
	private final int maxRange;

	public VolleySpreadCannon(int baseDamage, int minRange, int maxRange)
	{
		super(baseDamage);
		this.minRange = minRange;
		this.maxRange = maxRange;
	}

	public int getMinRange()
	{
		return minRange;
	}

	public int getMaxRange()
	{
		return maxRange;
	}

	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		int maxRange = getMaxRange();
		int minRange = getMinRange();
		int damage = getDamage();
		
		
		int totalResources = 0;
		
		PriorityQueue<Titan> inRange = new PriorityQueue<>();
		PriorityQueue<Titan> notInRange = new PriorityQueue<>();
		
		while(!laneTitans.isEmpty()){
			Titan titan = laneTitans.peek();
			if(titan.getDistance() >= minRange && titan.getDistance() <= maxRange){
				laneTitans.remove();
				inRange.add(titan);
			}
			else{
				laneTitans.remove();
				notInRange.add(titan);
			}
		}
		
		while(!inRange.isEmpty()){
			Titan titan = inRange.peek();
			titan.takeDamage(damage);
			if(titan.getCurrentHealth() == 0){
				inRange.remove();
				totalResources += titan.getResourcesValue();
			}
			else
				laneTitans.add(inRange.remove());
		}
		
		while(!notInRange.isEmpty())
			laneTitans.add(notInRange.remove());
		
		return totalResources;
	}
	
	public static void main(String[] args) {
		
		PureTitan titan1 = new PureTitan(10,10,10,1,10,10,10);
		PureTitan titan2 = new PureTitan(20,10,10,5,10,10,10);
		PureTitan titan3 = new PureTitan(30,10,10,2,10,10,10);
		PureTitan titan4 = new PureTitan(40,10,10,5,10,10,10);
		
		PriorityQueue<Titan> laneTitans = new PriorityQueue<Titan>();
		
		laneTitans.add(titan1);
		laneTitans.add(titan2);
		laneTitans.add(titan3);
		laneTitans.add(titan4);
		
		VolleySpreadCannon weapon = new VolleySpreadCannon(100 , 5, 10);
		
		System.out.println(weapon.turnAttack(laneTitans));
		int i = 0;
		 while (!laneTitans.isEmpty()) { 
	            System.out.println("Data" + i + " : " + laneTitans.peek().getDistance());
	            laneTitans.poll();
	            i++;
	        }
	}
	
}


