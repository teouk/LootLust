package items;

import entity.Entity;
import model.Level;
import utils.Colours;

/**
 * Represents a coloured gate that blocks player and NPC movement.
 * Gates remain closed until a matching lever is activated, at which point
 * they are removed from the level. Gates cannot be collected and are
 * indestructible to bomb explosions.
 * <p>A red gate unlocks only when a red lever is triggered,
 * and a green gate unlocks only when a green lever is triggered.</p>
 * @author yousif
 * @version 1.0
 */
public class Gate extends Item {
    /** The colour associated with this gate. */
    private final Colours colour;
    /** Whether the gate is currently open. */
    private boolean open;

    /**
     * Creates a coloured gate positioned on the grid.
     *
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     * @param colour the colour associated with this gate
     */
    public Gate(int x, int y, Colours colour) {
        super(x, y);
        this.colour = colour;
        this.open = false;
    }

    /**
     * Returns the colour associated with this gate.
     * @return the gate colour
     */
    public Colours getColour() {
        return colour;
    }

    /**
     * Returns whether the gate is currently open.
     * @return true if the gate is open, false otherwise
     */
    public boolean isOpen() {
        return open;
    }

    /**
     * Sets whether the gate is currently open.
     * @param open whether the gate should be open
     */
    public void setOpen(boolean open) {
        this.open = open;
    }

    /**
     * Returns whether the gate blocks movement.
     * @return true if the gate blocks movement, false otherwise
     */
    public boolean isBlocking() {
        return !isOpen();
    }

    /**
     * Returns the symbol representing this gate.
     * @return the gate symbol
     */
    @Override
    public String getSymbol() {
        if (open) {
            return "D";
        } else {
            return "?";
        }
    }

    /**
     * Gates are not collectable.
     * @return false
     */
    @Override
    public boolean isCollectable() {
        return false;
    }

    /**
     * Returns the path to the gate sprite.
     * @return the gate sprite path
     */
    @Override
    protected String getSpritePath() {
        String base = "src/main/resources/images/items/";

        if (colour == Colours.RED) {
            return base + "redgate.png";
        } else if (colour == Colours.GREEN) {
            return base + "greenGate.png";
        }

        // default fallback
        return base + "redgate.png";
    }

    /**
     * Gates do not react to the interaction directly.
     * Opening or removing a gate is handled externally by matching levers.
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
    }
}
