package project2elisha;

import java.util.Random;

public class Philosopher implements Runnable{
	
	private Random numGen = new Random(); 
	private int index; 
	private int maxTime; 
	private int minTime;
	private PhiloMonitor monitor; 
	private int glowsticks;
	
	public Philosopher(int index, PhiloMonitor monitor, int maxTime, int minTime, int glowsticks) { 
		this.index = index; 
		this.monitor = monitor; 
		this.maxTime = maxTime; 
		this.minTime = minTime;
		this.glowsticks = glowsticks;
	}
	
	
	
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		try { 
			for(int i = 0; i < 100; i++) { 
				rest(); 
				monitor.pickup(i, glowsticks); 
				cheer();
				monitor.putdown(i, glowsticks);
			}  
			
		}catch (InterruptedException e) {
            Thread.currentThread().interrupt(); 
		}
		}
	
	public void rest() throws InterruptedException{ 
		System.out.println("Philosopher " + index + " is resting");
		Thread.sleep(numGen.nextInt(minTime,maxTime)+10);
	} 
	public void cheer() throws InterruptedException{  
		System.out.println("Philosopher " + index + " is cheering");
		Thread.sleep(numGen.nextInt(minTime,maxTime)+10);
	}

}
