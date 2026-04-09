package project2elisha;



public class PhiloMonitor { 
	
	private enum State {CHEERING, READY, RESTING};
	
	private State[] philoState; 
	
	public PhiloMonitor(int numphilos) { 
		philoState = new State[numphilos]; 
		for(int i = 0; i < numphilos; i++) { 
			philoState[i] = State.RESTING;
		}
	}
		
		public synchronized void pickup (int index, int glowsticks)throws InterruptedException { 
			philoState[index] = State.READY; 
			System.out.println("Philosopher " + index + " is ready to pick up a glowstick."); 
			glowsticks--;
			while(ispartnerCheering(index) ) {  
				wait();
				
			}
			
			philoState[index] = State.CHEERING; 
			System.out.println("Philosopher " + index + " is cheering.");
			 
		
			
		} 
		public synchronized void putdown(int index, int glowsticks) { 
			philoState[index] = State.RESTING; 
			glowsticks++;
			System.out.println("Philosopher " + index + " put the glowsitck down.");
			notifyAll(); 
			
		}  
		
		private boolean ispartnerCheering(int index) { 
			
			int front = index - 1;
	        int behind = index + 1;

	        if (front < 0) front = philoState.length - 1;
	        if (behind >= philoState.length) behind = 0;
	        
			if(philoState[front] == State.CHEERING 
					|| philoState[behind] == State.CHEERING) { 
				return true;
			} 
			return false;
		} 
		
		private boolean areglowsticksAvailable(int glowsticks) {  
			
			if(glowsticks > 0) {
				return true;
			}
			
			
			return false;
		}
	
	

}
