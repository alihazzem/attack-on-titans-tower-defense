package game.engine.weapons;

import game.engine.titans.PureTitan;
import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class WallTrap extends Weapon
{
	public static final int WEAPON_CODE = 4;

	public WallTrap(int baseDamage)
	{
		super(baseDamage);
	}

	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		
		int damage = getDamage();
		
		int totalResources = 0;
		PriorityQueue<Titan> onWall = new PriorityQueue<>();
		PriorityQueue<Titan> notOnWall = new PriorityQueue<>();
		
		while(!laneTitans.isEmpty()){
			Titan titan = laneTitans.peek();
			if(titan.getDistance() == 0)
				onWall.add(laneTitans.remove());
			else
				notOnWall.add(laneTitans.remove());
		}
		
		while(!notOnWall.isEmpty())
			laneTitans.add(notOnWall.remove());
		
		while(!onWall.isEmpty()){
			Titan titan = onWall.peek();
			titan.takeDamage(damage);
			
			if(titan.getCurrentHealth() == 0){
				onWall.remove();
				totalResources += titan.getResourcesValue();
			}
			else
				laneTitans.add(onWall.remove());
		
		} 
		
		return totalResources;
	}
	
	
	public static void main(String[] args) {
		
		PureTitan titan1 = new PureTitan(10,10,10,0,10,10,10);
		PureTitan titan2 = new PureTitan(20,10,10,5,10,10,10);
		PureTitan titan3 = new PureTitan(30,10,10,0,10,10,10);
		PureTitan titan4 = new PureTitan(40,10,10,3,10,10,10);
		
		PriorityQueue<Titan> laneTitans = new PriorityQueue<Titan>();
		
		laneTitans.add(titan1);
		laneTitans.add(titan2);
		laneTitans.add(titan3);
		laneTitans.add(titan4);
		
		WallTrap weapon = new WallTrap(100);
		
		System.out.println(weapon.turnAttack(laneTitans));
		int i = 0;
		 while (!laneTitans.isEmpty()) { 
	            System.out.println("Data" + i + " : " + laneTitans.peek().getDistance());
	            laneTitans.poll();
	            i++;
	        }
	}

}
