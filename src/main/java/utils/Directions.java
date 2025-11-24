package utils;

/**
 *
 * Represents the directions where entities can move in the game.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public enum Directions {
    UP(0, -1),
    RIGHT(1, 0),
    DOWN(0, 1),
    LEFT(-1, 0);

    private final int dx;
    private final int dy;

    Directions(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }

    public Directions opposite() {
        if (this == Directions.UP) {
            return DOWN;
        } else if (this == Directions.DOWN) {
            return UP;
        } else if (this == Directions.LEFT) {
            return RIGHT;
        } else if (this == Directions.RIGHT) {
            return LEFT;
        }
        return this;
    }

    public Directions rotateLeft() {
        if (this == Directions.UP) {
            return LEFT;
        } else if (this == Directions.LEFT) {
            return DOWN;
        } else if (this == Directions.DOWN) {
            return RIGHT;
        } else if (this == Directions.RIGHT) {
            return UP;
        }
        return this;
    }

    public Directions rotateRight() {
        if (this == Directions.UP) {
            return RIGHT;
        } else if (this == Directions.RIGHT) {
            return DOWN;
        } else if (this == Directions.DOWN) {
            return LEFT;
        } else if (this == Directions.LEFT) {
            return UP;
        }
        return this;
    }
}
