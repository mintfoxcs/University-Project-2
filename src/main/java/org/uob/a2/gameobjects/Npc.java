package org.uob.a2.gameobjects;

public class Npc extends GameObject {

    private String dialogue;

    public Npc(String name, String description, String dialogue) {
        super(name,description) ;
        this.dialogue = dialogue;
    }

    public String getDialogue() {
        return dialogue;
    }
}
