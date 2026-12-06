package org.uob.a2;
import org.uob.a2.loader.MapLoader;
import org.uob.a2.loader.MapFileException;
import org.uob.a2.gameobjects.GameMap;
import java.io.IOException;


public class Main {

    public static void main(String[] args) {
        GameMap map = null;
        MapLoader mapLoader = new MapLoader("map/layout.txt","map/content.txt");
        try {
            map = mapLoader.load();
        }

        catch(MapFileException e) {
            System.out.println(e.getMessage("COULDN'T LOAD THE GAME."));
            return;
        }

        catch(IOException e) {
            System.out.println(e.getMessage("COULDN'T LOAD THE GAME."));
            return;
        }
    }
}
