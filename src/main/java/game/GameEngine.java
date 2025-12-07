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

/**
 * The core logic controller for the game.
 * Manages the game loop, entity movement, collision detection, and game state.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public class GameEngine {
    /** Time of the last tick in nanoseconds. */
    private long lastTickTime = 0;
    /** Time of the last second tick in nanoseconds. */
    private long lastSecondTick = 0;
    /** NPC movement interval in nanoseconds. (0.5 seconds) */
    private static final long NPC_MOVE_INTERVAL = 500_000_000;
    /** One second in nanoseconds. */
    private static final long ONE_SECOND = 1_000_000_000L;

    /** The current level being played. */
    private final Level level;
    /** The current game state. */
    private GameState state;
    /** Whether the game is paused. */
    private boolean isPaused = false;
    /** The path to the current level. */
    private String currentLevelPath; // Needed for SaveManager

    /** The game's possible states. */
    public enum GameState {
        PLAYING, WON, LOST, PAUSED
    }

    /**
     * Constructs a new GameEngine for a specific level.
     * @param level The level object to manage.
     */
    public GameEngine(Level level) {
        this.level = level;
        this.state = GameState.PLAYING;
    }

    /**
     * Handles keyboard input from the user.
     * @param code The KeyCode pressed.
     */
    public void handleInput(KeyCode code) {
        // Allows toggling pause with ESC at any time
        if (code == KeyCode.ESCAPE) {
            togglePause();
            return;
        }

        if (state != GameState.PLAYING) {
            return;
        }

        int dx = 0;
        int dy = 0;

        switch (code) {
            case UP -> dy = -1;
            case DOWN -> dy = 1;
            case LEFT -> dx = -1;
            case RIGHT -> dx = 1;
            default -> { // Ignore other keys
                return;
            }
        }

        attemptPlayerMove(dx, dy);
        checkCollisions(); // Check immediately after move
    }

    /**
     * Moves all NPCs in the level according to their specific behaviours.
     */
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

    /**
     * Attempts to move the player in the specified direction
     * based on colour matching.
     * @param dx X direction (-1, 0, 1)
     * @param dy Y direction (-1, 0, 1)
     */
    private void attemptPlayerMove(int dx, int dy) {
        Player player = level.getPlayer();
        Tile currentTile = level.getTile(player.getX(), player.getY());

        int nextX = player.getX();
        int nextY = player.getY();

        // Search in the direction for the FIRST matching tile
        while (true) {
            nextX += dx;
            nextY += dy;

            // Bounds check
            if (nextX < 0 || nextX >= level.getWidth()
                    || nextY < 0 || nextY >= level.getHeight()) {
                return;
            }

            Tile targetTile = level.getTile(nextX, nextY);
            Item itemOnTile = level.getItemAt(nextX, nextY);

            // Obstacle checks
            if (itemOnTile instanceof Gate gate
                    && gate.isBlocking()) {
                // Closed gate blocks movement entirely
                return;
            }
            // Block bombs as tiles you cannot land on
            if (itemOnTile instanceof Bomb) {
                return;
            }

            // Colour match check
            if (currentTile.isMutualColour(targetTile)) {
                player.setX(nextX);
                player.setY(nextY);
                collectItemAt(nextX, nextY, player);
                triggerBombsAround(nextX, nextY);
                return;
            }
        }
    }

    /**
     * Triggers item interaction at a specific coordinate.
     * @param x X coordinate.
     * @param y Y coordinate.
     * @param entity The entity interacting with the item.
     */
    private void collectItemAt(int x, int y, Entity entity) {
        Item item = level.getItemAt(x, y);
        if (item == null) {
            return;
        }
        item.interact(entity, level);

        if (level.isLevelCompleted()) {
            state = GameState.WON;
        } else if (level.isLevelFailed()) {
            state = GameState.LOST;
        }
    }

    /**
     * Checks if the player has collided with any NPCs or if time has run out.
     */
    private void checkCollisions() {
        Player p = level.getPlayer();
        for (NPC npc : level.getNPCs()) {
            if (npc.isAlive()
                    && npc.getX() == p.getX()
                    && npc.getY() == p.getY()) {
                state = GameState.LOST;
                System.out.println("GAME OVER - Caught by "
                        + npc.getEntityType());
            }

        }
        if (level.isTimeUp()) {
            state = GameState.LOST;
            System.out.println("GAME OVER - Time ran out");
        }
    }

    /**
     * Updates logic for active bombs (countdown tick).
     */
    private void updateBombs() {
        for (Item item : new java.util.ArrayList<>(level.getItems())) {
            if (item instanceof Bomb bomb) {
                bomb.tick(level);
            }
        }
    }

    /**
     * The main game loop tick. Updates time, moves NPCs, and updates bombs.
     * @param now The current timestamp in nanoseconds.
     */
    public void tick(long now) {
        if (state != GameState.PLAYING || isPaused) {
            return;
        }

        // 1 second timer update
        if (now - lastSecondTick > ONE_SECOND) {
            level.adjustTime(-1);   // one second passed
            lastSecondTick = now;
        }

        // NPC movement update
        if (now - lastTickTime > NPC_MOVE_INTERVAL) {
            moveNPCs();
            lastTickTime = now;
        }

        updateBombs();
        checkCollisions();
    }

    /**
     * Toggles the paused state of the game.
     */
    public void togglePause() {
        isPaused = !isPaused;
        if (isPaused) {
            state = GameState.PAUSED;
        } else {
            state = GameState.PLAYING;
        }
    }

    /**
     * Triggers any bombs located in the 4 tiles
     * adjacent to the given coordinates.
     * @param x The centre x coordinate.
     * @param y The centre y coordinate.
     */
    private void triggerBombsAround(int x, int y) {
        // Check all 4 adjacent tiles (up, down, left, right)
        int[][] offsets = {
                {1, 0},  // right
                {-1, 0}, // left
                {0, 1},  // down
                {0, -1}  // up
        };

        for (int[] offset : offsets) {
            int nx = x + offset[0];
            int ny = y + offset[1];

            // Skip if out of bounds
            if (nx < 0 || nx >= level.getWidth()
                    || ny < 0 || ny >= level.getHeight()) {
                continue;
            }

            Item item = level.getItemAt(nx, ny);
            if (item instanceof Bomb bomb) {
                bomb.trigger(level);
            }
        }
    }

    /**
     * Returns the current level being played.
     * @return The current level.
     */
    public Level getLevel() {
        return level;
    }

    /**
     * Returns the remaining time in seconds.
     * @return The remaining time in seconds.
     */
    public double getTimeRemaining() {
        return level.getTimeRemaining();
    }

    /**
     * Returns the current game state.
     * @return The current game state.
     */
    public GameState getState() {
        return state;
    }

    /**
     * Sets the current level path.
     * @param path The path to the level.
     */
    public void setCurrentLevelPath(String path) {
        this.currentLevelPath = path;
    }

    /**
     * Returns the current level path.
     * @return The current level path.
     */
    public String getCurrentLevelPath() {
        return currentLevelPath;
    }
}
