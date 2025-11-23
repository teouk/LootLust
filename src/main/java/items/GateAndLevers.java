package items;

import utils.GateColor;


/**
 * Represents a gate in the game that is controlled via lever.
 * The gate may have a specific color which must match the lever that controls it.
 * When leaver collected, the gate change its state to open.
 *
 *@author yousif ageel
 *@version 1.0
 */
public class GateAndLevers extends Item {

    private GateColor gateColor;
    private boolean isOpen;

    /**
     * Constructs a gate item.
     *
     */
    public GateAndLevers(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    public GateColor getGateColor() {
        return gateColor;
    }

    public void setGateColor(GateColor gateColor) {
        this.gateColor = gateColor;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    @Override
    protected String getSpritePath() {
        return "images/items/gatesandlevers.png";
    }

    @Override
    public String getSymbol() {
        return "";
    }

    @Override
    public boolean isCollectable() {
        return false;
    }
}
