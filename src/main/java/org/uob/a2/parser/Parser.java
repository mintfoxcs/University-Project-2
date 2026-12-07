package org.uob.a2.parser;
import org.uob.a2.gameobjects.GameMap;
import org.uob.a2.gameobjects.Item;
import org.uob.a2.gameobjects.Exit;
import org.uob.a2.gameobjects.Npc;
import org.uob.a2.gameobjects.Machine;

public class Parser {

    public Parser() {}

    //Main parse method
    public String parse(GameMap map, String input) {
        input = input.toLowerCase();
        input = input.trim();
        String[] parts = input.split(" ",2);
        String tickText = "";
        switch (parts[0]) {
            
            //Commands with 1 word
            
            case "quit":
            case "exit":
                map.setRunning(false);
                return "SHUTTING DOWN.";
            
            case "help":
                return "STATEMENTS:" + "\n" + "quit/exit - exits the game." + "\n" + "move <direction> - moves the player in any direction of your choosing." + "\n" + "look - see display information of a room/item." + "\n" + "take/get - grab an item if available." + "\n" + "use/activate <item> - use an item in your inventory." + "\n" + "talk/talk to <npc> - chat to an NPC if you are in the same room." + "\n" + "score - check your current score." + "\n" + "inventory - see the contents of your inventory." + "\n" + "map - View a map of the realms you have visited/are yet to visit." + "\n" + "status - shows the current tick and amount of every resource" + "\n" + "wait - lets one tick pass without doing anything else" + "\n" + "toggle <machine> - switches a machine on or off (this also ticks)";
            
            case "score":
                return "SCORE: " + map.getScore().getScore();
            
            case "inventory":
                return map.getPlayer().getInventory();

            case "map":
                return map.drawMap();

            case "status":
                String text = "Tick: " + map.getTick() + "\n";
                for(String name : map.getResources().keySet()) {
                    text = text + name + ": " + map.getAmount(name) + "\n";   
                }
                return text;

            case "wait":
                return map.tick();
                
            //Commands with 2 words
            
            case "look":
                if(parts.length == 1) {
                    return map.getCurrentRoom().toString();
                }
                else {
                    Item found = map.getCurrentRoom().getItem(parts[1]);
                    if(found == null) {
                        return "ITEM NOT FOUND.";
                    }
                    else {
                        return "ITEM: " + found.getDescription();
                    }
                }
            
            case "take":
            case "get":
                if(parts.length == 1) {
                    return "SPECIFY THE ITEM YOU WANT TO TAKE.";
                }
                else {
                    Item found = map.getCurrentRoom().getItem(parts[1]);
                    if(found == null) {
                        return "NO ITEM TO TAKE.";
                    }
                    else {
                        map.getPlayer().addItem(found);
                        map.getCurrentRoom().removeItem(found);
                        tickText = map.tick();
                        return "SUCCESS. " + found.getName().toUpperCase() + " ADDED." + "\n" + tickText;
                    }
                }

            case "use":
            case "activate":
                if(parts.length == 1) {
                    return "UNABLE TO USE.";
                }
                
                Item found = map.getPlayer().getItem(parts[1]);
                if(found == null) {
                    return "ITEM NOT IN INVENTORY.";
                }
                String useText = found.use(map);
                tickText = map.tick();
                return useText + "\n" + tickText;

            case "talk":
                if(parts.length == 1) {
                    return "PLEASE SPECIFY THE NPC YOU WANT TO TALK TO. (e.g. 'Talk to wizard')";
                }
                String answer = parts[1];
                String result = "";
                if(answer.startsWith("to ")) {
                    answer = answer.substring(3);
                }
                Npc found2 = map.getCurrentRoom().getNpc(answer);
                if(found2 == null) {
                    result = "NPC NOT FOUND.";
                }
                else {
                    result = found2.getDialogue();
                    tickText = map.tick();
                }
                return result + "\n" + tickText;

            case "move":
                if(parts.length == 1) {
                    return "PLEASE SPECIFY THE DIRECTION YOU WANT TO MOVE IN.";
                }
                String movement = parts[1];
                Exit exit2 = map.getCurrentRoom().getExit(movement);
                if(exit2 == null) {
                    return "NOT A VALID EXIT.";
                }
                if(exit2.getLocked()) {
                    return "EXIT IS LOCKED. USE/FIND THE RELEVANT KEY.";
                }
                else {
                    map.setCurrentRoom(exit2.getDestination());
                    map.getScore().move();
                    tickText = map.tick();
                    return "MOVED INTO " + map.getCurrentRoom().toString() + "\n" + tickText;
                }

            case "toggle":
                if(parts.length == 1) {
                    return "PLEASE SPECIFY THE MACHINE YOU WISH TO ACTIVATE/DECATIVATE.";
                }
                String machineName = parts[1];
                Machine machine = map.getCurrentRoom().getMachine(machineName);

                if(machine == null) {
                    return "THIS MACHINE IS NOT IN THE ROOM YOU ARE IN.";
                }
                machine.toggle();
                String state = machine.isOn() ? "ON" : "OFF";
                tickText = map.tick();
                return "MACHINE TOGGLED. " + machine.getName()  + " IS NOW " + state + "\n" + tickText;
            
            default:
                return "INVALID INPUT. TRY AGAIN";
        }
    }
}
