package utils;

/**
 * Represents the different types of collectible loot currencies.
 * Each coin type defines:
 *   a symbol used for board displays
 *   a score value awarded when collected
 *   a file path for its sprite image
 * The player’s score increases based on the value of the collected item,
 * and the game engine uses the sprite path to render each coin inside the UI.
 * @author yousif
 * @version 1.0
 */
public enum CoinType {
    /** Enumerated constants for each coin type. */
    CENT("¢", 1, "src/main/resources/images/items/cent.png"),
    /** Enumerated constants for each coin type. */
    COIN("$", 5, "src/main/resources/images/items/coin.png"),
    /** Enumerated constants for each coin type. */
    RUBY("R", 7, "src/main/resources/images/items/ruby.png"),
    /** Enumerated constants for each coin type. */
    GOLD("G", 10, "src/main/resources/images/items/gold.png"),
    /** Enumerated constants for each coin type. */
    DIAMOND("D", 15, "src/main/resources/images/items/diamond.png");

    /** Symbol for each coin type. */
    private final String symbol;
    /** Value for each coin type. */
    private final int value;
    /** Sprite path for each coin type. */
    private final String spritePath;

    /**
     * Constructor for CoinType enum.
     * @param symbol Symbol of the coin type.
     * @param value Value of the coin type.
     * @param spritePath Sprite path of the coin type.
     */
    CoinType(String symbol, int value, String spritePath) {
        this.symbol = symbol;
        this.value = value;
        this.spritePath = spritePath;
    }

    /**
     * Returns the symbol of the coin type.
     * @return symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Returns the value of the coin type.
     * @return value
     */
    public int getValue() {
        return value;
    }

    /**
     * Returns the sprite path of the coin type.
     * @return spritePath
     */
    public String getSpritePath() {
        return spritePath;
    }
}
