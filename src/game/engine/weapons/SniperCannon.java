package game.engine.weapons;

import game.engine.titans.PureTitan;
import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class SniperCannon extends Weapon
{
	public static final int WEAPON_CODE = 2;

	public SniperCannon(int baseDamage)
	{
		super(baseDamage);
	}

	@Override
	public int turnAttack(PriorityQueue<Titan> laneTitans) {
		
		int damage = getDamage();
		
		
		if(laneTitans.size() > 0){
			Titan titan = laneTitans.peek();
				titan.takeDamage(damage);
				
				if(titan.getCurrentHealth() == 0){
					laneTitans.remove();
					return titan.getResourcesValue();
				}
			}
		
		
		return 0;
	}
	
	public static void main(String[] args) {
		
		PureTitan titan1 = new PureTitan(10,10,10,100,10,10,10);
		PureTitan titan2 = new PureTitan(20,10,10,99,10,10,10);
		PureTitan titan3 = new PureTitan(30,10,10,98,10,10,10);
		PureTitan titan4 = new PureTitan(40,10,10,97,10,10,10);
		
		PriorityQueue<Titan> laneTitans = new PriorityQueue<Titan>();
		
		laneTitans.add(titan1);
		laneTitans.add(titan2);
		laneTitans.add(titan3);
		laneTitans.add(titan4);
		
		SniperCannon weapon = new SniperCannon(100);
		
		System.out.println(weapon.turnAttack(laneTitans));
		int i = 0;
		 while (!laneTitans.isEmpty()) { 
	            System.out.println("Data" + i + " : " + laneTitans.peek().getDistance());
	            laneTitans.poll();
	            i++;
	        }
	}
	

}
