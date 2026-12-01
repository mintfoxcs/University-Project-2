package org.uob.a2.loader;
import java.io.IOException;
import org.uob.a2.gameobjects.GameMap;
import org.uob.a2.gameobjects.Room;
import org.uob.a2.gameobjects.Exit;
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
    
    public GameMap load() throws IOException, MapFileException {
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
        ArrayList<String> lockedRooms = new ArrayList<>();
        for(String line : layoutLines) {
            String[] parts = line.split(" ");
            if(parts[0].equals("LOCKED")) {
                lockedRooms.add(parts[1]);
            }
        }
        
        for(String line: layoutLines) {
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
            if()
        }


            
        GameMap map = new GameMap(startingRoom);
        return null;
    }
}
