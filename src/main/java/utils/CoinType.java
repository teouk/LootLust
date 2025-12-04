package utils;

/**
 *
 * Represents the four type of loots.
 *
 * @author yousif ageel
 * @version 1.0
 */

public enum CoinType {
    CENT("¢", 1, "src/main/resources/images/items/cent.png"),
    COIN("$", 5, "src/main/resources/images/items/coin.png"),
    RUBY("R", 7, "src/main/resources/images/items/ruby.png"),
    GOLD("G", 10, "src/main/resources/images/items/gold.png"),
    DIAMOND("D", 15, "src/main/resources/images/items/diamond.png"),;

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
