package utils;

/**
 *
 * Represents the directions where entities can move in the game.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public enum Direction {
    UP(0, -1),
    RIGHT(1, 0),
    DOWN(0, 1),
    LEFT(-1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() { return dx; }
    public int getDy() { return dy; }

    public Direction opposite() {
        if (this == Direction.UP) {
            return DOWN;
        } else if (this == Direction.DOWN) {
            return UP;
        } else if (this == Direction.LEFT) {
            return RIGHT;
        } else if (this == Direction.RIGHT) {
            return LEFT;
        }
        return this;
    }

    public Direction rotateLeft() {
        if (this == Direction.UP) {
            return LEFT;
        } else if (this == Direction.LEFT) {
            return DOWN;
        } else if (this == Direction.DOWN) {
            return RIGHT;
        } else if (this == Direction.RIGHT) {
            return UP;
        }
        return this;
    }

    public Direction rotateRight() {
        if (this == Direction.UP) {
            return RIGHT;
        } else if (this == Direction.RIGHT) {
            return DOWN;
        } else if (this == Direction.DOWN) {
            return LEFT;
        } else if (this == Direction.LEFT) {
            return UP;
        }
        return this;
    }
}
