package items;

import entity.Entity;
import javafx.scene.image.Image;
import model.Level;

import java.io.FileInputStream;

/**
 *
 *Represents a generic game item.
 *Items can have an image and may be collectable by the player.
 *
 * @author yousif ageel
 * @version 1.0
 */

public abstract class Item {
    protected boolean isCollectable;
    protected String objImg;
    // I need these for the map
    protected int x;
    protected int y;
    protected boolean collected;
    protected Image sprite;

    /**
     * To place items in specified coordinates for the map.
     *
     * @param x width
     * @param y height
     */
    public Item(int x, int y) {
        this.x = x;
        this.y = y;
        this.collected = false;
    }


    /**
     * Constructs a new Item.
     *
     * @param isCollectable true if the item can be collected by the player.
     * @param objImg path or name of the item's image.
     */
    public Item (boolean isCollectable, String objImg){
        this.isCollectable = false;
        this.objImg = "";
    }


    // normal setters and getters
    public boolean getIsCollectable() {
        return isCollectable;
    }

    public void setCollectable(boolean collectable) {
        isCollectable = collectable;
    }

    public String getObjImg() {
        return objImg;
    }

    public void setObjImg(String objImg) {
        this.objImg = objImg;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isCollected() {
        return collected;
    }

    public void setCollected(boolean collected) {
        this.collected = collected;
    }

    public Image getSprite() {
        if (sprite == null) {
            loadSprite();
        }
        return sprite;
    }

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

    public abstract String getSymbol();
    public abstract boolean isCollectable();
    protected abstract String getSpritePath();
    public abstract void interact(Entity entity, Level level);

}
