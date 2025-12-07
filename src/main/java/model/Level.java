package model;

import java.util.ArrayList;
import java.util.List;

import entity.NPC;
import entity.Player;
import items.Item;

/**
 * The Class that holds the code for Creating the different Levels in the game
 * @author Femi
 */
public class Level {

    private Tile[][] tiles;
    private int width;
    private int height;
    private Player player;
    private final List<NPC> npcs;
    private final List<Item> items;
    private final int timeLimit;
    private int timeRemaining;
    private boolean levelCompleted = false;
    private boolean levelFailed = false;


    public Level(int width, int height, int timeLimit) {
        this.width = width;
        this.height = height;
        this.timeLimit = timeLimit;
        this.timeRemaining = timeLimit;
        this.tiles = new Tile[height][width];
        this.npcs = new ArrayList<>();
        this.items = new ArrayList<>();
    }

    public Tile getTile(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return tiles[y][x];
        }
        return null;
    }

    public void setTile(int x, int y, Tile tile) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            tiles[y][x] = tile;
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<NPC> getNPCs() {
        return npcs;
    }

    public void setNPCs(List<NPC> newNPCs) {
        this.npcs.clear();
        this.npcs.addAll(newNPCs);
    }

    public List<Item> getItems() {
        return items;
    }

    public int getTimeLimit() {
        return timeLimit;
    }

    /**
     * Gets the item at an x, y coordinate in the game
     * @param x the x value
     * @param y the y value
     * @return the item at the index or null if not item present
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
     * Adds npc to npcs
     * @param npc the Npc being added 
     */
    public void addNPC(NPC npc) {
        npcs.add(npc);
    }
    
    /**
     * Adds item to items
     * @param item the item being added
     */
    public void addItem(Item item) {
        items.add(item);
    }

    /**
     * Makes sure the time is decremented after a second
     */
    public void timeStart(){
        try {
            while (timeRemaining > 0) {
                Thread.sleep(1000);
                timeRemaining--;
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

    // added a remove item method to create the interaction method in Items
    public void removeItem(Item item) {
        item.setCollected(true);
    }

    /**
     * Adjusts the remaining time in the level.
     * @param amount positive value increases time, negative reduces time.
     */
    public void adjustTime(double amount) {
        timeRemaining += amount;

        // Prevent time from going above initial limit or below zero
        if (timeRemaining > timeLimit) {
            timeRemaining = timeLimit;
        } else if (timeRemaining < 0) {
            timeRemaining = 0;
        }
    }

    //for gameEngine
    public int getTimeRemaining() {
        return timeRemaining;
    }

    /**
     * Checks whether all required collectible items (e.g., Loot and Levers)
     * have been collected by the player.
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
        this.levelCompleted = true;
        this.levelFailed = false;
        System.out.println("Level Completed!");
    }

    /**
     * Called when the level is lost:
     * e.g., NPC reaches door after time runs out or all items collected.
     */
    public void triggerLoss() {
        this.levelCompleted = false;
        this.levelFailed = true;
        System.out.println("Level Failed!");
    }

    // Optional getters to allow GameEngine to check status
    public boolean isLevelCompleted() {
        return levelCompleted;
    }

    /**
     * Called to get the boolean of whether the Level has failed
     * @return the bool of if the level failed
     */
    public boolean isLevelFailed() {
        return levelFailed;
    }

}
