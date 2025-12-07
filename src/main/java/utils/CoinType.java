package utils;

/**
 * Represents the different types of collectible loot currencies.
 * Each coin type defines:
 *   a symbol used for board display
 *   a score value awarded when collected
 *   a file path for its sprite image
 *
 * The player’s score increases based on the value of the collected item,
 * and the game engine uses the sprite path to render each coin inside the UI.
 *
 * @author yousif
 * @version 1.0
 */
public enum CoinType {
    CENT("¢", 1, "src/main/resources/images/items/cent.png"),
    COIN("$", 5, "src/main/resources/images/items/coin.png"),
    RUBY("R", 7, "src/main/resources/images/items/ruby.png"),
    GOLD("G", 10, "src/main/resources/images/items/gold.png"),
    DIAMOND("D", 15, "src/main/resources/images/items/diamond.png");

    private final String symbol;
    private final int value;
    private final String spritePath;

    CoinType(String symbol, int value, String spritePath) {
        this.symbol = symbol;
        this.value = value;
        this.spritePath = spritePath;
    }

    //Getters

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
