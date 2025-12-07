package model;

import java.io.Serializable;
import java.util.List;

/**
 * Serializable Data Transfer Object for saving game state.
 * Holds primitive data for the player, items, and NPCs.
 *
 * @author James
 * @version 1.0
 */
public class GameData implements Serializable {
    /** Level file path. */
    private String levelPath;
    /** Level number. */
    private int levelNumber;
    /** Player position in x coordinate. */
    private int playerX;
    /** Player position in y coordinate. */
    private int playerY;
    /** Player score. */
    private int score;
    /** List of items in the level. */
    private List<ItemState> items;
    /** List of NPCs in the level. */
    private List<NPCState> npcs;

    /**
     * Default constructor.
     */
    public GameData() {

    }

    /**
     * Returns the level file path.
     * @return level file path
     */
    public String getLevelPath() {
        return levelPath;
    }

    /**
     * Sets the level file path.
     * @param levelPath level file path
     */
    public void setLevelPath(String levelPath) {
        this.levelPath = levelPath;
    }

    /**
     * Returns the level number.
     * @return level number
     */
    public int getLevelNumber() {
        return levelNumber;
    }

    /**
     * Sets the level number.
     * @param levelNumber level number
     */
    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    /**
     * Returns the player's x coordinate.
     * @return player's x coordinate
     */
    public int getPlayerX() {
        return playerX;
    }

    /**
     * Sets the player's x coordinate.
     * @param playerX player's x coordinate
     */
    public void setPlayerX(int playerX) {
        this.playerX = playerX;
    }

    /**
     * Gets the player's y coordinate.
     * @return player's y coordinate
     */
    public int getPlayerY() {
        return playerY;
    }

    /**
     * Sets the player's y coordinate.
     * @param playerY player's y coordinate
     */
    public void setPlayerY(int playerY) {
        this.playerY = playerY;
    }

    /**
     * Returns player's score.
     * @return player's score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets player's score.
     * @param score player's score
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Returns the list of items in the level.
     * @return list of items
     */
    public List<ItemState> getItems() {
        return items;
    }

    /**
     * Sets the list of items in the level.
     * @param items list of items
     */
    public void setItems(List<ItemState> items) {
        this.items = items;
    }

    /**
     * Gets the list of NPCs in the level.
     * @return list of NPCs
     */
    public List<NPCState> getNpcs() {
        return npcs;
    }

    /**
     * Sets the list of NPCs in the level.
     * @param npcs list of NPCs
     */
    public void setNpcs(List<NPCState> npcs) {
        this.npcs = npcs;
    }
}
