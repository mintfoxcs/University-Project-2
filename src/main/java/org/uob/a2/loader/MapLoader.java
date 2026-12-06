package org.uob.a2.loader;
import java.io.IOException;
import org.uob.a2.gameobjects.GameMap;
import org.uob.a2.gameobjects.Room;
import org.uob.a2.gameobjects.Exit;
import org.uob.a2.gameobjects.Npc;
import org.uob.a2.gameobjects.ProducerMachine;
import org.uob.a2.gameobjects.ConsumerMachine;
import org.uob.a2.gameobjects.ConverterMachine;
import org.uob.a2.gameobjects.Item;
import org.uob.a2.gameobjects.Key;
import java.util.HashMap;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class MapLoader {
    HashMap<String, Room> rooms = new HashMap<>();
    HashMap<String,String> slots = new HashMap<>();
    private String layoutFile;
    private String contentFile;

    public MapLoader(String layoutFile, String contentFile) {
        this.layoutFile = layoutFile;
        this.contentFile = contentFile;
    }

    private ArrayList<String> readLines(String fileName) throws IOException {
        ArrayList<String> result = new ArrayList<>();
        for(String line : Files.readAllLines(Path.of(fileName))) {
            line = line.trim();
            if(line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            result.add(line);
        }
        return result;
    }

    private int parseAmount(String text, String line) throws MapFileException {
        try {
            return Integer.parseInt(text);
        }
        catch(NumberFormatException e) {
            throw new MapFileException("NOT A NUMBER: " + text);
        }
    }
    
    public GameMap load() throws IOException, MapFileException {
        ArrayList<String> validInputs = new ArrayList<>();
        validInputs.add("ROOM");
        validInputs.add("EXIT");
        validInputs.add("START");
        validInputs.add("LOCKED");
        validInputs.add("ITEM_SLOT");
        validInputs.add("NPC_SLOT");
        
        ArrayList<String> contentLines = readLines(contentFile);
        for(String line : contentLines) {
            String[] parts = line.split(";");
            if(parts[0].equals("ROOM")) {
                if(parts.length != 4) {
                    throw new MapFileException("ROOM HAS THE WRONG AMOUNT OF PARAMETERS.");
                }
                if(rooms.containsKey(parts[1])) {
                    throw new MapFileException("DUPLICATE ID." + parts[1]);
                }
                Room room = new Room(parts[2], parts[3]);
                rooms.put(parts[1], room);
            }
        }

        ArrayList<String> layoutLines = readLines(layoutFile);
        for(String line : layoutLines) {
            String[] parts = line.split(" ");
            if(!validInputs.contains(parts[0])) {
                throw new MapFileException("UNKNOWN LINE " + parts[0]);
            }
        }
        ArrayList<String> lockedRooms = new ArrayList<>();
        HashMap<String,String> lockedSlots = new HashMap<>();
        for(String line : layoutLines) {
            String[] parts = line.split(" ");
            if(parts[0].equals("LOCKED")) {
                lockedRooms.add(parts[1]);
                lockedSlots.put(parts[2],parts[1]);
            }
        }
        
        for(String line : layoutLines) {
            String[] parts = line.split(" ");
            if(parts[0].equals("EXIT")) {
                boolean locked = lockedRooms.contains(parts[3]);
                Room source = rooms.get(parts[1]);
                Room destination = rooms.get(parts[3]);
                if(destination == null) {
                    throw new MapFileException("NO DESTINATION." + parts[3]);
                }
                if(source == null) {
                    throw new MapFileException("NO SOURCE ROOM." + parts[1]);
                }
                source.addExit(new Exit(parts[2],destination,locked));
            }
        }

        Room startingRoom = null;
        for(String line: layoutLines) {
            String[] parts = line.split(" ");
            if(parts[0].equals("START")) {
                if(rooms.get(parts[1]) != null) {
                    startingRoom = rooms.get(parts[1]);
                }
            }
        }
        if(startingRoom == null) {
            throw new MapFileException("NO START ROOM FOUND.");
        }

        for(String line: layoutLines) {
            String[] parts = line.split(" ");
            if(parts[0].equals("ITEM_SLOT")) {
                if(parts.length != 2 && parts.length != 3) {
                    throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                }
                if(!rooms.containsKey(parts[1])) {
                    throw new MapFileException("UNKNOWN ROOM" + line);
                }
                String key = "";
                if(parts.length == 3) {
                    key = parts[2];
                }
                else {
                    key = parts[1];
                }

                if(slots.containsKey(key)) {
                    throw new MapFileException("DUPLICATE" + key);
                }
                slots.put(key,parts[1]);
            }
        }
        GameMap map = new GameMap(startingRoom);

        for(String line : contentLines) {
            String[] parts = line.split(";");
            if(parts[0].equals("RESOURCE")) {
                
                if(parts.length != 3) {
                    throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                }
                try {
                    int amount = Integer.parseInt(parts[2]);
                    map.addResource(parts[1], amount);
                }
                catch(NumberFormatException e) {
                    throw new MapFileException("NOT A NUMBER: " + parts[2]);
                }
            }

            if(parts[0].equals("NPC")) {
                if(parts.length != 4) {
                    throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                }
                Room room = rooms.get(parts[1]);
                if(room == null) {
                    throw new MapFileException("ROOM DOES NOT EXIST " + parts[1]);
                }
                room.addNpc(new Npc(parts[2],"FILLER",parts[3]));
            }

            if(parts[0].equals("MACHINE")) {
                if(parts.length != 8 && parts.length != 10) {
                    throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                }
                Room room = rooms.get(parts[1]);
                if(room == null) {
                    throw new MapFileException("ROOM DOES NOT EXIST " + parts[1]);
                }
                if(parts[2].equals("PRODUCER")) {
                    if(parts.length != 8) {
                        throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                    }
                    int amount = parseAmount(parts[7],line);
                    ProducerMachine machine = new ProducerMachine(parts[3],parts[4],amount,parts[6]);
                    machine.setMachineStatus(parts[5].equals("ON"));
                    room.addMachine(machine);
                    map.addMachine(machine);
                }
                else if(parts[2].equals("CONSUMER")) {
                    if(parts.length != 8) {
                        throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                    }
                    int amount = parseAmount(parts[7],line);
                    ConsumerMachine machine = new ConsumerMachine(parts[3],parts[4],amount,parts[6]);
                    machine.setMachineStatus(parts[5].equals("ON"));
                    room.addMachine(machine);
                    map.addMachine(machine);
                }

                else if(parts[2].equals("CONVERTER")) {
                    if(parts.length != 10) {
                        throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                    }
                    int usedAmount = parseAmount(parts[7],line);
                    int madeAmount = parseAmount(parts[9],line);
                    ConverterMachine machine = new ConverterMachine(parts[3],parts[4],madeAmount,parts[8],usedAmount,parts[6]);
                    machine.setMachineStatus(parts[5].equals("ON"));
                    room.addMachine(machine);
                    map.addMachine(machine);
                }

                else {
                    throw new MapFileException("UNKNOWN MACHINE TYPE" + parts[2]);
                }
            }

            if(parts[0].equals("ITEM")) {
                if(parts.length != 5) {
                    throw new MapFileException("INCORRECT NUMBER OF PARAMETERS");
                }
                String roomId = slots.get(parts[1]);
                if(roomId == null) {
                    throw new MapFileException("NO ROOM ID " + parts[1]);
                }
                Room room = rooms.get(roomId);
                if(room == null) {
                    throw new MapFileException("NO ROOM " + parts[1]);
                }
                String lockedId = lockedSlots.get(parts[1]);
                if(lockedId != null) {
                    Room lockedRoom = rooms.get(lockedId);

                    Room roomExit = null;
                    for(Room r : rooms.values()) {
                        for(Exit e : r.getAllExits()) {
                            if(e.getDestination() == lockedRoom) {
                                roomExit = r;
                            }
                        }
                    }
                    if(roomExit == null) {
                        throw new MapFileException("NO EXIT TO " + lockedId);
                    }

                    Key key = new Key(parts[2],parts[3],roomExit,parts[4]);
                    for(Room r : rooms.values()) {
                        for(Exit e : r.getAllExits()) {
                            if(e.getDestination() == lockedRoom) {
                                key.addTarget(e);
                            }
                        }
                    }
                    room.addItem(key);
                }
                else {
                    room.addItem(new Item(parts[2],parts[3],room,parts[4]));
                }
            }
        }

        return map;
    }
}
