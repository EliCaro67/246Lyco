package dnd;

public  abstract class Vehicle {
	protected int numWheels;
	protected double speed;
	protected double mpg;
	protected double nom;
	
	public Vehicle() { 
		
	}
	
	public Vehicle(int numWheels, double speed, double mpg, double nom) { 
		this.numWheels = numWheels; 
		this.speed = speed;
		this.mpg = mpg; 
		this.nom = nom;
	}

	public double getSpeed() {
		return speed;
	}

	public void setSpeed(double speed) {
		this.speed = speed;
	}

	public double getNom() {
		return nom;
	}

	public void setNom(int nom) {
		this.nom = nom;
	}
	
	public String toString() { 
		return numWheels + ", " + speed + ", " + mpg + ", " + nom;//Label some of these
	}

}
