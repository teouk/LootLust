package model;

import javafx.scene.paint.Color;
import utils.Colours;

import java.util.ArrayList;

public class Tile {
    private final int x;
    private final int y;
    private final Colours[] tileColour;
    private ArrayList<Object> tileObjects;

    public Tile(int x, int y, Color[] tileColour) {
        this.x = x;
        this.y = y;
        this.tileColour = new Colours[tileColour.length];
    }

    public boolean isMutualColour(Tile other) {
        for (int i = 0; i < tileColour.length; i++) {
            if (tileColour[i] != other.tileColour[i]) {
                return false;
            }
        }
        return true;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Colours[] getTileColour() {
        return tileColour;
    }

    public ArrayList<Object> getTileObjects() {
        return tileObjects;
    }

    public void setTileObjects(ArrayList<Object> tileObjects) {
        this.tileObjects = tileObjects;
    }
}
