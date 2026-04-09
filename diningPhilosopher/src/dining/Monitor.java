package dining;

public class Monitor { 
	private enum State {THINKING, HUNGRY, EATING};
	
	private State[] philosophersState; 
	
	public Monitor(int numphilos) { 
		philosophersState = new State[numphilos]; 
		for(int i = 0; i < numphilos; i++) { 
			philosophersState[i] = State.THINKING;
		}
	}
	public synchronized void pickup (int index)throws InterruptedException { 
		philosophersState[index] = State.HUNGRY; 
		System.out.println("Philosopher " + index + " is hungry."); 
		
		while(isneighborEating(index)) {  
			wait();
			
		}
		
		philosophersState[index] = State.EATING;
		
	
		
	} 
	public synchronized void putdown(int index) { 
		philosophersState[index] = State.THINKING; 
		notifyAll(); 
		
	} 
	
	private boolean isneighborEating(int philoindex) { 
		if(philosophersState[(philoindex + 1) % philosophersState.length] == State.EATING 
				|| philosophersState[(philoindex + philosophersState.length -1) % philosophersState.length] == State.EATING) { 
			return true;
		} 
		return false;
	}
}
