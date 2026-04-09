package dining;


import java.util.Random;
import java.util.Random.*;
public class Philosophers implements Runnable{ 
	
	private Random numGen = new Random(); 
	
	private int index; 
	
	private int maxTime; 
	
	private Monitor monitor; 
	
	public Philosophers(int index, Monitor monitor, int maxTime) { 
		this.index = index; 
		this.monitor = monitor; 
		this.maxTime = maxTime;
	}
	
	

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try { 
			for(int i = 0; i < 20; i++) { 
				think(); 
				monitor.pickup(i); 
				eat(); 
				monitor.putdown(i);
			}  
			
		}catch (InterruptedException e) {
            Thread.currentThread().interrupt(); 
		}
			
		
	
		
	} 
	
	public void eat() throws InterruptedException{ 
		Thread.sleep(numGen.nextInt(maxTime)+10);
	} 
	public void think() throws InterruptedException{  
		System.out.println("Philosopher " + index + " is thinking");
		Thread.sleep(numGen.nextInt(maxTime)+10);
	}

} 

