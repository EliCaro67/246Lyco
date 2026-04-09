package project2elisha;

import java.util.Random;

public class ElishaConcert {

	public static Random random = new Random();
	public static final int N = 8; 
	public static final int MAX_TIME = 3000; 
	public static final int MIN_TIME = 1000;
	public static final int GLOWSTICKS = 2 *random.nextInt(N / 2);
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub  
		Philosopher[] philosophers = new Philosopher[N]; 
		Thread[] philoThreads = new Thread[N]; 
		PhiloMonitor monitor = new PhiloMonitor(N); 
		
		
		for(int i = 0; i < N; i++) { 
			philosophers[i] = new Philosopher(i, monitor, MAX_TIME, MIN_TIME, GLOWSTICKS); 
			philoThreads[i] = new Thread(philosophers[i]);  
			philoThreads[i].start();
		} 
		
		for(int i = 0; i < N; i++) { 
			try {
				philoThreads[i].join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.err.println("Error joinin threads");
			}
		}
		
		

	}

}
