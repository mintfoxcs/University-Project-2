package org.uob.a2.gameobjects;

public class CombinedCondition implements EndCondition {
    private EndCondition first;
    private EndCondition second;

    public CombinedCondition(EndCondition first, EndCondition second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public boolean isMet(GameMap map) {
         return first.isMet(map) && second.isMet(map);
    }

    @Override
    public String getMessage() {
        return "YOU STARE AT THE CONVERTER INTENSELY AS THE AMOUNT OF FRAGMENTS CREATED TICKS TO 5. YOU DID IT! YOU BEAR A GRIN ON YOUR FACE AS YOU PREPARE TO GO HOME, UNTIL YOU CHECK YOUR TALISMAN. YOU ARE OUT OF TIME AND POWER. YOU DROP TO YOUR KNEES AS THE CONVERTER AND YOUR FRAGMENTS SLOWLY DISSIPATE IN FRONT OF YOU." + "\n" +  "YOU LOSE. GAME OVER";
    }
}