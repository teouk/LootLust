package items;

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
        return "src/main/resources/images/items/lever.png";
    }
}
