package entity;
import utils.Directions;

/**
 * This stores and manages player types and their movements
 * while validating their intended direction moves.
 *
 * @author Teoman Pisenis
 */
public abstract class PlayerCharacter {
    protected Directions direction;

    /**
     * Create player character
     * @param direction Direction which player intends to move to.
     */
    public PlayerCharacter(Directions direction) {
        this.direction = direction;
    }

    public String getDirection() {
        if (direction == Directions.UP) {
            return "up";
        } else if (direction == Directions.DOWN) {
            return "down";
        } else if (direction == Directions.LEFT) {
            return "left";
        } else if (direction == Directions.RIGHT) {
            return "right";
        } else  {
            return "unknown";
        }
    }
}
