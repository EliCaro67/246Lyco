package dining;

public class diningDemo { 
	
	public static final int N = 8; 
	public static final int MAX_TIME = 4000;

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		Philosophers[] philosophers = new Philosophers[N]; 
		Thread[] philoThreads = new Thread[N]; 
		Monitor monitor = new Monitor(N); 
		
		//assign each philosopher to a thread and start each thread 
		for(int i = 0; i < N; i++) { 
			philosophers[i] = new Philosophers(i, monitor, MAX_TIME); 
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
