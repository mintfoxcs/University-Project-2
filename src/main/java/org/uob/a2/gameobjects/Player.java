package org.uob.a2.gameobjects;
import java.util.ArrayList;

public class Player { 

    private ArrayList<Item> items = new ArrayList<>();


    //Methods
    public void addItem(Item item) {
        items.add(item);        
    }

    public ArrayList getAllItems() {
        return items;
    }

    public Item getItem(String item) {
        for(int i = 0; i < items.size(); i++) {
            if(items.get(i).getName().equalsIgnoreCase(item)) {
                return items.get(i);
            }
        }
        return null;
    }

    public String getInventory() {
        String result = "";
        
        for(int i = 0; i < items.size(); i++) {
            result = result + items.get(i).getName() + ". ";
        }
        
        if(result.isEmpty()) {
            return "NO ITEMS IN INVENTORY.";
        }
        return result;
    }
}