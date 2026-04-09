package homework2;

public class Oranges extends Fruit{ 
	private boolean zested = false;
	
	public Oranges(String name) { 
		super(name);
	} 
	

	public void zest() { 
		if(!zested) { 
			zested = true; 
			System.out.println("Orange zested");
			
		} else { 
			System.out.println("Cannot zest - already zested");
		}
		

	}
	
	public String toString() { 
		return "Orange: " + getName();
	}
	



}
