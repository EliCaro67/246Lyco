package homework4cont;

public class DivisionByZeroException extends Exception{ 
	
private int dbz;
	
	public int getDbz() {
		return dbz;
	}

	public DivisionByZeroException() { 
		super("Division by zero; must enter valid number");
	}
	
	public DivisionByZeroException(String message) { 
		super(message);
	}
	
	public DivisionByZeroException(int number) { 
		super("Division by zero; must enter valid number");  
	}
		

}
