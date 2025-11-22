package utils;

/**
 *
 * Represents the four type of loots .
 *
 * @author yousif ageel
 * @version 1.0
 */

public enum CoinType {
    CENT("¢", 1, "images/items/cent.png"),
    COIN("$", 5, "images/items/coin.png"),
    GOLD("G", 10, "images/items/gold.png"),
    DIAMOND("D", 15, "images/items/diamond.png"),;

    private final String symbol;
    private final int value;
    private final String spritePath;

    CoinType(String symbol, int value, String spritePath) {
        this.symbol = symbol;
        this.value = value;
        this.spritePath = spritePath;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getValue() {
        return value;
    }

    public String getSpritePath() {
        return spritePath;
    }
}
