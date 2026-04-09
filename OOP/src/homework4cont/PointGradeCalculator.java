package homework4cont;

import java.util.InputMismatchException;
import java.util.Scanner;



public class PointGradeCalculator {

	public static void main(String[] args)  {
		PointGradeCalculator Emiya = new PointGradeCalculator();  
		Emiya.calcOverallGrade();
	}
	
	public static void calcOverallGrade() { 
		int done = 0; 
		while (done == 0) { 
			try { 
				Scanner kbd = new Scanner(System.in); 
				System.out.println("Enter points achieved: "); 
				int pa = kbd.nextInt(); 
				System.out.println("Enter total points: "); 
				int ta = kbd.nextInt(); 
				double grade = ((double)pa/ta)*100;
				String num = String.format("%.2f", grade);
				done +=1;
				if (ta == 0) { 
					throw new DivisionByZeroException(ta); 	
				}
				System.out.println("Grade: " + num +"%");
			}catch (DivisionByZeroException dbze) {
				System.err.println(dbze.getMessage());   
				done = 0;
			}catch(InputMismatchException e) { 
				System.err.println("Must Enter Valid Integer Number "); 
				done = 0;
			} 
		}
	}
}
