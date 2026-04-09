package homework3;

import java.util.Random;

public class LoadedDice extends DiceDemo{
	
	public LoadedDice() {  
		super();
		
		
	}
	
	
	public int nextInt(int num) { 
		LoadedDice rng = new LoadedDice();
		
		num = rng.nextInt(100); 
		
		if (num < 40) { 
			return  rng.nextInt(2)+5;
		} 
		
		if (num < 80) { 
			return rng.nextInt(2)+ 4;
		} 
		
	 
			return rng.nextInt(num);
		
		
	}

}
