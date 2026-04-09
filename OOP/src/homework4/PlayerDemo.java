package homework4;

public class PlayerDemo {

	public static void main(String[] args) {
		Player Kenpachi = new Tank();   
		Player Uryu = new Sharpshooter(); 
		
		Uryu.takeDamage(Kenpachi.attack(Uryu)) ;
		Kenpachi.takeDamage(Uryu.attack(Kenpachi)); 
		
		System.out.println(Uryu.toString() + "\n" + Kenpachi.toString());
		
		
		
		
		
		
		

	}

}
