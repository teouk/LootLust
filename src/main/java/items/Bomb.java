package items;


/**
 * Represents a bomb item in the game that can explode.
 * The explosion may affect objects within a certain radius.
 * The bomb may also require downtime (tick time) before exploding.
 *
 *@author yousif ageel
 * @version 1.0
 */
public class Bomb extends Item {

    private double explosiveRadius;
    private double downTime;
    private boolean exploded;
    private boolean triggered;


    /**
     * Constructs a Bomb instance.
     *
     */
    public Bomb(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    public Bomb(int x, int y) {
        super(x, y);
        this.downTime = 3;
        this.triggered = false;
        this.exploded = false;

    }
    /**
     * Simulates the bomb explosion by updating the image.
     * <p>Note: This method only updates visuals.
     * @param objImg new image representing the explosion state.
     */
    public void explode(String objImg){
        setObjImg(objImg);
    }


    // normal setters and getters
    public double getExplosiveRadius() {
        return explosiveRadius;
    }

    public void setExplosiveRadius(double explosiveRadius) {
        this.explosiveRadius = explosiveRadius;
    }

    public double getDownTime() {
        return downTime;
    }

    public void setDownTime(double downTime) {
        this.downTime = downTime;
    }

    public boolean isExploded() {
        return exploded;
    }

    public void explode() {
        this.exploded = true;
    }

    public boolean isTriggered() {
        return triggered;
    }

    public void trigger() {
        if (!triggered && !exploded) {
            triggered = true;
        }
    }

    @Override
    protected String getSpritePath() {
        if (exploded) {
            return null;
        }
        return "src/main/resources/images/items/bomb.png";
    }

    @Override
    public String getSymbol() {
        if (exploded) {
            return "";
        } else if (triggered) {
            return String.valueOf(downTime);
        } else {
            return "B";
        }
    }

    @Override
    public boolean isCollectable() {
        return false;
    }
}
