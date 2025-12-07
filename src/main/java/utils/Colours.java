package utils;

/**
 * Represents the available tile and item colours used in the game.
 * Each colour defines:
 *  - a character code for map representation
 *  - a visual colour used when rendering in JavaFX
 *
 * Colours are used by tiles, gates, levers, and NPC logic.
 * Matching colours determine movement rules and unlocking mechanics.
 *
 * @author teoman
 * @version 1.0
 */
public enum Colours {
    RED('R'),
    GREEN('G'),
    BLUE('B'),
    YELLOW('Y'),
    CYAN('C'),
    MAGENTA('M');

    private final char code;

    Colours(char code) {
        this.code = code;
    }

    //Getters

    public char getCode() {
        return code;
    }

    public static Colours fromChar(char c) {
        for (Colours color : values()) {
            if (color.code == c) {
                return color;
            }
        }
        return null;
    }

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
