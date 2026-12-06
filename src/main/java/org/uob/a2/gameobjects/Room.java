package org.uob.a2.gameobjects;
import java.util.*;

public class Room extends GameObject {
    private ArrayList<Exit> exits = new ArrayList<>();
    private ArrayList<Npc> npcs = new ArrayList<>();
    private ArrayList<Item> items = new ArrayList<>();
    private ArrayList<Machine> machines = new ArrayList<>();

    public Room(String name, String description) {
        super(name,description);
    }

    //Printing room information
    public String toString() {
        String allExits = "";
        for(int i = 0; i < exits.size(); i++) {
            allExits = allExits + exits.get(i).getName() + ", ";
        }

        String allItems = "";
        for(int i = 0; i < items.size(); i++) {
            allItems = allItems + items.get(i).getName() + ", ";
        }

        String allNpcs = "";
        for(int i = 0; i < npcs.size(); i++) {
            allNpcs = allNpcs + npcs.get(i).getName() + ", ";
        }

        String allMachines = "";
        for(int i = 0; i < machines.size(); i++) {
            allMachines = allMachines + machines.get(i).getName() + ", ";
        }
        
        return "NAME: " + getName() + "\n" + "DESCRIPTION: " + getDescription() + "\n" + "EXITS: " + allExits + "\n" + "ITEMS: " + allItems + "\n" + "NPCS: " + allNpcs + "\n" + "MACHINES: " + allMachines;
    }
    
    //Add + Remove methods
    public void addExit(Exit exit) {
        exits.add(exit);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void addNpc(Npc npc) {
        npcs.add(npc);
    }

    public void addMachine(Machine machine) {
        machines.add(machine);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    //Getter methods
    public Exit getExit(String name) {
        for(int i = 0; i < exits.size(); i++) {
            if(exits.get(i).getName().equalsIgnoreCase(name)) {
                return exits.get(i);
            }
        }
        return null;
    }

    public Item getItem(String name) {
        for(int i = 0; i < items.size(); i++) {
            if(items.get(i).getName().equalsIgnoreCase(name)) {
                return items.get(i);
            }
        }
        return null;
    }

    public Npc getNpc(String name)
    {
        for(int i = 0; i < npcs.size(); i++) {
            if(npcs.get(i).getName().equalsIgnoreCase(name)) {
                return npcs.get(i);
            }
        }
        return null;
    }

    public Machine getMachine(String name)
    {
        for(int i = 0; i < machines.size(); i++) {
            if(machines.get(i).getName().equalsIgnoreCase(name)) {
                return machines.get(i);
            }
        }
        return null;
    }

    public ArrayList<Exit> getAllExits() {
        return exits;
    }

    public ArrayList<Machine> getAllMachines() {
        return machines;
    }
    
}