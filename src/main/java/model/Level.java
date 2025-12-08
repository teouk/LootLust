package model;

import java.util.ArrayList;
import java.util.List;

import entity.NPC;
import entity.Player;
import items.Item;

/**
 * The Class that holds the code for Creating the different Levels in the game.
 * @author Femi
 */
public class Level {
    /** The 2D array of tiles in the level. */
    private final Tile[][] tiles;
    /** The width of the level. */
    private final int width;
    /** The height of the level. */
    private final int height;
    /** The player of the level. */
    private Player player;
    /** The list of NPCs in the level. */
    private final List<NPC> npcs;
    /** The list of items in the level. */
    private final List<Item> items;
    /** The time limit of the level. */
    private final int timeLimit;
    /** The remaining time in the level. */
    private int timeRemaining;
    /** The boolean of whether the level is completed or not. */
    private boolean levelCompleted = false;
    /** The boolean of whether the level is failed or not. */
    private boolean levelFailed = false;

    /**
     * Constructor for the Level Class.
     * @param width width of the level
     * @param height height of the level
     * @param timeLimit time limit of the level
     */
    public Level(int width, int height, int timeLimit) {
        this.width = width;
        this.height = height;
        this.timeLimit = timeLimit;
        this.timeRemaining = timeLimit;
        this.tiles = new Tile[height][width];
        this.npcs = new ArrayList<>();
        this.items = new ArrayList<>();
    }

    /**
     * Gets the tile at a given x, y coordinate.
     * @param x Coordinate on the x-axis
     * @param y Coordinate on the y-axis
     * @return the tile at the coordinate
     */
    public Tile getTile(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return tiles[y][x];
        }
        return null;
    }

    /**
     * Sets the tile at a given x, y coordinate.
     * @param x Coordinate on the x-axis
     * @param y Coordinate on the y-axis
     * @param tile the tile to be set
     */
    public void setTile(int x, int y, Tile tile) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            tiles[y][x] = tile;
        }
    }

    /**
     * Gets the width of the level.
     * @return the width of the level
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the level.
     * @return the height of the level
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the player of the level.
     * @return the player of the level
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Sets the player of the level.
     * @param player the player to be set
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Gets the list of NPCs in the level.
     * @return the list of NPCs
     */
    public List<NPC> getNPCs() {
        return npcs;
    }

    /**
     * Sets the list of NPCs in the level.
     * @param newNPCs the list of NPCs to be set
     */
    public void setNPCs(List<NPC> newNPCs) {
        this.npcs.clear();
        this.npcs.addAll(newNPCs);
    }

    /**
     * Gets the list of items in the level.
     * @return the list of items
     */
    public List<Item> getItems() {
        return items;
    }

    /**
     * Gets the time limit of the level.
     * @return the time limit
     */
    public int getTimeLimit() {
        return timeLimit;
    }

    /**
     * Gets the item at an x, y coordinate in the game.
     * @param x the x value
     * @param y the y value
     * @return the item at the index or null if not the item present
     */
    public Item getItemAt(int x, int y) {
        for (Item item : items) {
            if (item.getX() == x && item.getY() == y && !item.isCollected()) {
                return item;
            }
        }
        return null;
    }

    /**
     * Adds an NPC to the level.
     * @param npc the Npc being added
     */
    public void addNPC(NPC npc) {
        npcs.add(npc);
    }
    /**
     * Adds item to items.
     * @param item the item being added
     */
    public void addItem(Item item) {
        items.add(item);
    }
    /**
     * Removes an item from the level.
     * @param item the item to remove
     */
    public void removeItem(Item item) {
        item.setCollected(true);
    }

    /**
     * Adjusts the remaining time in the level.
     * @param amount positive value increases time, negative reduces time.
     */
    public void adjustTime(double amount) {
        timeRemaining += (int) amount;

        // Prevent time from going above the initial limit or below zero
        if (timeRemaining > timeLimit) {
            timeRemaining = timeLimit;
        } else if (timeRemaining < 0) {
            timeRemaining = 0;
        }
    }

    /**
     * Gets the remaining time in the level.
     * @return the remaining time in seconds
     */
    public int getTimeRemaining() {
        return timeRemaining;
    }

    /**
     * Checks whether the player
     * has collected all required collectible items (e.g. Loot and Levers).
     * @return true if all collectible items have been collected.
     */
    public boolean allRequiredItemsCollected() {
        for (Item item : items) {
            if (item.isCollectable() && !item.isCollected()) {
                return false;
            }
        }
        return true;
    }

    /**
     * @return true if the level timer has expired.
     */
    public boolean isTimeUp() {
        return timeRemaining <= 0;
    }

    /**
     * Called when the player successfully completes the level.
     * Typically, when reaching the door after collecting all required items.
     */
    public void triggerWin() {
        if (player != null && timeRemaining > 0) {
            player.addScore(timeRemaining);
            System.out.println("Time Bonus Added: " + timeRemaining);
        }

        this.levelCompleted = true;
        this.levelFailed = false;
        System.out.println("Level Completed!");
    }

    /**
     * Called when the level is lost:
     * e.g. NPC reaches a door after time runs out or all items are collected.
     */
    public void triggerLoss() {
        this.levelCompleted = false;
        this.levelFailed = true;
        System.out.println("Level Failed!");
    }

    /**
     * Called to get the boolean of whether the Level has been completed.
     * @return the bool of if the level is completed
     */
    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    /**
     * Called to get the boolean of whether the Level has failed.
     * @return the bool of if the level failed
     */
    public boolean isLevelFailed() {
        return levelFailed;
    }
}
