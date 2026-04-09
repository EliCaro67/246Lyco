package farmsim;

public class Tool extends Item  {
	
	private int numUses;
	
	public Tool(String name, int numUses) { 
		super();
		this.numUses = numUses;
	}
	
	
	public int getNumUses() {
		return numUses;
	}




	public void setNumUses(int numUses) {
		this.numUses = numUses;
	}
	
	public void useTool() { 
		if (numUses > 0) { 
			numUses --;
		}
	}


	
	public String toString() { 
		return getName() + " has been used " + numUses + " times.";
	}

}
