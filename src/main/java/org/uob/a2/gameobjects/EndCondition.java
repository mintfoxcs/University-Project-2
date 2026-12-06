package org.uob.a2.gameobjects;

public interface EndCondition {

    boolean isMet(GameMap map);
    String getMessage();
}
