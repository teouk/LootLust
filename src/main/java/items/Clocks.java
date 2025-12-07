package items;

import entity.Entity;
import entity.NPC;
import entity.Player;
import model.Level;

/**
 * Represents a clock item that adjusts the remaining game time.
 * Players gain time, while NPCs may steal time if they reach the clock first.
 * This item is removed once collected or stolen.
 *
 * @author yousif
 * @version 1.0
 */
public class Clocks extends Item {

    private double extraTime;
    private double inGameTime;

    /**
     * Creates a clock item with a collectable state and image reference.
     * @param isCollectable true if this item may be collected
     * @param objImg the sprite reference
     */
    public Clocks(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    /**
     * Creates a clock item positioned on the grid.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     * @param extraTime the time awarded or removed when collected
     */
    public Clocks(int x, int y, double extraTime) {
        super(x, y);
        this.extraTime = extraTime;
    }

    //GETTERS & SETTERS
    public double getExtraTime() {
        return extraTime;
    }

    public void setExtraTime(double extraTime) {
        this.extraTime = extraTime;
    }

    public double getInGameTime() {
        return inGameTime;
    }

    public void setInGameTime(double inGameTime) {
        this.inGameTime = inGameTime;
    }

    @Override
    protected String getSpritePath() {
        return "src/main/resources/images/items/clock.png";
    }

    @Override
    public String getSymbol() {
        return "";
    }

    @Override
    public boolean isCollectable() {
        return true;
    }

    /**
     * Defines how a clock reacts when interacted with.
     * Players gain time, while NPCs remove time.
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
        if (isCollected()) {
            return;
        }

        if (entity instanceof Player) {
            level.adjustTime(extraTime);
            setCollected(true);
            level.removeItem(this);
        }
        else if (entity instanceof NPC) {
            level.adjustTime(-extraTime);
            setCollected(true);
            level.removeItem(this);
        }
    }

}
