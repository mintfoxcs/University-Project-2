package org.uob.a2.gameobjects;
import java.util.ArrayList;
import java.util.HashMap;
import org.uob.ac.simulation.Producer;
import org.uob.ac.simulation.Consumer;


public class GameMap {
    
    private Player player;
    private Room currentRoom;
    private Score currentScore;
    private boolean running;
    private int tickCount;
    private ArrayList<String> visited = new ArrayList<>();
    private ArrayList<Machine> machines = new ArrayList<>();
    private ArrayList<EndCondition> endConditions = new ArrayList<>();
    private HashMap<String, Integer> resources = new HashMap<>();
    
    //Constructor
    public GameMap(Room startingRoom) {
        setCurrentRoom(startingRoom);
        player = new Player();
        currentScore = new Score();
        running = true;
        tickCount = 0;
    }
    
    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room room) {
        currentRoom = room;
        if(!visited.contains(room.getName())) {
            visited.add(room.getName());
        }
    }

    public Player getPlayer() {
        return player;
    }

    public Score getScore() {
        return currentScore;
    }

    public void addEndCondition(EndCondition endCondition) {
        endConditions.add(endCondition);
    }

    public void addMachine(Machine machine) {
        machines.add(machine);
    }

    public void addResource(String resource, int amount) {
        resources.put(resource,amount);
    }

    public HashMap<String,Integer> getResources() {
        return resources;
    }

    public int getAmount(String name) {
        return resources.getOrDefault(name, 0);
    }

    public int get() {
        return tickCount;
    }

    public void increment() {
        tickCount++;
    }
    
    public String tick() {
        increment();
        String output = "";
        for(Machine machine : machines) {
            if(machine instanceof Producer && !(machine instanceof Consumer)) {
                messages = messages + machine.tick(resources) + "\n";
            }
        }
        return messages;
    }
}
