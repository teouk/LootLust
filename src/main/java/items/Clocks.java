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
    /** The amount of time awarded or removed when collected. */
    private double extraTime;
    /** The remaining time in the game. */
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

    /**
     * Returns the amount of time awarded or removed when collected.
     * @return extraTime
     */
    public double getExtraTime() {
        return extraTime;
    }

    /**
     * Sets the amount of time awarded or removed when collected.
     * @param extraTime the extraTime to set
     */
    public void setExtraTime(double extraTime) {
        this.extraTime = extraTime;
    }

    /**
     * Returns the remaining time in the game.
     * @return inGameTime
     */
    public double getInGameTime() {
        return inGameTime;
    }

    /**
     * Sets the remaining time in the game.
     * @param inGameTime the inGameTime to set
     */
    public void setInGameTime(double inGameTime) {
        this.inGameTime = inGameTime;
    }

    /**
     * Returns the clock sprite path.
     * @return the clock sprite path
     */
    @Override
    protected String getSpritePath() {
        return "src/main/resources/images/items/clock.png";
    }

    /**
     * Returns an empty string, since clocks do not have a symbol.
     * @return an empty string
     */
    @Override
    public String getSymbol() {
        return "";
    }

    /**
     * Clocks are always collectable.
     * @return true
     */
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
        } else if (entity instanceof NPC) {
            level.adjustTime(-extraTime);
            setCollected(true);
            level.removeItem(this);
        }
    }
}
