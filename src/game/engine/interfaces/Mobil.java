package game.engine.interfaces;

public interface Mobil
{
	int getDistance();

	void setDistance(int distance);

	int getSpeed();

	void setSpeed(int speed);
	
	default boolean hasReachedTarget() {
		int distance = getDistance();
        if(distance <= 0)
        	return true;
        return false;
    }
	
	default boolean move() {
		
        int distance = getDistance();
        int speed = getSpeed();
        distance -= speed;

        if (distance <= 0) {
            setDistance(0);
            return true;
        }
        
        setDistance(distance);
        return false;
        
    }
}
