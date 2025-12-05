package items;


import entity.Entity;
import model.Level;
import model.Tile;
import entity.Player;
import entity.NPC;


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

    public void setExploded(boolean exploded) { this.triggered = triggered; }

    public void explode() { this.exploded = true; }

    public boolean isTriggered() { return triggered; }

    public void setTriggered(boolean triggered) { this.triggered = triggered; }

    public void trigger() {
        if (!triggered && !exploded) {
            triggered = true;
        }
    }

    /**
     * Updates the bomb’s countdown. Should be called once per game tick
     * (e.g. each second or each turn) by the game loop.
     *
     * @param level the current level, used when the bomb explodes.
     */
    public void tick(Level level) {
        // If bomb is not triggered or has already exploded, do nothing
        if (!triggered || exploded) {
            return;
        }

        // Decrease remaining time
        downTime -= 1;

        // When countdown reaches 0 or below, explode
        if (downTime <= 0) {
            explode(level);
        }
    }

    /**
     * Handles the bomb explosion logic in the level.
     * Marks the bomb as exploded and removes it from the level.
     *
     * @param level the current level, used to affect tiles, items, and entities.
     */
    public void explode(Level level) {
        if (exploded) {
            return;
        }
        this.exploded = true;
        setCollected(true);
        level.removeItem(this);

        int originX = getX();
        int originY = getY();

        // Explode in four directions from the bomb's position
        propagateExplosion(level, originX, originY, 1, 0);   // right
        propagateExplosion(level, originX, originY, -1, 0);  // left
        propagateExplosion(level, originX, originY, 0, 1);   // down
        propagateExplosion(level, originX, originY, 0, -1);  // up
    }

    /**
     * Propagates the explosion in a single direction until:
     * - we go out of bounds
     * - we exceed the explosive radius (if > 0)
     * - (optionally) we hit an indestructible tile (TODO)
     */
    private void propagateExplosion(Level level, int startX, int startY, int dx, int dy) {
        int step = 0;
        int x = startX + dx;
        int y = startY + dy;

        while (true) {
            step++;
            if (explosiveRadius > 0 && step > explosiveRadius) {
                break;
            }

            Tile tile = level.getTile(x, y);
            if (tile == null) {
                break;
            }

            var item = level.getItemAt(x, y);
            if (item != null) {
                if (item instanceof Door || item instanceof Gate) {
                    break;
                }

                if (item instanceof Bomb otherBomb) {
                    otherBomb.explode(level);
                } else {
                    level.removeItem(item);
                }
            }
            x += dx;
            y += dy;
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

    @Override
    public void interact(Entity entity, Level level) {
        if (exploded) {
            return;
        }
        if (!triggered) {
            trigger();
        }
    }

}
