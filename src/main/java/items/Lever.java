package items;

import entity.Entity;
import entity.Player;
import entity.SmartThief;
import model.Level;
import utils.Colours;

public class Lever extends Item {

    private Colours colours;

    public Lever(int x, int y, Colours colours) {
        super(x, y);
        this.colours = colours;
    }

    public Colours getColours() {
        return colours;
    }

    @Override
    public String getSymbol() {
        return "L";
    }

    @Override
    public boolean isCollectable() {
        return true;
    }

    @Override
    protected String getSpritePath() {
        String base = "src/main/resources/images/items/";

        if (colours == Colours.RED) {
            return base + "redlever.png";
        } else if (colours == Colours.GREEN) {
            return base + "greenLever.png";
        }

        // in case other colours slip in
        return base + "redlever.png";
    }


    @Override
    public void interact(Entity entity, Level level) {
        // If this lever has already been used or destroyed, do nothing
        if (isCollected()) {
            return;
        }

        if (entity instanceof Player || entity instanceof SmartThief) {
            // Remove all gates with the same colour as this lever
            for (Item item : new java.util.ArrayList<>(level.getItems())) {
                if (item instanceof Gate gate &&
                        gate.getColour() != null &&
                        gate.getColour().equals(colours)) {

                    level.removeItem(gate);
                }
            }

            // Remove this lever as well
            level.removeItem(this);
        }
    }
}

