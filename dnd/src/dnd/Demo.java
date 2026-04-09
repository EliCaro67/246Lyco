package dnd;

public class Demo {

	public static void main(String[] args) {
		StarScourgeRadahn radahn = new StarScourgeRadahn();
		CamaroZL1 bumbleBee = new CamaroZL1();
		
		
		
		
		
		System.out.println(radahn.toString() );
		System.out.println(bumbleBee.toString());
	
		
		for (int i = 0; i <3; i++) { 
			radahn.rollToHit(bumbleBee.getArmorClass());
			radahn.attack(bumbleBee);
			bumbleBee.rollToHit(radahn.getArmorClass());
			bumbleBee.attack(radahn);
		}
		
			
		System.out.println(radahn.toString() );
		System.out.println(bumbleBee.toString());
		bumbleBee.payTax();
		radahn.payTax();	
		System.out.println("Bumblebees tax was " + bumbleBee.payTax());
		System.out.println("Radahns tax was " + radahn.payTax());
		System.out.println("Bumblebee used " + bumbleBee.calcGasUsed() + " amount of gas");
	}

}
