package items;

import entity.Entity;
import javafx.scene.image.Image;
import model.Level;

import java.io.FileInputStream;

/**
 * Represents a generic game item located on the map.
 * Items may be collectable or react to interaction within a level.
 * This class provides shared properties and behaviour for all item types.
 * @author yousif
 * @version 1.0
 */
public abstract class Item {
    /** Indicates whether the player can collect the item. */
    protected boolean isCollectable;
    /** The sprite path for the item. */
    protected String objImg;
    /** The item's position on the grid. */
    protected int x;
    /** The item's position on the grid. */
    protected int y;
    /** Indicates the player has collected an item. */
    protected boolean collected;
    /** The item's sprite image. */
    protected Image sprite;

    /**
     * Creates an item at a specific grid position.
     * @param x the horizontal coordinate
     * @param y the vertical coordinate
     */
    public Item(int x, int y) {
        this.x = x;
        this.y = y;
        this.collected = false;
    }

    /**
     * Creates an item with a collectable state and image path.
     * @param isCollectable true if the item can be collected
     * @param objImg the sprite path for the item
     */
    public Item(boolean isCollectable, String objImg) {
        this.isCollectable = isCollectable;
        this.objImg = objImg;
        this.collected = false;
    }

    /**
     * Returns the collectable state of the item.
     * @return true if the item can be collected
     */
    public boolean getIsCollectable() {
        return isCollectable;
    }

    /**
     * Sets the collectable state of the item.
     * @param collectable true if the item can be collected
     */
    public void setCollectable(boolean collectable) {
        isCollectable = collectable;
    }

    /**
     * Returns the sprite path for the item.
     * @return the sprite path
     */
    public String getObjImg() {
        return objImg;
    }

    /**
     * Sets the sprite path for the item.
     * @param objImg the sprite path
     */
    public void setObjImg(String objImg) {
        this.objImg = objImg;
    }

    /**
     * Returns the item's x coordinate.
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the item's x coordinate.
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Returns the item's y coordinate.
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the item's y coordinate.
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Indicates whether the player has collected the item.
     * @return true if collected
     */
    public boolean isCollected() {
        return collected;
    }

    /**
     * Sets the collected state of the item.
     * @param collected true if the item has been collected
     */
    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    /**
     * Returns the item's sprite image, loading it when first accessed.
     * @return the sprite image or null if unavailable
     */
    public Image getSprite() {
        if (sprite == null) {
            loadSprite();
        }
        return sprite;
    }

    /**
     * Loads the sprite image from its configured file path.
     * Called internally when first needed.
     */
    protected void loadSprite() {
        try {
            String spritePath = getSpritePath();
            if (spritePath != null) {
                sprite = new Image(new FileInputStream(spritePath));
            }
        } catch (Exception e) {
            System.out.println("Could not load sprite");
            sprite = null;
        }
    }

    /**
     * Returns a short symbol representation for display or debugging.
     * @return the item symbol
     */
    public abstract String getSymbol();

    /**
     * Indicates whether this item can be collected.
     * @return true if collectable
     */
    public abstract boolean isCollectable();

    /**
     * Returns the file path of this item's sprite for rendering.
     * @return the sprite file path
     */
    protected abstract String getSpritePath();

    /**
     * Defines how the item reacts when an entity interacts with it.
     * @param entity the interacting entity
     * @param level the current game level
     */
    public abstract void interact(Entity entity, Level level);
}
