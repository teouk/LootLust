package entity;

import model.Level;
import utils.Direction;

/**
 * Abstract class representing a non-player character (NPC).
 * @author Teoman Pisenis
 * @version 1.0
 */
public abstract class NPC extends Entity {
    /**
     * Constructs an NPC entity.
     * @param x Coordinate on the x-axis.
     * @param y Coordinate on the y-axis.
     * @param direction Direction the NPC is facing.
     */
    public NPC(int x, int y, Direction direction) {
        super(x, y, direction);
    }

    /**
     * Moves the NPC in the direction it is facing.
     * @param level the current level
     */
    public abstract void move(Level level);
}
