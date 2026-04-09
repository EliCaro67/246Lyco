package evolution;

public class Battle {

	public static void main(String[] args) {
		
		  
		
		Prinplup prince = new Prinplup("Prince", "Water");  
		System.out.println(prince.toString());
		Empoleon emperor = new Empoleon("Emperor", "Water/Steel"); 
		System.out.println(emperor.toString());
		
		
		
		emperor.reciveDamage(prince.hydroPump(emperor.getDefenseStats()));
		prince.reciveDamage(emperor.bubbleBeam(prince.getDefenseStats()));	 
		
	 
		
		emperor.reciveDamage(prince.waterfall(emperor.getDefenseStats()));
		prince.reciveDamage(emperor.waveCrash(prince.getDefenseStats()));	 
		
		System.out.println(prince.toString()); 
		System.out.println(emperor.toString()); 
		

		 
		
		
		
		
		
		
		
		

	}

}
