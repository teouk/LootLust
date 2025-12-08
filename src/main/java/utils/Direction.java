package utils;

/**
 * Represents the directions where entities can move in the game.
 * @author Teoman Pisenis
 * @version 1.0
 */
public enum Direction {
    /** Directions in which entities can move. */
    UP(0, -1),
    /** Directions in which entities can move. */
    RIGHT(1, 0),
    /** Directions in which entities can move. */
    DOWN(0, 1),
    /** Directions in which entities can move. */
    LEFT(-1, 0);

    /** Delta-x values for each direction. */
    private final int dx;
    /** Delta-y values for each direction. */
    private final int dy;

    /**
     * Constructor for Direction enum.
     * @param dx X coordinate change.
     * @param dy Y coordinate change.
     */
    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Returns the delta-x and delta-y values for this direction.
     * @return delta-x and delta-y values
     */
    public int getDx() {
        return dx;
    }

    /**
     * Returns the delta-y value for this direction.
     * @return delta-y value
     */
    public int getDy() {
        return dy;
    }

    /**
     * Returns the opposite direction of this direction.
     * @return opposite direction
     */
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

    /**
     * Rotates the direction clockwise by 90 degrees.
     * @return rotated direction
     */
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

    /**
     * Rotates the direction counterclockwise by 90 degrees.
     * @return rotated direction
     */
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
