package model;

import java.util.ArrayList;
import utils.Colours;

/**
 * The class that is used to create the tile layout of the game
 * @author Femi
 */
public class Tile {
    /** The colours of the tile. */
    private final Colours[] tileColours;
    /** The objects that can be placed on the tile. */
    private ArrayList<Object> tileObjects;

    /**
     * Creates a tile with the given colour.
     * @param colourString the colour of the tile as a string of 4 characters
     */
    public Tile(String colourString) {
        if (colourString.length() != 4) {
            System.out.println("Invalid colour string");
        }
        this.tileColours = new Colours[4];
        for (int i = 0; i < 4; i++) {
            this.tileColours[i] = Colours.fromChar(colourString.charAt(i));
        }
    }

    /**
     * Checks if the tile has a colour that is present in another tile.
     * @param other the other tile
     * @return true if the tile has a colour
     * that is present in the other tile, false otherwise
     */
    public boolean isMutualColour(Tile other) {
        for (Colours c : this.tileColours) {
            if (other.hasColour(c)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if the tile has a given colour.
     * @param colour the colour to check for
     * @return true if the tile has the colour, false otherwise
     */
    public boolean hasColour(Colours colour) {
        for (Colours c : tileColours) {
            if (c == colour) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets the colours of the tile.
     * @return the colours of the tile
     */
    public Colours[] getTileColours() {
        return tileColours;
    }

    /**
     * Gets the objects that can be placed on the tile.
     * @return the objects that can be placed on the tile
     */
    public ArrayList<Object> getTileObjects() {
        return tileObjects;
    }

    /**
     * Sets the objects that can be placed on the tile.
     * @param tileObjects the objects that can be placed on the tile
     */
    public void setTileObjects(ArrayList<Object> tileObjects) {
        this.tileObjects = tileObjects;
    }
}
