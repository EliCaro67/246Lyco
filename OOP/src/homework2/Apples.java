package homework2;

public class Apples extends Fruit {
	
	private String variety; 
	
	public Apples(String name, String variety) { 
		super(name);
		this.variety = variety;
		
	}
	
	public String toString() { 
		return "Apple: " + getName() + " and Variety: " + variety;
	}



}
