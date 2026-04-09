package homework4;

import java.util.Random;

public class Tank extends Player {
	

	public Tank() {
		super();
		hp +=200;
		
	}

	@Override
	public int attack(Player other) {
		Random rand = new Random(); 
		int ap = 20 + rand.nextInt(19); 
		return ap;
	}

	@Override
	public int takeDamage(int damage) {
		hp -= damage; 
		return hp + 30;
	}
	
	public String toString() { 
		return "Health is " + hp;
	}

}
