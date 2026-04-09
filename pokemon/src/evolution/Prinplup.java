package evolution;

import java.util.Random;

//1/22/25
public class Prinplup {
	 
	
	
	private int HP; 
	private int attack; 
	private int defenseStats;
	private String type; 
	private int currentHP;
	private boolean isConcious;
	private String name;
	
	
	public Prinplup(String name, String type) { 
		Random rand = new Random(); 
		
		this.HP = 260+rand.nextInt(94);
		this.attack = 139+rand.nextInt(144);  
		this.defenseStats = 112 + rand.nextInt(128); 
		this.type = type;
		this.currentHP = HP; 
		this.isConcious = true;
		this.name = name;
	}
	
	public int waterfall(double ds) {  
		if(isConcious != true) { 
			System.out.println("Prinplup can no longer battle");	
			return 0;
		}
		
		int damage =   (int) ((((2*100)/5+2)* 80 * (attack/ds))/50 +2);
		System.out.println(name + " did " + damage + " damage with Waterfall!"); 
		return damage;
		
	}
	
	public int hydroPump(double ds) {  
		if(isConcious != true) { 
			System.out.println("Prinplup can no longer battle");	
			return 0;
		}
		
		int damage = (int) (((2*100)/5 + 2)* 110 *(attack/ds))/50 +2;
		System.out.println(name + " did " + damage + " damage with Hydro Pump!"); 
		return damage;
		
	}
	
	public void reciveDamage(int damage) { 
		this.currentHP -= damage; 
		
		if(this.currentHP <= 0) { 
			this.isConcious = false; 
			this.currentHP = 0; 
			System.out.println(name + " has fainted\n"); 
		}else { 
			System.out.println(name + " recieved " + damage + " damage!\n");
		}
		
	}
	
	public String dexEntry() { 
		return "Prinplup, the Penguin Pokémon, and the evolved form of Piplup. "
				+ "A strike of its wings can be harmful as it searches the oceans for prey.";
	}
	
	public String toString() { 
		String str = name + "\n" + currentHP + "\n" + type + "\nAvailable moves are "
				+ "Hydro Pump and Waterfall\n";
		
		return str;
	}
	
	public boolean equals(Object obj) { 
		if(obj == null) 
			return false; 
		else if (getClass() != obj.getClass()) 
			return false; 
		else { 
			Prinplup otherPrinplup = (Prinplup) obj; 
			return type.equals(otherPrinplup.type);
		}
			
		
		
	}

	
	public int getHP() {
		return HP;
	}

	public void setHP(int hP) {
		HP = hP;
	}

	public int getAttack() {
		return attack;
	}

	public void setAttack(int attack) {
		this.attack = attack;
	}

	public int getDefenseStats() {
		return defenseStats;
	}

	public void setDefenseStats(int defenseStats) {
		this.defenseStats = defenseStats;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getCurrentHP() {
		return currentHP;
	}

	public void setCurrentHP(int currentHP) {
		this.currentHP = currentHP;
	}

	public boolean isConcious() {
		return isConcious;
	}

	public void setConcious(boolean isConcious) {
		this.isConcious = isConcious;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	

	
	
	
	
	
	
	
	
	
	

}
