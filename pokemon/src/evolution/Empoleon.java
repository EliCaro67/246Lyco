package evolution;

import java.util.Random;

//1/22/25
public class Empoleon extends Prinplup{

	public Empoleon(String name, String type) {
		super(name, type); 
		Random rand = new Random(); 
		
		setHP(278 + rand.nextInt(94));
		setAttack(159 + rand.nextInt(139));
		setDefenseStats(162 + rand.nextInt(140));
		setCurrentHP(getHP());
		
	} 
	
	public int waveCrash(double ds) {  
		if(isConcious() != true) { 
			System.out.println("Empoleon can no longer battle");	
			return 0;
		}
		
		int damage = (int) (((2*100)/5+2)*120*(getAttack()/ds))/50 +2;
		System.out.println(getName() + " did " + damage + " damage with Wave Crash!"); 
		return damage;
		
	}
	
	public int bubbleBeam(double ds) {  
		if(isConcious() != true) { 
			System.out.println("Prinplup can no longer battle");	
			return 0;
		}
		
		int damage =  (int) (((2*100)/5+2)*65*(getAttack()/ ds ))/50 +2;
		System.out.println(getName() + " did " + damage + " damage with Bubble Beam!"); 
		return damage;
		
	}
	

	public String dexEntry() { 
		return "Empoleon, the Emperor Pokémon. A Water and Steel type. Empoleon can swim as "
				+ "fast as a jet boat. The edges of its wings are sharp "
				+ "and can slice through an iceberg with ease. ";
	}
	
	public String toString() { 
		String str = getName() + "\n" + getCurrentHP() + "\n" + getType() + "\nAvailable moves are "
				+ "Wave Crash, Bubble Beam, Hydro Pump, and Waterfall\n";
		
		return str;
	} 
	
	public boolean equals(Object obj) { 
		if(obj == null) 
			return false; 
		else if (getClass() != obj.getClass()) 
			return false; 
		else { 
			Empoleon otherEmp = (Empoleon) obj; 
			return getType().equals(otherEmp.getType());
		}
	


}
}
