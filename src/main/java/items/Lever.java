package items;

import entity.Entity;
import entity.Player;
import entity.SmartThief;
import model.Level;
import utils.Colours;

/**
 * Represents a lever item placed on the board.
 * When activated by a player or smart thief, the lever removes all gates
 * that share the same colour. Once used, the lever is removed permanently.
 * <p>This provides the colour-based unlocking mechanic: a red lever only
 * opens red gates, a green lever opens green gates, and so on.</p>
 * @author yousif
 * @version 1.0
 */
public class Lever extends Item {
    /** The colour associated with this lever. */
    private final Colours colours;

    /**
     * Creates a coloured lever positioned on the grid.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     * @param colours the colour this lever matches
     */
    public Lever(int x, int y, Colours colours) {
        super(x, y);
        this.colours = colours;
    }

    /**
     * Returns the colour associated with this lever.
     * @return colours
     */
    public Colours getColours() {
        return colours;
    }

    /**
     * Returns the symbol representing this item on the board.
     * @return The lever symbol.
     */
    @Override
    public String getSymbol() {
        return "L";
    }

    /**
     * Levers are collectable.
     * @return true
     */
    @Override
    public boolean isCollectable() {
        return true;
    }

    /**
     * Returns the path to the lever sprite.
     * @return the lever sprite path
     */
    @Override
    protected String getSpritePath() {
        String base = "src/main/resources/images/items/";

        if (colours == Colours.RED) {
            return base + "redlever.png";
        } else if (colours == Colours.GREEN) {
            return base + "greenLever.png";
        }
        // default fallback
        return base + "redlever.png";
    }

    /**
     * Defines how the lever reacts when interacted with.
     * If a player or smart thief reaches the lever,
     * all gates of the same colour are removed from the level,
     * and the lever itself is also removed.
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
        if (isCollected()) {
            return;
        }

        if (entity instanceof Player || entity instanceof SmartThief) {
            // Remove all gates with matching colour
            for (Item item : new java.util.ArrayList<>(level.getItems())) {
                if (item instanceof Gate gate
                        && gate.getColour() != null
                        && gate.getColour().equals(colours)) {

                    level.removeItem(gate);
                }
            }
            // Remove lever after use
            level.removeItem(this);
        }
    }
}
