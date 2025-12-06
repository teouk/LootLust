package model;

import java.io.Serializable;

public class ItemState implements Serializable {

    private String type;
    private int x;
    private int y;
    private boolean collected;

    // Optional fields specific to item types
    private boolean exploded; // Bomb
    private boolean triggered; // Bomb
    private boolean locked; // Door
    private boolean open; // Gate

    public ItemState(String type, int x, int y, boolean collected, boolean exploded,
                     boolean triggered, boolean locked, boolean open) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.collected = collected;
        this.exploded = exploded;
        this.triggered = triggered;
        this.locked = locked;
        this.open = open;
    }

    // Getters
    public String getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isCollected() {
        return collected;
    }

    public boolean isExploded() {
        return exploded;
    }

    public boolean isTriggered() {
        return triggered;
    }

    public boolean isLocked() {
        return locked;
    }

    public boolean isOpen() {
        return open;
    }
}
