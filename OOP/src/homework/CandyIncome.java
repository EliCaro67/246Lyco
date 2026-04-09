package homework;

import java.util.Scanner;

public class CandyIncome { 
	private int[] ipm;  
	private int[] dfa;  
	
	public CandyIncome() {  

		ipm = new int[12];  
		dfa = new int[12]; 

	} 
	public void setMonthlyIncome(int i, int income) {  
		if( i >= 0 && i < 12) { 
			ipm[i] = income; 
		} 

	}  

	public int avg() {  
		int total = 0;  
		for(int i = 0; i < ipm.length; i++) {  
			total += ipm[i]; 

		}  

		return total/ipm.length; 

	} 

	public int[] computeDiffFromAvg() {   
		int avg = avg();  
		for(int i = 0; i < dfa.length; i++) {  
			dfa[i] = ipm[i]- avg; 

		}  return dfa;

	

	}
	public String toString() {   
		String st = "Month\t\t ActualIncome\t\t Difference from Avg\n"; 
		String monthnum[] = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"}; 
		for (int i =0; i < monthnum.length; i++) {  
			st += monthnum[i] + "\t\t $" + ipm[i] + "\t\t\t " + computeDiffFromAvg() +"\n"; 

		} 

		return st; 

	} 

	public static void main(String[] args) {  
		Scanner kbd = new Scanner(System.in); 
		CandyIncome candyIncome = new CandyIncome();  
		for(int i = 0; i < candyIncome.ipm.length; i++) { 	  
			System.out.println("Income for the month " + (i+1));  
			int income = kbd.nextInt();  
			candyIncome.setMonthlyIncome(i, income); 
		
		}  
		System.out.println(candyIncome.toString()); 



	} 



}
