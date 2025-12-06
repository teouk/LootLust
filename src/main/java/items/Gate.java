package items;

import entity.Entity;
import model.Level;
import utils.Colours;

public class Gate extends Item {

    private Colours colour;
    private boolean open;

    public Gate(int x, int y, Colours colour) {
        super(x, y);
        this.colour = colour;
        this.open = false;
    }

    public Colours getColour() {
        return colour;
    }

    public boolean isOpen() {
        return open;
    }

    public void open() {
        this.open = true;
    }

    public void setOpen(boolean open) { this.open = open; } // Needed for loading game

    public boolean isBlocking() {
        return !isOpen(); // Correct - call the method
    }



    @Override
    public String getSymbol() {
        if (open) {
            return "D";
        }  else {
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

        // Only RED or GREEN are expected for gates
        if (colour == Colours.RED) {
            return base + "redgate.png";
        } else if (colour == Colours.GREEN) {
            return base + "greenGate.png";
        }

        // in case other colours slip in
        return base + "gate_red.png";
    }



    @Override
    public void interact(Entity entity, Level level) {
        // A gate itself does not react to interaction.
        // Player and NPC movement logic should respect whether the gate is open.
        // Bomb logic already treats gates as indestructible.
    }

}
