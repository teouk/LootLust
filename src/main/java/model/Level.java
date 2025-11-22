package model;

import Items.Item;
import entity.NPC;
import entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Level {

    private final Tile[][] tiles;
    private final int width;
    private final int height;
    private Player player;
    private final List<NPC> npcs;
    private final List<Item> items;
    private final int timeLimit;

    public Level(int width, int height, int timeLimit) {
        this.width = width;
        this.height = height;
        this.timeLimit = timeLimit;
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

    public Item getItemAt(int x, int y) {
        for (Item item : items) {
            if (item.getX() == x && item.getY() == y && !item.isCollected()) {
                return item;
            }
        }
        return null;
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

    public void addNPC(NPC npc) {
        npcs.add(npc);
    }

    public List<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public int getTimeLimit() {
        return timeLimit;
    }
}
