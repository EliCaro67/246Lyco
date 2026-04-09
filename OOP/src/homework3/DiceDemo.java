package homework3;

import java.util.Random;

public class DiceDemo {

	public static void main(String[] args) { 
		Random rng = new Random();
		int numRolls = 16;
		
		printDiceRolls(rng, numRolls); 
		
		  LoadedDice myDice = new LoadedDice();
		

       // printDiceRolls(myDice, 16);
	
		

	}


	public static void printDiceRolls(Random rng, int numRolls){  
		for(int i = 0; i < numRolls; i ++) { 
			int roll = rng.nextInt(6) + 1;
			
			System.out.print(roll + ", ");
			
		}
		System.out.println();
		
		
	}




}
