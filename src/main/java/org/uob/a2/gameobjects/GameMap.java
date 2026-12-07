package org.uob.a2.gameobjects;
import java.util.ArrayList;
import java.util.HashMap;
import org.uob.a2.simulation.Producer;
import org.uob.a2.simulation.Consumer;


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

    //Map drawing methods
    public String drawMap() {
        return " ".repeat(8) + tag("ICE AGE") + "─".repeat(19) + tag("MEDIEVAL EUROPE") + "...." + "\n"
            + " ".repeat(37) + ":" + " ".repeat(13)  + " ".repeat(5) + ":" + "\n"
            + " ".repeat(37) + ":" + " ".repeat(13) + " ".repeat(5) + ":" + "\n"
            + " ".repeat(3) + tag("MEDITERRANEAN SEA") + "─".repeat(15) + ":" + "───" + tag("LONDON") + "........" + "\n"
            + " ".repeat(37) + ":" + " ".repeat(7) + "│" +  "\n"
            + " ".repeat(37) + ":" + " ".repeat(7) + "│" + "\n"
            + " ".repeat(4) + tag("PREHISTORIC ERA") + ".".repeat(17) + tag("ANCIENT EGYPT") + "\n"
            + "\n"
            + "Solid lines: Direct links     Dotted lines: Non-Adjacant links";
    }

    public String tag(String roomName) {
        for(int i = 0; i < visited.size(); i++) {
            if(visited.get(i).equalsIgnoreCase(roomName)) {
                if(visited.get(i).equalsIgnoreCase(currentRoom.getName())) {
                    return ">" + roomName + "<";
                }
                else {
                    return "[" + roomName + "]";
                }
            }
        }
        String temp = "";
        for(int i = 0; i < roomName.length(); i++) {
            temp = temp + "?";
        }
        return "[" + temp + "]";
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

    public int getTick() {
        return tickCount;
    }

    public void increment() {
        tickCount++;
    }
    
    public String tick() {
        increment();
        String machineText = "";
        for(Machine machine : machines) {
            if(machine instanceof Producer && !(machine instanceof Consumer)) {
                machineText = machineText + machine.tick(resources) + "\n";
            }
        }
        
        for(Machine machine : machines) {
            if(machine instanceof Producer && machine instanceof Consumer) {
                machineText = machineText + machine.tick(resources) + "\n";
            }
        }
        
        for(Machine machine : machines) {
            if(!(machine instanceof Producer) && machine instanceof Consumer) {
                machineText = machineText + machine.tick(resources) + "\n";
            }
        }
        for(EndCondition endCondition : endConditions) {
            if(endCondition.isMet(this)) {
                setRunning(false);
                machineText = machineText + endCondition.getMessage();
                break;
            }
        }
        return machineText;
    }
}
