package org.uob.a2.gameobjects;

public class Item extends GameObject {

    private Room usedIn;
    private String usedText;

    //Constructor
    public Item(String name, String description, Room usedIn, String usedText) {
        super(name, description);
        this.usedIn = usedIn;
        this.usedText = usedText;
    }

    //Getter Methods
    public Room getUsedIn() {
        return usedIn;
    }

    public String getUsedText() {
        return usedText;
    }

    public String use(GameMap map) {
        if (usedIn != map.getCurrentRoom()) {
            return this.getName() + " USED IN WRONG ROOM.";
        }
        return usedText;
    }
}
