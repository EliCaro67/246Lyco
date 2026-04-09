package homework2;

public class rand {

	public static void main(String[] args) {
		
		Apples apple = new Apples("Green Apple", "Granny Smith");  
		System.out.println(apple.toString()); 
		
		Oranges orange = new Oranges("Mandarin");
		System.out.println(orange.toString()); 
		orange.zest();
		orange.zest(); 
		
		Grapes grape = new Grapes("Pinot Noir");  
		System.out.println(grape.toString());
		
		
		
		
		

	}

}
