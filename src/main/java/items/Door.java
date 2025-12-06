package items;

import entity.Entity;
import entity.NPC;
import entity.Player;
import entity.SmartThief;
import model.Level;

/**
 * Represents a door within the game.
 * A door can optionally function as an exit point for the player and may be locked by the gate.
 * <p>By default, doors are considered exit doors until levers are destroyed by bomb.</p>
 *
 * @author yousif ageel
 * @version 1.0
 */
public class Door extends Item {

    private boolean isExit = true;
    private boolean isLocked;


    /**
     * Constructs a door item.
     *
     */
    public Door(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

//    public Door(int x, int y) {
//        super(false, "images/items/door.png");
//    }

    /**
     * To get location of the door.
     * @param x width
     * @param y height
     */
    public Door(int x, int y) {
        super(x, y);
    }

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

    @Override
    public void interact(Entity entity, Level level) {
        // Door is never "collected"
        if (!(entity instanceof Player) && !(entity instanceof NPC)) {
            return;
        }

        boolean allItemsCollected = level.allRequiredItemsCollected();
        boolean timeExpired = level.isTimeUp();

        if (entity instanceof Player) {
            if (allItemsCollected && !timeExpired) {
                level.triggerWin(); // Player wins
            }
            // If player steps on door but not all items collected → nothing happens
        }
        else if (entity instanceof SmartThief) {
            if (allItemsCollected || timeExpired) {
                level.triggerLoss(); // NPC causes loss
            }
        }
    }

}
