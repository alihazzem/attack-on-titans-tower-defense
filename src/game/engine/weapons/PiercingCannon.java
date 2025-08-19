package game.engine.weapons;

import game.engine.titans.PureTitan;
import game.engine.titans.Titan;

import java.util.PriorityQueue;

public class PiercingCannon extends Weapon
{
	public static final int WEAPON_CODE = 1;

	public PiercingCannon(int baseDamage)
	{
		super(baseDamage);
	}

	@Override
public int turnAttack(PriorityQueue<Titan> laneTitans) {
		
		int damage = getDamage();
		int totalResources = 0;
		PriorityQueue<Titan> helper = new PriorityQueue<>();
		int x=laneTitans.size();
		if(x==0)
			return 0;
		if(x>=5) {
			for(int i = 0; i < 5; i++){
				
				Titan titan = laneTitans.peek();
				titan.takeDamage(damage);
				if(titan.getCurrentHealth() == 0){
					laneTitans.remove();
					totalResources += titan.getResourcesValue();
				}
				else{
					helper.add(titan);
					laneTitans.remove();
				}
			}
		}
		else if(x<5) {
          for(int i = 0; i < x; i++){
				
				Titan titan = laneTitans.peek();
				titan.takeDamage(damage);
				if(titan.getCurrentHealth() == 0){
					laneTitans.remove();
					totalResources += titan.getResourcesValue();
				}
				else{
					helper.add(titan);
					laneTitans.remove();
				}
			}
			
		}
		
		
		
		while(!helper.isEmpty())
			laneTitans.add(helper.remove());
		
		return totalResources;
	}
	
	public static void main(String[] args) {
		
		PureTitan titan1 = new PureTitan(10,10,10,14,10,10,10);
		PureTitan titan2 = new PureTitan(20,10,10,13,10,10,10);
		PureTitan titan3 = new PureTitan(30,10,10,12,10,10,10);
		PureTitan titan4 = new PureTitan(40,10,10,11,10,10,10);
		PureTitan titan5 = new PureTitan(40,10,10,10,10,10,10);
		
		PriorityQueue<Titan> laneTitans = new PriorityQueue<Titan>();
		
		laneTitans.add(titan1);
		laneTitans.add(titan2);
		laneTitans.add(titan3);
		laneTitans.add(titan4);
		laneTitans.add(titan5);
		
		PiercingCannon weapon = new PiercingCannon(30);
		
		System.out.println(weapon.turnAttack(laneTitans));
		int i = 0;
		 while (!laneTitans.isEmpty()) { 
	            System.out.println("Data" + i + " : " + laneTitans.peek().getDistance());
	            laneTitans.poll();
	            i++;
	        }
	}
	
	

}
