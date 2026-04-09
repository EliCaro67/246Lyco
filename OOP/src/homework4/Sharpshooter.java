package homework4;

import java.util.Random;

public class Sharpshooter extends Player {

	public Sharpshooter() {
		super();
		hp += 150;
		
	}

	@Override
	public int attack(Player other) {
		Random rand = new Random(); 
		int ap = 30 + rand.nextInt(49); 
		return ap;
	}

	@Override
	public int takeDamage(int damage) {
		hp -= damage; 
		return hp;
	}
	
	public String toString() { 
		return "Health is " + hp;
	}

}
