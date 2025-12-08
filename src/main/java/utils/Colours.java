package utils;

/**
 * Represents the available tile and item colours used in the game.
 * Each colour defines:
 *  - a character code for map representation
 *  - a visual colour used when rendering in JavaFX
 * Colours are used by tiles, gates, levers, and NPC logic.
 * Matching colours determine movement rules and unlocking mechanics.
 * @author Teoman Pisenis
 * @version 1.0
 */
public enum Colours {
    /** Default colour for tiles and items. */
    RED('R'),
    /** Default colour for tiles and items. */
    GREEN('G'),
    /** Default colour for tiles and items. */
    BLUE('B'),
    /** Default colour for tiles and items. */
    YELLOW('Y'),
    /** Default colour for tiles and items. */
    CYAN('C'),
    /** Default colour for tiles and items. */
    MAGENTA('M');

    /** Character code used to represent this colour in map files. */
    private final char code;

    /**
     * Constructor for Colours enum.
     * @param code character code used to represent this colour in map files
     */
    Colours(char code) {
        this.code = code;
    }

    /**
     * Returns the colour associated with a given character code.
     * @param c character code
     * @return colour associated with the character code,
     * or null if none exists
     */
    public static Colours fromChar(char c) {
        for (Colours color : values()) {
            if (color.code == c) {
                return color;
            }
        }
        return null;
    }

    /**
     * Helper method to convert a Colours enum to a JavaFX Colour.
     * @return JavaFX Colour corresponding to these Colours enum
     */
    public javafx.scene.paint.Color toFXColor() {
        return switch (this) {
            case RED -> javafx.scene.paint.Color.RED;
            case GREEN -> javafx.scene.paint.Color.GREEN;
            case BLUE -> javafx.scene.paint.Color.BLUE;
            case YELLOW -> javafx.scene.paint.Color.YELLOW;
            case CYAN -> javafx.scene.paint.Color.CYAN;
            case MAGENTA -> javafx.scene.paint.Color.MAGENTA;
            default -> javafx.scene.paint.Color.WHITE;
        };
    }
}
