package items;

import entity.Entity;
import entity.NPC;
import entity.Player;
import entity.SmartThief;
import model.Level;

/**
 * Represents a door within the game. A door can act as an exit point for the
 * player and determines whether the level is won or lost depending on game state.
 *
 * <p>A player wins by reaching the door after collecting all required items.
 * A smart thief can cause the player to lose if the thief reaches the door
 * after time expires or all items have been collected.</p>
 *
 * @author yousif
 * @version 1.0
 */
public class Door extends Item {

    private boolean isExit = true;
    private boolean isLocked;

    /**
     * Creates a door with a collectable state and sprite reference.
     * (Not normally used, kept for compatibility.)
     * @param isCollectable ignored for doors
     * @param objImg the sprite reference
     */
    public Door(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    /**
     * Creates a door positioned on the grid.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     */
    public Door(int x, int y) {
        super(x, y);
    }

    //GETTERS & SETTERS

    public boolean isExit() {
        return isExit;
    }

    public void setExit(boolean exit) {
        isExit = exit;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    @Override
    protected String getSpritePath() {
        return "src/main/resources/images/items/door.png";
    }

    @Override
    public String getSymbol() {
        return "";
    }

    @Override
    public boolean isCollectable() {
        return false;
    }

    /**
     * Defines how the door reacts when interacted with.
     * - Player wins if all required items are collected and time has not expired.
     * - Smart thieves trigger a loss if they reach the door after time expires
     *   or after all items are collected.
     *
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
        }
        else if (entity instanceof SmartThief) {
            if (allItemsCollected || timeExpired) {
                level.triggerLoss();
            }
        }
    }

}
