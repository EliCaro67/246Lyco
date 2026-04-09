package farmsim;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList; 

public class Inventory {
	
	protected ArrayList<Item> inventory;
	
	
	public Inventory(String filename) {
		this.inventory = new ArrayList<>();


	}

	public void add(Item i) { 
		inventory.add(i);

	}

	public void remove(String name) { 
		Item wtv = null;
		int minStack = Integer.MAX_VALUE;
		int minUses = Integer.MAX_VALUE;


		for(Item item : inventory ) { 
			if(item.getName().equalsIgnoreCase(name)) { 
				if (item instanceof Stackable stackable) { 
					if (stackable.getQuantity() < minStack) { 
						minStack = stackable.getQuantity();
						wtv = item;
					}



				}else if(item instanceof Tool tool) { 
					if(tool.getNumUses() < minUses) { 
						minUses = tool.getNumUses();
						wtv = tool;
					}
				}
			}
		}

		if(wtv != null) { 
			if(wtv instanceof Stackable stackable) { 
				if (stackable.getQuantity() > 1) { 
					stackable.setQuantity(stackable.getQuantity() -1);
				}else { 
					inventory.remove(wtv);
				}

			}else {
				inventory.remove(wtv);
			}

		}
	}

	public void mergeStack(String name) { 
		int total = 0;

		String type = ""; 

		for (int i = 0; i < inventory.size(); i++) {
			Item item = inventory.get(i);
			if (item.getName().equals(name)) {
				if (item instanceof Stackable) {
					total += ((Stackable) item).getQuantity();
					if (item instanceof Seed) {
						type = "seed";
					} else if (item instanceof Crop) {
						type = "crop";
					}
				} else {

					System.out.println("Error: Cannot merge tools.");
				}
			}
		}
		if (total > 0) {
			if (type.equals("seed")) {
				inventory.add(new Seed(name, total));
			} else if (type.equals("crop")) {
				inventory.add(new Crop(name, total));
			}
		}



	}
	
	public void splitStack(String name) { 
		for (int i = 0; i < inventory.size(); i++) { 
			Item item = inventory.get(i); 
			if (inventory.get(i).equals(name) && item instanceof Stackable) { 
				Stackable s = (Stackable) item; 
				int qty = s.getQuantity(); 
				if (qty > 1) { 
					int half = qty / 2; 
					s.setQuantity(qty - half); 
					if (item instanceof Seed) { 
						inventory.add(new Seed(name, half)); 
					} else if (item instanceof Crop) { 
						inventory.add(new Crop(name, half)); 
					} 
				} 
			} 

		} 

	}

	
	public void sort() {
		for(int i = 0; i < inventory.size(); i++) { 
			if (inventory.get(i) instanceof Tool) { 
				inventory.add(inventory.get(i));
				inventory.remove(i);
			}
		}
		for(int i = 0; i < inventory.size(); i++) { 
			if (inventory.get(i) instanceof Seed) { 
				inventory.add(inventory.get(i));
				inventory.remove(i);
			}
		}
		
		for(int i = 0; i < inventory.size(); i++) { 
			if (inventory.get(i) instanceof Crop) { 
				inventory.add(inventory.get(i));
				inventory.remove(i);
			}
		}	
	}
	
	public void save() { 
		try(PrintWriter w = new PrintWriter("elishainventory.txt")){ 
			for(Item i : inventory) { 
				if (i instanceof Tool) { 
					w.println("tool" + i.getName() + "," + ((Tool) i).getNumUses());
				}else if (i instanceof Crop) { 
					w.println("crop" + i.getName() + "," + ((Crop) i).getQuantity());
				}else if (i instanceof Seed) { 
					w.println("seed" + i.getName() + "," + ((Seed) i).getQuantity());
				}
			}
			
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
	}
	
	public String toString() {
		return inventory.toString(); 
		
	}

}
