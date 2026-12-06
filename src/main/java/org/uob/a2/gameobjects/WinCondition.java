package org.uob.a2.gameobjects;

public class WinCondition implements EndCondition {

    @Override
    public boolean isMet(GameMap map) {
         return map.getAmount("FRAGMENTS") >= 5 ? true : false;
    }

    @Override
    public String getMessage() {
        return "WELL DONE. YOU HAVE COLLECTED ENOUGH FRAGMENTS TO REPAIR YOUR TIME TRAVEL TALISMAN AND TRAVERSE YOUR WAY HOME.";
    }
}