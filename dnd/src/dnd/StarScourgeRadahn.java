package dnd;

import java.util.Random;

public class StarScourgeRadahn implements DNDCombat, Taxpayer{
	
	private int hp;
	private int attack;
	private int ac;
	private int money;
	
	public StarScourgeRadahn() {
		int seed = 123561251;
		Random r = new Random(seed);
		this.hp = r.nextInt(8,17);
		this.attack = 5 + r.nextInt(10,15);
		this.ac = getArmorClass();
		this.money = 100;
		
	}
	
	public int punch() { 
		Random rand = new Random();
		return rand.nextInt(1,5);
	}
	
	
	class Demigod{ 
		private String weapon = "StarScourge Greatswords";
		
		
		public int StarcallerCryDamage() {
			if (hp > hp/2) { 
				return 4;
			}else { 
				return 8;
			}
			
		}	
		
		
	}
	
	
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}
	public int getAttack() {
		return attack;
	}
	public void setAttack(int attack) {
		this.attack = attack;
	}
	public int getAc() {
		return getArmorClass();
	}
	public void setAc(int ac) {
		this.ac = ac;
	}
	public int getMoney() {
		return money;
	}
	public void setMoney(int money) {
		this.money = money;
	}

	@Override
	public boolean rollToHit(int ac) {
		if (attack == 8 || attack == 9){ 
			attack += 0;
		}else if(attack == 10 || attack == 11) { 
			attack += 1;
		}else if(attack == 12 ) {
			attack += 2; 
		}
		
		
		return attack > ac;



	}
	@Override
	public void attack(DNDCombat other) {
		if (rollToHit(other.getArmorClass()) == true ) {
			StarScourgeRadahn.Demigod obj = new StarScourgeRadahn().new Demigod();
			other.takeDamage(obj.StarcallerCryDamage());
			System.out.println("Radahn hit opponent with Star Caller Cry for " +  obj.StarcallerCryDamage() + " damage");
		}else if (rollToHit(other.getArmorClass()) == false){ 
			other.takeDamage(0);
			System.out.println("Did 0 Damage");
		}
		
	}
	@Override
	public void takeDamage(int num) {
		hp -= num;
		
		if (hp == 0) { 
			System.out.println("Hp has reached zero");
		}
		
	}
	@Override
	public int getArmorClass() {
		
		return 16;
	}

	@Override
	public double payTax() {
		int pay = (int) (money*.02);
		money -= pay;
		return pay;
	}
	
	public String toString() { 
		return "Hp: " + hp + " attack: " + attack + " Ac: " + ac + " Money: " + money;
	}

}
