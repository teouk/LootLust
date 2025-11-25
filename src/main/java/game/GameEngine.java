package game;

import entity.*;
import items.*;
import javafx.scene.input.KeyCode;
import model.*;
import utils.*;
import java.util.*;

public class GameEngine {
    private long lastTickTime = 0;
    private static final long NPC_MOVE_INTERVAL = 500_000_000;

    private Level level;
    private double timeRemaining;
    private GameState state;

    public enum GameState {
        PLAYING, WON, LOST
    }

    public GameEngine(Level level) {
        this.level = level;
        this.timeRemaining = level.getTimeLimit();
        this.state = GameState.PLAYING;
    }

    public void handleInput(KeyCode code) {
        if (state != GameState.PLAYING) return;

        int dx = 0;
        int dy = 0;

        switch (code) {
            case UP -> dy = -1;
            case DOWN -> dy = 1;
            case LEFT -> dx = -1;
            case RIGHT -> dx = 1;
            default -> { return; } // Ignore other keys
        }

        attemptPlayerMove(dx, dy);
        checkCollisions(); // Check immediately after move
    }

    private void moveNPCs() {
        for (NPC npc : level.getNPCs()) {
            if (npc.isAlive()) {
                npc.move(level);
            }
        }
    }

    private void attemptPlayerMove(int dx, int dy) {
        Player player = level.getPlayer();
        Tile currentTile = level.getTile(player.getX(), player.getY());

        int nextX = player.getX();
        int nextY = player.getY();

        // Search in the direction for the FIRST matching tile
        while (true) {
            nextX += dx;
            nextY += dy;

            // 1. Check Bounds
            if (nextX < 0 || nextX >= level.getWidth() || nextY < 0 || nextY >= level.getHeight()) {
                // Hit edge without finding a match - Move fails
                return;
            }

            Tile targetTile = level.getTile(nextX, nextY);

            // 2. Check Color Match (The core mechanic)
            if (currentTile.isMutualColour(targetTile)) {
                // Found a valid jump! Update player position.
                player.setX(nextX);
                player.setY(nextY);

                // Handle Item Collection on the new tile
                collectItemAt(nextX, nextY);
                return;
            }
        }
    }

    private void collectItemAt(int x, int y) {
        Item item = level.getItemAt(x, y);
        if (item != null && item.isCollectable()) {
            item.setCollected(true);
            if (item instanceof Loot) {
                level.getPlayer().addScore(((Loot) item).getValue());
            }
            if (item instanceof Clocks) {
                timeRemaining += ((Clocks) item).getExtraTime();
            }
            // Logic for Keys/Gates could go here
        }

        // Check for Door (Win Condition)
        if (item instanceof Door) {
            // Simplified win check: Win if door reached
            // Real game might require all loot first
            state = GameState.WON;
            System.out.println("YOU WIN!");
        }
    }

    private void checkCollisions() {
        Player p = level.getPlayer();
        for (NPC npc : level.getNPCs()) {
            if (npc.isAlive() && npc.getX() == p.getX() && npc.getY() == p.getY()) {
                state = GameState.LOST;
                System.out.println("GAME OVER - Caught by " + npc.getEntityType());
            }
        }
    }

    public void tick(long now) {
        if (state != GameState.PLAYING) return;

        // Move NPCs periodically
        if (now - lastTickTime > NPC_MOVE_INTERVAL) {
            moveNPCs();
            lastTickTime = now;
        }

        checkCollisions();
    }

    public Level getLevel() {
        return level;
    }

    public double getTimeRemaining() {
        return timeRemaining;
    }

    public GameState getState() {
        return state;
    }
}
