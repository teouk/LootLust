package model;

import java.util.ArrayList;

import javafx.scene.paint.Color;
import utils.Colours;
/**
 * The class that is used to create the tile layout of the game
 * @author Femi
 */
public class Tile {
    private int x;
    private int y;
    private final Colours[] tileColours;
    private ArrayList<Object> tileObjects;

    public Tile(int x, int y, Color[] tileColour) {
        this.x = x;
        this.y = y;
        this.tileColours = new Colours[tileColour.length];
    }

    public Tile(Colours top, Colours right, Colours bottom, Colours left) {
        this.tileColours = new Colours[]{top, right, bottom, left};
    }

    public Tile(String colourString) {
        if (colourString.length() != 4) {
            System.out.println("Invalid colour string");
        }
        this.tileColours = new Colours[4];
        for (int i = 0; i < 4; i++) {
            this.tileColours[i] = Colours.fromChar(colourString.charAt(i));
        }
    }

    public boolean isMutualColour(Tile other) {
        for (Colours c : this.tileColours) {
            if (other.hasColour(c)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasColour(Colours colour) {
        for (Colours c : tileColours) {
            if (c == colour) {
                return true;
            }
        }
        return false;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;  
    }

    public Colours[] getTileColours() {
        return tileColours;
    }

    public ArrayList<Object> getTileObjects() {
        return tileObjects;
    }

    public void setTileObjects(ArrayList<Object> tileObjects) {
        this.tileObjects = tileObjects;
    }
}
