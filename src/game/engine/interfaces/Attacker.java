package game.engine.interfaces;

public interface Attacker
{
	int getDamage(); 
	
	 default int attack(Attackee target){
		int damage = getDamage();
		
		return target.takeDamage(damage);
	}

}
