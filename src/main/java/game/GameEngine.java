package game;

import entity.Entity;
import entity.NPC;
import entity.Player;
import entity.SmartThief;
import items.Gate;
import items.Item;
import javafx.scene.input.KeyCode;
import model.Level;
import model.Tile;
import items.Bomb;

//import static javax.management.timer.Timer.ONE_SECOND;

public class GameEngine {
    private long lastTickTime = 0;
    private long lastSecondTick = 0;
    private static final long NPC_MOVE_INTERVAL = 500_000_000;
    private static final long ONE_SECOND = 1_000_000_000L;

    private final Level level;
    private GameState state;
    private boolean isPaused = false;

    private String currentLevelPath; // Needed for SaveManager

    public enum GameState {
        PLAYING, WON, LOST, PAUSED
    }

    public GameEngine(Level level) {
        this.level = level;
        this.state = GameState.PLAYING;
    }

    public void handleInput(KeyCode code) {
        // Allows toggling pause with ESC at any time
        if (code == KeyCode.ESCAPE) {
            togglePause();
            return;
        }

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

                // Trigger bombs around any NPC that can trigger them
                // For now, all NPCs:
                triggerBombsAround(npc.getX(), npc.getY());
            }
            if (npc instanceof SmartThief) {
                collectItemAt(npc.getX(), npc.getY(), npc);
            }
        }
    }

    private void attemptPlayerMove(int dx, int dy) {
        Player player = level.getPlayer();
        Tile currentTile = level.getTile(player.getX(), player.getY());
        boolean searching = true;

        int nextX = player.getX();
        int nextY = player.getY();

        // Search in the direction for the FIRST matching tile
        while (searching) {
            nextX += dx;
            nextY += dy;

            // 1. Check Bounds
            if (nextX < 0 || nextX >= level.getWidth() || nextY < 0 || nextY >= level.getHeight()) {
                // Hit edge without finding a match - Move fails
                return;
            }

            Tile targetTile = level.getTile(nextX, nextY);

            // Check for a blocking gate on this tile
            Item itemOnTile = level.getItemAt(nextX, nextY);
            if (itemOnTile instanceof Gate gate && gate.isBlocking()) {
                // Closed gate blocks movement entirely – cannot move onto or past it
                return;
            }

            // Block bombs as tiles you cannot land on
            if (itemOnTile instanceof Bomb) {
                return;
            }

            // Check Colour Match (The core mechanic)
            if (currentTile.isMutualColour(targetTile)) {
                // Found a valid jump! Update player position.
                player.setX(nextX);
                player.setY(nextY);

                // Handle Item interaction on the new tile
                collectItemAt(nextX, nextY, player);

                // Trigger bombs adjacent to the new player position
                triggerBombsAround(nextX, nextY);
                return;
            }
            // else: colours don't match, keep scanning further in this direction
        }
    }

    /**
     *
     * Loot / Clocks / Bomb / Gate / Lever / Door all implement their
     * own behaviour in their interact(...) method.
     */
    private void collectItemAt(int x, int y, Entity entity) {
        Item item = level.getItemAt(x, y);
        if (item == null) {
            return;
        }

        // Let the item decide what happens (score, time, gates, bombs, doors, etc.)
        item.interact(entity, level);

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
        if (level.isTimeUp()){
            state = GameState.LOST;
            System.out.println("GAME OVER - Time ran out");
        }
    }

    private void updateBombs() {
        for (Item item : new java.util.ArrayList<>(level.getItems())) {
            if (item instanceof Bomb bomb) {
                bomb.tick(level);
            }
        }
    }

    public void tick(long now) {
        if (state != GameState.PLAYING || isPaused) {
            return;
        }

        // 1) Decrease level time every second – drives bomb countdown
        if (now - lastSecondTick > ONE_SECOND) {
            level.adjustTime(-1);   // one second passed
            lastSecondTick = now;
        }

        // 2) Move NPCs every NPC_MOVE_INTERVAL – keep your group logic
        if (now - lastTickTime > NPC_MOVE_INTERVAL) {
            moveNPCs();
            lastTickTime = now;
        }

        // 3) Let bombs update their countdown
        updateBombs();

        // 4) Existing collision checks
        checkCollisions();
    }

    public void togglePause() {
        isPaused = !isPaused;
        if (isPaused) {
            state = GameState.PAUSED;
        } else {
            state = GameState.PLAYING;
        }
    }


    private void triggerBombsAround(int x, int y) {
        // Check all 4 adjacent tiles (up, down, left, right)
        int[][] offsets = {
                { 1, 0 },  // right
                { -1, 0 }, // left
                { 0, 1 },  // down
                { 0, -1 }  // up
        };

        for (int[] offset : offsets) {
            int nx = x + offset[0];
            int ny = y + offset[1];

            // Skip if out of bounds
            if (nx < 0 || nx >= level.getWidth() || ny < 0 || ny >= level.getHeight()) {
                continue;
            }

            Item item = level.getItemAt(nx, ny);
            if (item instanceof Bomb bomb) {
                bomb.trigger(level);
            }
        }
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
