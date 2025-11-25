package entity;

import utils.Directions;
import javafx.scene.image.Image;

import java.io.FileInputStream;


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
    protected Image sprite;

    public Entity(int x, int y, Directions direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.isAlive = true;
        loadSprite();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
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

    public Image getSprite() {
        return sprite;
    }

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

    public abstract String getEntityType();
    public abstract String getSpritePath();
}
