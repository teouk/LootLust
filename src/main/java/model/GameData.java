package model;

import java.io.Serializable;
import java.util.List;

public class GameData implements Serializable {

    private String levelPath; // Needed for SaveManager

    private int levelNumber;

    private int playerX;
    private int playerY;
    private int score;

    private List<ItemState> items;
    private List<NPCState> npcs;

    public GameData() {}


    // Getters and setters
    public String getLevelPath() {
        return levelPath;
    }

    public void setLevelPath(String levelPath) {
        this.levelPath = levelPath;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    public int getPlayerX() {
        return playerX;
    }

    public void setPlayerX(int playerX) {
        this.playerX = playerX;
    }

    public int getPlayerY() {
        return playerY;
    }

    public void setPlayerY(int playerY) {
        this.playerY = playerY;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public List<ItemState> getItems() {
        return items;
    }

    public void setItems(List<ItemState> items) {
        this.items = items;
    }

    public List<NPCState> getNpcs() {
        return npcs;
    }

    public void setNpcs(List<NPCState> npcs) {
        this.npcs = npcs;
    }
}
