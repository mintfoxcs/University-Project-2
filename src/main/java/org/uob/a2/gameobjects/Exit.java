package org.uob.a2.gameobjects;

public class Exit {

    private String name;
    private Room destination;
    private boolean locked;

    public Exit(String name, Room destination, boolean locked) {
        this.name = name.toLowerCase();
        this.destination = destination;
        this.locked = locked;
    }

    public String getName() {
        return name;
    }
    
    public Room getDestination() {
        return destination;
    }
    
    public boolean getLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }
}
