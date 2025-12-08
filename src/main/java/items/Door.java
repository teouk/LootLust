package items;

import entity.Entity;
import entity.NPC;
import entity.Player;
import entity.SmartThief;
import model.Level;

/**
 * Represents a door within the game.
 * A door can act as an exit point for the player and determines whether
 * the level is won or lost depending on game state.
 * <p>A player wins by reaching the door after collecting all required items.
 * A smart thief can cause the player to lose if the thief reaches the door
 * after time expires or all items have been collected.</p>
 * @author yousif
 * @version 1.0
 */
public class Door extends Item {
    /** Whether the door is an exit point for the player. */
    private boolean isExit = true;
    /** Whether the door is locked. */
    private boolean isLocked;

    /**
     * Creates a door positioned on the grid.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     */
    public Door(int x, int y) {
        super(x, y);
    }

    /**
     * Returns whether the door is an exit point for the player.
     * @return true if the door is an exit point, false otherwise
     */
    public boolean isExit() {
        return isExit;
    }

    /**
     * Sets whether the door is an exit point for the player.
     * @param exit true if the door is an exit point, false otherwise
     */
    public void setExit(boolean exit) {
        isExit = exit;
    }

    /**
     * Returns whether the door is locked.
     * @return true if the door is locked, false otherwise
     */
    public boolean isLocked() {
        return isLocked;
    }

    /**
     * Sets whether the door is locked.
     * @param locked true if the door is locked, false otherwise
     */
    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    /**
     * Returns the door sprite path.
     * @return door sprite path
     */
    @Override
    protected String getSpritePath() {
        return "src/main/resources/images/items/door.png";
    }

    /**
     * Returns an empty string, since doors do not have a symbol.
     * @return an empty string
     */
    @Override
    public String getSymbol() {
        return "";
    }

    /**
     * Doors are not collectable.
     * @return false
     */
    @Override
    public boolean isCollectable() {
        return false;
    }

    /**
     * Defines how the door reacts when interacted with.
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
        if (!(entity instanceof Player) && !(entity instanceof NPC)) {
            return;
        }

        boolean allItemsCollected = level.allRequiredItemsCollected();
        boolean timeExpired = level.isTimeUp();

        if (entity instanceof Player) {
            if (allItemsCollected && !timeExpired) {
                level.triggerWin();
            }
        } else if (entity instanceof SmartThief) {
            if (allItemsCollected || timeExpired) {
                level.triggerLoss();
            }
        }
    }
}
