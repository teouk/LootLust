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
    /** Default 3-second countdown. */
    private static final int DOWN_TIME = 3;
    /** The radius bomb explodes in. */
    private double explosiveRadius;
    /** To display bomb's countdown. */
    private double downTime;
    /** Bomb's status if it has exploded. */
    private boolean exploded;
    /** Bomb's status if it has been triggered. */
    private boolean triggered;
    /** TimeRemaining in the Level when this bomb was triggered. */
    private Integer triggerTimeRemaining;

    /**
     * Creates a bomb positioned on the grid with a 3-second countdown.
     * @param x grid x-coordinate
     * @param y grid y-coordinate
     */
    public Bomb(int x, int y) {
        super(x, y);
        this.explosiveRadius = 0;
        this.downTime = DOWN_TIME; // 3-second countdown
        this.triggered = false;
        this.exploded = false;
        this.triggerTimeRemaining = null;
        this.objImg = "src/main/resources/images/items/bomb.png";
    }

    /**
     * Gets the radius bomb explodes in.
     * @return the radius
     */
    public double getExplosiveRadius() {
        return explosiveRadius;
    }

    /**
     * Sets the radius bomb explodes in.
     * @param explosiveRadius the new radius
     */
    public void setExplosiveRadius(double explosiveRadius) {
        this.explosiveRadius = explosiveRadius;
    }

    /**
     * Gets the current countdown time.
     * @return the countdown time
     */
    public double getDownTime() {
        return downTime;
    }

    /**
     * Sets the current countdown time.
     * @param downTime the new countdown time
     */
    public void setDownTime(double downTime) {
        this.downTime = downTime;
    }

    /**
     * Gets if the bomb has exploded.
     * @return true if exploded, false otherwise
     */
    public boolean isExploded() {
        return exploded;
    }

    /**
     * Sets the bomb explosion.
     * @param exploded true if exploded, false otherwise
     */
    public void setExploded(boolean exploded) {
        this.exploded = exploded;
    }

    /**
     * Checks if the bomb has been triggered.
     * @return true if the bomb is triggered, false otherwise
     */
    public boolean isTriggered() {
        return triggered;
    }

    /**
     * Sets the triggered state of the bomb.
     * @param triggered true if the bomb is triggered, false otherwise
     */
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
        // seconds have passed since the trigger
        int elapsed = triggerTimeRemaining - currentTime;
        // Update downTime for display (3 → 2 → 1 → 0)
        double remaining = 3 - elapsed;
        if (remaining < 0) {
            remaining = 0;
        }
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

    /**
     * Shows the explosion of a bomb in a specific direction within a level.
     * @param level the game level in which the explosion propagates
     * @param startX the x-coordinate of the explosion
     * @param startY the y-coordinate of the explosion
     * @param dx the horizontal direction of the explosion
     * @param dy the vertical direction of the explosion
     */
    private void propagateExplosion(Level level,
                                    int startX,
                                    int startY,
                                    int dx,
                                    int dy) {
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
                // Doors and Gates stop the explosion but are not destroyed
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

    /**
     * Retrieves the sprite path for the bomb. If the bomb has exploded,
     * it returns null. Otherwise, it returns the image path of the object.
     *
     * @return the sprite path of the bomb as a String,
     * or null if the bomb has exploded
     */
    @Override
    protected String getSpritePath() {
        if (exploded) {
            return null;
        }
        return objImg;
    }

    /**
     * Retrieves the symbol representation of the bomb.
     * @return a string representing the bomb's current state:
     */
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

    /**
     * Updates the sprite for the bomb based on the remaining countdown time.
     */
    private void updateSpriteForCountdown() {
        if (!triggered || exploded) {
            return;
        }
        int display = (int) Math.ceil(downTime);

        switch (display) {
            case 3 -> objImg = "src/main/resources/images/items/bomb3.png";
            case 2 -> objImg = "src/main/resources/images/items/bomb2.png";
            case 1 -> objImg = "src/main/resources/images/items/bomb1.png";
            default -> objImg = "src/main/resources/images/items/bomb.png";
        }
        sprite = null; // force reload on the next render
    }

    /**
     * Checks if the bomb can be collected by a player or entity.
     *
     * @return false, since bombs are not collectable.
     */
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
