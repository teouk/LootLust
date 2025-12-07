package items;

import entity.Entity;
import model.Level;
import utils.Colours;

/**
 * Represents a coloured gate that blocks player and NPC movement.
 * Gates remain closed until a matching lever is activated, at which point
 * they are removed from the level. Gates cannot be collected and are
 * indestructible to bomb explosions.
 *
 * <p>A red gate unlocks only when a red lever is triggered,
 * and a green gate unlocks only when a green lever is triggered.</p>
 *
 * @author yousif
 * @version 1.0
 */
public class Gate extends Item {

    private Colours colour;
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

    //GETTERS & SETTERS

    public Colours getColour() {
        return colour;
    }

    public boolean isOpen() {
        return open;
    }

    public void open() {
        this.open = true;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public boolean isBlocking() {
        return !isOpen();
    }

    @Override
    public String getSymbol() {
        if (open) {
            return "D";
        } else {
            return "?";
        }
    }

    @Override
    public boolean isCollectable() {
        return false;
    }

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
     * Gates do not react to interaction directly.
     * Opening or removing a gate is handled externally by matching levers.
     *
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
        // Movement logic prevents entities from crossing a closed gate.
        // Gate does not perform an action upon interaction.
    }
}
