package items;

import entity.Entity;
import entity.Player;
import entity.SmartThief;
import model.Level;
import utils.CoinType;

/**
 * Represents a loot item that can be collected by the player or stolen by NPCs.
 * Loot increases a player's score based on a coin type value.
 * @author yousif
 * @version 1.0
 */
public class Loot extends Item {
    /** The score value provided by this loot. */
    private float price;
    /** The type of currency associated with this loot. */
    private CoinType coinType;

    /**
     * Creates a loot item positioned on the grid.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     * @param coinType the type of coin this loot represents
     */
    public Loot(int x, int y, CoinType coinType) {
        super(x, y);
        this.coinType = coinType;
    }

    /**
     * Returns the price of this loot.
     * @return price
     */
    public float getPrice() {
        return price;
    }

    /**
     * Sets the price of this loot.
     * @param price new price
     */
    public void setPrice(float price) {
        this.price = price;
    }

    /**
     * Returns the coin type associated with this loot.
     * @return coin type
     */
    public CoinType getCoinType() {
        return coinType;
    }

    /**
     * Sets the coin type associated with this loot.
     * @param coinType new coin type
     */
    public void setCoinType(CoinType coinType) {
        this.coinType = coinType;
    }

    /**
     * Returns the score value provided by this loot.
     * @return score value based on the coin type
     */
    public int getValue() {
        return coinType.getValue();
    }

    /**
     * Returns the symbol associated with this loot.
     * @return symbol
     */
    @Override
    public String getSymbol() {
        return coinType.getSymbol();
    }

    /**
     * Loot items are collectable.
     * @return true
     */
    @Override
    public boolean isCollectable() {
        return true;
    }

    /**
     * Returns the path to the loot sprite.
     * @return the loot sprite path
     */
    @Override
    protected String getSpritePath() {
        return getCoinType().getSpritePath();
    }

    /**
     * Defines behaviour when a player or NPC interacts with this loot.
     * Players collect the loot and gain score; smart thieves steal it.
     * @param entity the interacting entity
     * @param level the current game level
     */
    @Override
    public void interact(Entity entity, Level level) {
        if (isCollected()) {
            return;
        }

        if (entity instanceof Player player) {
            player.addScore(getValue());
            setCollected(true);
            level.removeItem(this);
        } else if (entity instanceof SmartThief) {
            setCollected(true);
            level.removeItem(this);
        }
    }
}
