package homework4;

public abstract class Player {
	protected int hp;
	
	public Player() { 
		hp = 0; 
	}
	
	public abstract int attack(Player other);
	public abstract int takeDamage(int damage);
	public int getHp() {
		return hp;
	}
	public void setHp(int hp) {
		this.hp = hp;
	}

}
