package Items;

/**
 *
 *Represents a generic game item.
 *Items can have an image and may be collectable by the player.
 *
 * @author yousif ageel
 * @version 1.0
 */

public class Item {
    protected boolean isCollectable;
    protected String objImg;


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
}
