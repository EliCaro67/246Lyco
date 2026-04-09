package farmsim;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Project3Demo {

	public static void main(String[] args) {
		
		Inventory eli = new Inventory("elishainventory.txt");
		
		eli.inventory.add(new Crop("corn", 28));
		eli.inventory.add(new Crop("wheat", 10));
		eli.inventory.add(new Crop("wheat", 20));
		eli.inventory.add(new Seed("strawberry", 16));
		eli.inventory.add(new Seed("strawberry", 18));
		eli.inventory.add(new Seed("watermelon", 8));
		eli.inventory.add(new Tool("hammer", 4));
		eli.inventory.add(new Tool("hammer", 12));
		
		eli.remove("watermelon");
		eli.mergeStack("strawberry");
		eli.splitStack("corn");
		eli.sort();
		eli.save();
		
		System.out.println(eli.toString());
		
		
		
		
		
		
		
		

	}

}
