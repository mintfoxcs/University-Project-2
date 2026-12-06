package org.uob.a2.gameobjects;
import java.util.*;

public class Key extends Item {
    
    private ArrayList<Exit> targets = new ArrayList<>();

    public Key(String name, String description, Room usedIn, String usedText) {
        super(name,description,usedIn,usedText);
    }

    public void addTarget(Exit target) {
        targets.add(target);
    }

    @Override
    public String use(GameMap map) {
        boolean inRightRoom = false;
        for(Exit exit: targets) {
            if(map.getCurrentRoom().getAllExits().contains(exit)) {
                inRightRoom = true;
            }
        }
        if(!inRightRoom) {
            return "WRONG ROOM TO USE KEY.";
        }
        boolean anyUnlocked = false;
        for(Exit exit : targets) {
            if(exit.getLocked()) {
                exit.setLocked(false);
                map.getScore().unlock();
                anyUnlocked = true;
            }
        }
        if(!anyUnlocked) {
            return "EXIT IS ALREADY OPEN.";
        }
        return getUsedText();
    }
}
