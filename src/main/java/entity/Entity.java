package entity;

import utils.Direction;
import javafx.scene.image.Image;
import java.io.FileInputStream;

/**
 * This stores and manages entity types and their movements
 * while validating their intended direction moves.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public abstract class Entity {
    /** Entity coordinates and facing direction. */
    protected int x;
    /** Entity coordinates and facing direction. */
    protected int y;
    /** Entity facing a direction. */
    protected Direction direction;
    /** Entity health. */
    protected boolean isAlive;
    /** Entity sprite. */
    protected Image sprite;

    /**
     * Constructor for entities.
     * @param x coordinate on the x-axis
     * @param y coordinate on the y-axis
     * @param direction facing direction
     */
    public Entity(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.isAlive = true;
        loadSprite();
    }

    /**
     * Returns the entity's x coordinate.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Returns the entity's y coordinate.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the entity's x coordinate.
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the entity's y coordinate.
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Returns the entity's facing direction.
     * @return direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the entity's facing direction.
     * @param direction new direction
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    /**
     * Checks if the entity is alive.
     * @return true if the entity is alive, false otherwise.
     */
    public boolean isAlive() {
        return isAlive;
    }

    /**
     * Kills the entity.
     */
    public void kill() {
        isAlive = false;
    }

    /**
     * Returns the entity's sprite.
     * @return sprite observable image
     */
    public Image getSprite() {
        return sprite;
    }

    /**
     * Loads the entity's sprite from the specified path.
     * If the sprite cannot be loaded, the sprite is set to null.
     */
    protected void loadSprite() {
        try {
            String spritePath = getSpritePath();
            if (spritePath != null) {
                sprite = new Image(new FileInputStream(spritePath));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            sprite = null;
        }
    }

    /**
     * Returns the entity type.
     * @return entity type as a string e.g. "P" for Player.
     */
    public abstract String getEntityType();

    /**
     * Returns the sprite path of the entity.
     * @return sprite path as a string.
     */
    public abstract String getSpritePath();
}
