package Items;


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


    /**
     * Constructs a Bomb instance.
     *
     */
    public Bomb(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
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
}
