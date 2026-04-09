package farmsim;

public class Crop extends Item implements Stackable {
	
	private int stackQuantity;
	
	public Crop(String name, int stackQuantity) { 
		super();
		this.stackQuantity = stackQuantity;
	}


	
	

	public int getStackQuantity() {
		return stackQuantity;
	}

	public void setStackQuantity(int stackQuantity) {
		this.stackQuantity = stackQuantity;
	}	
	
	@Override
	public int getQuantity() {
		return stackQuantity;
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setQuantity(int quantity) {
		this.stackQuantity = quantity;
		
		
	}

	@Override
	public void addNum(int amt) {
		this.stackQuantity += amt;
		
	}

	public String toString() { 
		return getName() + " has a stack quantity of " + stackQuantity;
	}

	

}
