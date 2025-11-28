package items;


import utils.CoinType;

/**
 * Represents a game loot item that the player can collect to gain currency or value.
 * Some loot items may require the player to reach a specific level before they
 * become collectible.
 *
 * <p>Example: A loot that gives gold coins but is only available after level 3.</p>
 *
 * @author yousif ageel
 * @version 1.0
 */


public class Loot extends Item {
    private float price;
    private boolean isLevelSuff;
    private int levelNo;
    private CoinType coinType;


    /**
     * Constructs a loot item.
     *
     * @param price         value provided by the loot.
     * @param isLevelSuff   whether the player's current level meets the requirement.
     * @param levelNo       level needed to collect the loot.
     * @param coinType      type of currency this loot provides.
     */
    public Loot(boolean isCollectable, String objImg, float price, boolean isLevelSuff, int levelNo, CoinType coinType) {
        super(isCollectable, objImg);
        this.price = price;
        this.isLevelSuff = isLevelSuff;
        this.levelNo = levelNo;
        this.coinType = coinType;
    }

    public Loot(int x, int y, CoinType coinType) {
        super(x, y);
        this.coinType = coinType;
    }

    //normal setters and getters
    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public boolean isLevelSuff() {
        return isLevelSuff;
    }

    public void setLevelSuff(boolean levelSuff) {
        isLevelSuff = levelSuff;
    }

    public int getLevelNo() {
        return levelNo;
    }

    public void setLevelNo(int levelNo) {
        this.levelNo = levelNo;
    }

    public CoinType getCoinType() {
        return coinType;
    }

    public void setCoinType(CoinType coinType) {
        this.coinType = coinType;
    }

    public int getValue() {
        return coinType.getValue();
    }

    @Override
    public String getSymbol() {
        return coinType.getSymbol();
    }

    @Override
    public boolean isCollectable() {
        return true;
    }

    @Override
    protected String getSpritePath() {
        return getCoinType().getSpritePath();
    }
}
