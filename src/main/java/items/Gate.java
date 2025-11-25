package items;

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
        return "src/main/resources/images/items/gate.png";
    }
}
