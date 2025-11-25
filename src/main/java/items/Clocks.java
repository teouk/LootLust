package items;


/**
 * Represents a clock power-up within the game.
 * When collected, this item will add extra time to the game timer.
 *
 * @author yousif ageel
 * @version 1.0
 */
public class Clocks extends Item {

    private double extraTime;
    private double inGameTime;


    /**
     * Constructs a clock item.
     *
     */
    public Clocks(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    public Clocks(int x, int y, double extraTime) {
        super(x, y);
        this.extraTime = extraTime;
    }

    public double getExtraTime() {
        return extraTime;
    }

    public void setExtraTime(double extraTime) {
        this.extraTime = extraTime;
    }

    public double getInGameTime() {
        return inGameTime;
    }

    public void setInGameTime(double inGameTime) {
        this.inGameTime = inGameTime;
    }

    @Override
    protected String getSpritePath() {
        return "src/main/resources/images/items/clock.png";
    }

    @Override
    public String getSymbol() {
        return "";
    }

    @Override
    public boolean isCollectable() {
        return true;
    }
}
