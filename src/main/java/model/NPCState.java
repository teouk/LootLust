package model;

import utils.Direction;

import java.io.Serializable;

public class NPCState implements Serializable {

    private String type;
    private int x;
    private int y;
    private Direction direction;
    private boolean alive;

    // Optional field for floor following thief
    private String followColour;

    public NPCState(String type, int x, int y, Direction direction, boolean alive, String followColour) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.alive = alive;
        this.followColour = followColour; // Should be null if not applicable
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

    public Direction getDirection() {
        return direction;
    }

    public boolean isAlive() {
        return alive;
    }

    public String getFollowColour() {
        return followColour;
    }
}
