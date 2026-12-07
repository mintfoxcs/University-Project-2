    package org.uob.a2;
import org.uob.a2.loader.MapLoader;
import org.uob.a2.loader.MapFileException;
import org.uob.a2.gameobjects.GameMap;
import org.uob.a2.gameobjects.WinCondition;
import org.uob.a2.gameobjects.LoseCondition;
import org.uob.a2.gameobjects.CombinedCondition;
import org.uob.a2.parser.Parser;
import java.io.IOException;
import java.util.Scanner;



public class Main {

    public static void main(String[] args) {
        GameMap map = null;
        MapLoader mapLoader = new MapLoader("map/layout.txt","map/content.txt");
        try {
            map = mapLoader.load();
        }

        catch(MapFileException e) {
            System.out.println("COULDN'T LOAD THE GAME." + e.getMessage());
            return;
        }

        catch(IOException e) {
            System.out.println("COULDN'T LOAD THE GAME." + e.getMessage());
            return;
        }

        map.addEndCondition(new CombinedCondition(new WinCondition(), new LoseCondition()));
        map.addEndCondition(new LoseCondition());
        map.addEndCondition(new WinCondition());

        Scanner scanner = new Scanner(System.in);
        Parser parser = new Parser();

        System.out.println("Your name is Ewan Power. Currently in the year 4019, you decide to use all of your training and take a shot at earning the ability to time travel. To access this, you must complete a test to prove you are worthy of wielding the time-travel talisman. One chance. One shot at your dream. During your test, your arch nemesis sabotages you! You find yourself spiralling through hundreds of thousands of time periods. When you finally stop falling through time, you have no clue where you are or how to get home. With your time talisman broken into pieces, you have a limited amount of time to find the pieces hidden across the universe and get yourself back home, before you and the talisman are lost in time FOREVER. Will you navigate through millions of years successfully? Or will you crumble under the pressure...");
        System.out.println("");
        System.out.println("STATEMENTS:" + "\n" + "quit/exit - exits the game." + "\n" + "move <direction> - moves the player in any direction of your choosing." + "\n" + "look - see display information of a room/item." + "\n" + "take/get - grab an item if available." + "\n" + "use/activate <item> - use an item in your inventory." + "\n" + "talk/talk to <npc> - chat to an NPC if you are in the same room." + "\n" + "score - check your current score." + "\n" + "inventory - see the contents of your inventory." + "\n" + "map - View a map of the realms you have visited/are yet to visit." + "\n" + "status - shows the current tick and amount of every resource" + "\n" + "wait - lets one tick pass without doing anything else" + "\n" + "toggle <machine> - switches a machine on or off (this also ticks)");

        while(map.isRunning()) {
            System.out.print("> ");
            String input = scanner.nextLine();
            String reply = parser.parse(map,input);
            System.out.println(reply);
        }
        
        scanner.close();
    }
}
