package items;


import entity.Entity;
import entity.NPC;
import entity.Player;
import entity.SmartThief;
import model.Level;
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
    private CoinType coinType;


    /**
     * Constructs a loot item.
     *
     * @param price         value provided by the loot.
     * @param coinType      type of currency this loot provides.
     */
    public Loot(boolean isCollectable, String objImg, float price, CoinType coinType) {
        super(isCollectable, objImg);
        this.price = price;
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

    @Override
    public void interact(Entity entity, Level level) {
        if (isCollected()) {
            return;
        }
        if (entity instanceof Player player) {
            player.addScore(getValue());
            System.out.println("Player collected loot! Score: " + player.getScore());
            setCollected(true);
            level.removeItem(this);
        }
        if (entity instanceof SmartThief) {
            System.out.println("Thief stole the loot!");
            setCollected(true);
            level.removeItem(this);
        }
    }
}
