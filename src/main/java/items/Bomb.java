package items;

import entity.Entity;
import model.Level;
import model.Tile;

/**
 * Represents a bomb item that can be triggered and then explode.
 * The explosion extends horizontally and vertically, stops at gates/doors,
 * and can trigger other bombs in a chain reaction.
 *
 * @author yousif
 * @version 1.0
 */
public class Bomb extends Item {

    private double explosiveRadius;
    private double downTime;           // used only for display (3..0)
    private boolean exploded;
    private boolean triggered;

    // timeRemaining in the Level when this bomb was triggered
    private Integer triggerTimeRemaining;

    /**
     * Creates a bomb with a collectable state and image reference.
     * (Not normally used, kept for compatibility.)
     * @param isCollectable whether this bomb is collectable
     * @param objImg the sprite path
     */
    public Bomb(boolean isCollectable, String objImg) {
        super(isCollectable, objImg);
    }

    /**
     * Creates a bomb positioned on the grid with a 3-second countdown.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     */
    public Bomb(int x, int y) {
        super(x, y);
        this.explosiveRadius = 0;      // 0 = full line until edge of map
        this.downTime = 3;             // 3-second countdown
        this.triggered = false;
        this.exploded = false;
        this.triggerTimeRemaining = null;
        this.objImg = "src/main/resources/images/items/bomb.png";
    }

    /**
     * Simulates a visual change on explosion by updating the image path.
     * @param objImg the new sprite path
     */
    public void explode(String objImg) {
        setObjImg(objImg);
    }

    //  getters / setters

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

    public void setExploded(boolean exploded) {
        this.exploded = exploded;
    }

    public boolean isTriggered() {
        return triggered;
    }

    public void setTriggered(boolean triggered) {
        this.triggered = triggered;
    }

    /**
     * Marks the bomb as triggered and records the level time at this moment.
     * @param level the current level
     */
    public void trigger(Level level) {
        if (!triggered && !exploded) {
            triggered = true;
            triggerTimeRemaining = level.getTimeRemaining();
            downTime = 3;
        }
    }

    /**
     * Updates the bomb countdown using the level's remaining time.
     * After 3 seconds have passed since triggering, the bomb explodes.
     * @param level the current level
     */
    public void tick(Level level) {
        if (!triggered || exploded) {
            return;
        }

        if (triggerTimeRemaining == null) {
            triggerTimeRemaining = level.getTimeRemaining();
        }

        int currentTime = level.getTimeRemaining();
        int elapsed = triggerTimeRemaining - currentTime;  // seconds passed since trigger

        // Update downTime for display (3 → 2 → 1 → 0)
        double remaining = 3 - elapsed;
        if (remaining < 0) remaining = 0;
        this.downTime = remaining;

        // update PNG depending on time left
        updateSpriteForCountdown();

        // After 3 or more seconds → explode
        if (elapsed >= 3) {
            explode(level);
        }
    }

    /**
     * Handles the bomb explosion logic in the level.
     * Marks the bomb as exploded and removes it from the level,
     * then propagates the blast in four directions.
     * @param level the current level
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

    // Propagates the explosion in one direction until out of bounds,
    // radius exceeded, or an indestructible item is hit.
    private void propagateExplosion(Level level, int startX, int startY, int dx, int dy) {
        int step = 0;
        int x = startX + dx;
        int y = startY + dy;
        boolean spreading = true;

        while (spreading) {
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
                // Doors and Gates stop the explosion, but are not destroyed
                if (item instanceof Door || item instanceof Gate) {
                    break;
                }

                // Chain reaction with other bombs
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
        return objImg;
    }

    @Override
    public String getSymbol() {
        if (exploded) {
            return "";
        } else if (triggered) {
            // show 3,2,1 based on remaining time
            return String.valueOf((int) Math.ceil(downTime));
        } else {
            return "B";
        }
    }

    // Updates the bomb sprite depending on how much time is left.
    private void updateSpriteForCountdown() {
        if (!triggered || exploded) return;

        int display = (int) Math.ceil(downTime);

        switch (display) {
            case 3 -> objImg = "src/main/resources/images/items/bomb3.png";
            case 2 -> objImg = "src/main/resources/images/items/bomb2.png";
            case 1 -> objImg = "src/main/resources/images/items/bomb1.png";
            default -> objImg = "src/main/resources/images/items/bomb.png";
        }

        sprite = null; // force reload on next render
    }

    @Override
    public boolean isCollectable() {
        return false;
    }

    /**
     * Reacts to direct interaction with the bomb.
     * If the bomb is not yet triggered, interaction will start its countdown.
     * @param entity the interacting entity
     * @param level the current level
     */
    @Override
    public void interact(Entity entity, Level level) {
        if (exploded) {
            return;
        }
        if (!triggered) {
            trigger(level);
        }
    }
}
