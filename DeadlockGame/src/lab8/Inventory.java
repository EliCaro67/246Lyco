package lab8; 


import java.util.ArrayList;
import java.util.List;


public class Inventory {
    private final List<String> ITEMS;

    public Inventory(){
        ITEMS = new ArrayList<>();
    }

    public String getItems() {
        return ITEMS.toString();
    }

    public void insertItem(String item) {
        ITEMS.add(item);
    }

    public String removeItem(String item) {
        return ITEMS.remove(ITEMS.indexOf(item));
    }

    public boolean containsItem(String item) {
        return ITEMS.contains(item);
    }
}
