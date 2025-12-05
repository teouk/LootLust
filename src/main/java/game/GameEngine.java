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
    private GameState state;

    private String currentLevelPath; // Needed for SaveManager

    public enum GameState {
        PLAYING, WON, LOST
    }

    public GameEngine(Level level) {
        this.level = level;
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

            // 2. Check for blocking gate on this tile
            Item itemOnTile = level.getItemAt(nextX, nextY);
            if (itemOnTile instanceof Gate gate && gate.isBlocking()) {
                // Closed gate blocks movement entirely – cannot move onto or past it
                return;
            }

            // 3. Check Color Match (The core mechanic)
            if (currentTile.isMutualColour(targetTile)) {
                // Found a valid jump! Update player position.
                player.setX(nextX);
                player.setY(nextY);

                // Handle Item interaction on the new tile
                collectItemAt(nextX, nextY);
                return;
            }
            // else: colours don't match, keep scanning further in this direction
        }
    }

    /**
     * Delegates item logic to the Item itself via polymorphism.
     * Loot / Clocks / Bomb / Gate / Lever / Door all implement their
     * own behaviour in their interact(...) method.
     */
    private void collectItemAt(int x, int y) {
        Item item = level.getItemAt(x, y);
        if (item == null) {
            return;
        }

        // Let the item decide what happens (score, time, gates, bombs, doors, etc.)
        Player player = level.getPlayer();
        item.interact(player, level);

        // Update GameEngine state based on Level flags (set by Door, etc.)
        if (level.isLevelCompleted()) {
            state = GameState.WON;
        } else if (level.isLevelFailed()) {
            state = GameState.LOST;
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
        return level.getTimeRemaining();
    }


    public GameState getState() {
        return state;
    }


    public void setCurrentLevelPath(String path) {
        this.currentLevelPath = path;
    }

    public String getCurrentLevelPath() {
        return currentLevelPath;
    }
}
