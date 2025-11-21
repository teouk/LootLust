package utils;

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