package dnd;

import java.util.Random;

public class CamaroZL1 extends Vehicle implements DNDCombat,Taxpayer{

	private double ac;
	
	public CamaroZL1() { 
		super();
		ac =  (-0.00007*getNom() + 20.036);
		numWheels = 4;
		mpg = 16;
		nom = 10;
		speed = 30;
		
		
	}
	
	
	public double calcGasUsed() { 
		return nom/mpg;
		
	}

	public void setAc() {
		this.ac = (-0.00007*getNom() + 20.036);
	}

	@Override
	public boolean rollToHit(int ac) {
		Random rng = new Random();
		int roll = (int) (rng.nextInt() * (-0.005*speed + 1.16));
		
		if (roll > ac) { 
			return true;
		}else { 
			return false;
		}
		
	}

	@Override
	public void attack(DNDCombat other) {
		double damage;
		if (rollToHit((int) ac)== true){ //finish
			damage = speed/10;
			other.takeDamage((int) damage);
			
			if(Math.random() > (speed/10)) { 
				ac -= 1;
			}else {
				ac -= 0;
			}
			System.out.println("Bumblebee did " + damage + " damage!");
	
			
		}else { 
			other.takeDamage(0);
			System.out.println("Bumblebee did 0 damage!");
		}
		
		
	}

	@Override
	public void takeDamage(int num) {
		nom += (num * 1000);
		
		
	}

	@Override
	public int getArmorClass() {
		return (int) ac;
		
		
	}

	@Override
	public double payTax() {
		double stickerPrice = 79000;
		double cmv = stickerPrice - nom/8;
		double tax = cmv * 1.5;

		return tax;
	}
	
	

}
