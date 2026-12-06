package org.uob.a2.gameobjects;

public class LoseCondition implements EndCondition {

    @Override
    public boolean isMet(GameMap map) {
        return map.getAmount("POWER") <= 0 || map.getTick() >= 30 ? true : false;
    }

    @Override
    public String getMessage() {
        return "AS YOU CONTINUE TO SCRAMBLE TO MAKE THE FRAGMENTS YOU NEED, THE FRAGMENT CONVERTOR BREAKS BEFORE YOUR EYES. YOU REALISE THAT THERE IS NO WAY HOME. YOU ARE STUCK IN THE PAST, FOREVER.... YOU LOSE.";
    }
}