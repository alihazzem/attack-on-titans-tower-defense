package game.engine.interfaces;

public interface Attackee
{
	int getCurrentHealth();

	void setCurrentHealth(int health);

	int getResourcesValue();
	
	default boolean isDefeated(){
		int currentHealth = getCurrentHealth();
		
		if(currentHealth <= 0)
			return true;
		
		return false;
	}
	
	
	default int takeDamage(int damage){
		int currentHealth = getCurrentHealth();
		int newHealth = currentHealth - damage;
		
		setCurrentHealth(newHealth);
		
		if(isDefeated() == true)
			return getResourcesValue();
		
		return 0;
	}

}
