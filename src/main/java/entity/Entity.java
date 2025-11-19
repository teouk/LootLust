package entity;
import utils.Directions;

/**
 * This stores and manages entity types and their movements
 * while validating their intended direction moves.
 *
 * @author Teoman Pisenis
 */
public abstract class Entity {
    protected Directions direction;

    /**
     * Create entity character
     * @param direction Direction which entity intends to move to.
     */
    public Entity(Directions direction) {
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

    public String getEntityTypeName() {
        if (this instanceof FlyingAssasin) {
            return "FA";
        } else {
            return "Unknown";
        }
    }
}
