package Items;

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
}
