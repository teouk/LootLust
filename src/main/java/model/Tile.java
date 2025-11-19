package model;

import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Tile {
    private final int x;
    private final int y;
    private final boolean isWalkable;
    private final Color[] tileColour;
    private ArrayList<Object> tileObjects;

    public Tile(int x, int y, Color[] tileColour) {
        this.x = x;
        this.y = y;
        this.isWalkable = true;
        this.tileColour = tileColour;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isWalkable() {
        return isWalkable;
    }

    public Color[] getTileColour() {
        return tileColour;
    }

    public ArrayList<Object> getTileObjects() {
        return tileObjects;
    }

    public void setTileObjects(ArrayList<Object> tileObjects) {
        this.tileObjects = tileObjects;
    }
}
