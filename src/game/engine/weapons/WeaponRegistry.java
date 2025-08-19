package game.engine.weapons;

public class WeaponRegistry
{
	private final int code;
	private int price;
	private int damage;
	private String name;
	private int minRange;
	private int maxRange;

	public WeaponRegistry(int code, int price)
	{
		super();
		this.code = code;
		this.price = price;
	}

	public WeaponRegistry(int code, int price, int damage, String name)
	{
		super();
		this.code = code;
		this.price = price;
		this.damage = damage;
		this.name = name;
	}

	public WeaponRegistry(int code, int price, int damage, String name, int minRange, int maxRange)
	{
		super();
		this.code = code;
		this.price = price;
		this.damage = damage;
		this.name = name;
		this.minRange = minRange;
		this.maxRange = maxRange;
	}

	public int getCode()
	{
		return code;
	}

	public int getPrice()
	{
		return price;
	}

	public int getDamage()
	{
		return damage;
	}

	public String getName()
	{
		return name;
	}

	public int getMinRange()
	{
		return minRange;
	}

	public int getMaxRange()
	{
		return maxRange;
	}
	
	public Weapon buildWeapon(){
		
		switch(this.code){
		
			case 1 : PiercingCannon newWeapon1 = new PiercingCannon(this.damage); return newWeapon1;
			
			case 2 : SniperCannon newWeapon2 = new SniperCannon(this.damage); return newWeapon2;
			
			case 3 : VolleySpreadCannon newWeapon3 = new VolleySpreadCannon(this.damage, this.minRange, this.maxRange);
			return newWeapon3;
			
			case 4 : WallTrap newWeapon4 = new WallTrap(this.damage); return newWeapon4;
			
			default : return null;
	}
		
	}

}
