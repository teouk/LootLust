package entity;

import utils.Directions;

/**
 * This stores and manages entity types and their movements
 * while validating their intended direction moves.
 *
 * @author Teoman Pisenis
 */
public abstract class Entity {
    protected int x;
    protected int y;
    protected Directions direction;
    protected boolean isAlive;

    public Entity(int x, int y, Directions direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.isAlive = true;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Directions getDirection() {
        return direction;
    }

    public void setDirection(Directions direction) {
        this.direction = direction;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void kill() {
        isAlive = false;
    }

    public abstract String getEntityType();
}
