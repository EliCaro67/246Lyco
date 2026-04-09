package dnd;

public interface DNDCombat {
	public boolean rollToHit(int ac);
	public void attack(DNDCombat other);
	public void takeDamage(int num);
	public int getArmorClass();//return int

}
