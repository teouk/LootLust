package utils;

import game.GameEngine;
import game.LevelLoader;
import model.Level;
import entity.*;
import items.*;
import model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for saving and loading game state.
 * @author James
 * @version 1.0
 */
public class SaveManager {

    /**
     * Save the game to file.
     * @param engine GameEngine to save.
     * @param filename File path to save to.
     */
    public static void saveGame(GameEngine engine, String filename) {
        GameData data = captureGameState(engine);

        try {
            // Make sure the "saves" folder exists
            File file = new File(filename);
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }

            try (ObjectOutputStream out =
                         new ObjectOutputStream(new FileOutputStream(file))) {
                out.writeObject(data);
                System.out.println("Game saved to " + filename);
            }

        } catch (Exception e) {
            System.err.println("Error saving game: " + e.getMessage());
            e.printStackTrace();
        }
    }



    /**
     * Load a game from a file.
     * @param filename File path to load from.
     * @return Loaded GameEngine, or null if an error occurred.
     */
    public static GameEngine loadGame(String filename) {
        GameData data = loadGameData(filename);
        if (data == null) {
            return null;
        }

        try {
            // Reload level file
            Level level = LevelLoader.loadLevel(data.getLevelPath());

            // Create new GameEngine
            GameEngine engine = new GameEngine(level);
            engine.setCurrentLevelPath(data.getLevelPath());

            // Restore player
            Player player = level.getPlayer();
            player.setX(data.getPlayerX());
            player.setY(data.getPlayerY());
            player.setScore(data.getScore());

            // Restore items
            restoreItems(level, data);

            // Restore NPCs
            restoreNPCs(level, data);

            System.out.println("Game loaded from " + filename);
            return engine;
        } catch (Exception e) {
            System.err.println("Error loading game: " + e.getMessage());
            e.fillInStackTrace();
            return null;
        }
    }


    /**
     * Load game data from a file.
     * @param filename File path to load from.
     * @return Loaded GameData, or null if an error occurred.
     */
    private static GameData loadGameData(String filename) {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(filename))) {
            return (GameData) in.readObject();
        } catch (Exception e) {
            System.err.println("Could not read save file: " + filename);
            return null;
        }
    }


    /**
     * Captures the current game state.
     * @param engine GameEngine to capture state from.
     * @return GameData containing the captured state.
     */
    public static GameData captureGameState(GameEngine engine) {
        GameData data = new GameData();

        // Save level
        data.setLevelPath(engine.getCurrentLevelPath());

        // Save player state
        Player player = engine.getLevel().getPlayer();
        data.setPlayerX(player.getX());
        data.setPlayerY(player.getY());
        data.setScore(player.getScore());

        // Save item states
        List<ItemState> itemStates = getItemStates(engine);
        data.setItems(itemStates);

        // Save NPC states
        List<NPCState> npcStates = new ArrayList<>();
        for (NPC npc : engine.getLevel().getNPCs()) {

            String type = npc.getClass().getSimpleName();
            int x = npc.getX();
            int y = npc.getY();
            Direction direction = npc.getDirection();
            boolean alive = npc.isAlive();
            String followColour = null;

            if (npc instanceof FloorFollowingThief f) {
                followColour = f.getFollowColour().toString();
            }

            npcStates.add(new NPCState(
                    type,
                    x,
                    y,
                    direction,
                    alive,
                    followColour
            ));

        }
        data.setNpcs(npcStates);

        return data;
    }

    /**
     * Extracts and constructs a list of
     * {@code ItemState} objects representing the current states
     * of all items present in the level
     * within the provided {@code GameEngine}.
     *
     * @param engine the {@code GameEngine}
     *              containing the current game state and level data
     * @return a list of {@code ItemState}
     * objects representing the states of all items in the level
     */
    private static List<ItemState> getItemStates(GameEngine engine) {
        List<ItemState> itemStates = new ArrayList<>();
        for (Item item : engine.getLevel().getItems()) {

            String type = item.getClass().getSimpleName();
            int x = item.getX();
            int y = item.getY();
            boolean collected = item.isCollected();
            boolean triggered = false;
            boolean exploded = false;
            boolean locked = false;
            boolean open = false;

            if (item instanceof Bomb b) {
                triggered = b.isTriggered();
                exploded = b.isExploded();
            }

            if (item instanceof Door d) {
                locked = d.isLocked();
            }

            if (item instanceof Gate g) {
                open = g.isOpen();
            }

            itemStates.add(new ItemState(
                    type,
                    x,
                    y,
                    collected,
                    exploded,
                    triggered,
                    locked,
                    open
            ));
        }
        return itemStates;
    }


    /**
     * Restores items from the provided
     * {@code GameData} to the provided {@code Level}.
     * @param level the {@code Level} to restore items to
     * @param data the {@code GameData} containing the item states to restore
     */
    private static void restoreItems(Level level, GameData data) {
        List<Item> items = level.getItems();
        List<ItemState> states = data.getItems();

        for (Item item : items) {
            ItemState st =
                    states.stream().filter(s -> s.x() == item.getX()
                                    && s.y() == item.getY()
                                    && s.type().equals(item.getClass()
                                    .getSimpleName())
                    )
                    .findFirst()
                    .orElse(null);

            if (st == null) {
                System.err.println("No saved state for item at ("
                        + item.getX() + "," + item.getY() + ")");
                continue;
            }

            if (st.collected()) {
                level.removeItem(item);
                continue;
            }

            if (item instanceof Bomb b) {
                b.setTriggered(st.triggered());
                b.setExploded(st.exploded());
            }

            if (item instanceof Door d) {
                d.setLocked(st.locked());
            }

            if (item instanceof Gate g) {
                g.setOpen(st.open());
            }
        }
    }

    /**
     * Restores NPCs from the provided
     * {@code GameData} to the provided {@code Level}.
     * @param level the {@code Level} to restore NPCs to
     * @param data the {@code GameData} containing the NPC states to restore
     */
    private static void restoreNPCs(Level level, GameData data) {
        List<NPC> restored = new ArrayList<>();

        for (NPCState st : data.getNpcs()) {
            NPC npc = createNPCFromState(st);
            if (!st.alive()) {
                npc.kill();
            }
            restored.add(npc);
        }
        level.setNPCs(restored);
    }

    /**
     * Creates an NPC from the provided {@code NPCState}.
     * @param st the {@code NPCState} to create the NPC from
     * @return the created {@code NPC}
     */
    private static NPC createNPCFromState(NPCState st) {
        return switch (st.type()) {
            case "FlyingAssassin" ->
                    new FlyingAssassin(st.x(), st.y(), st.direction());
            case "FloorFollowingThief" ->
                    new FloorFollowingThief(st.x(), st.y(),
                            st.direction(),
                            Colours.valueOf(st.followColour()));
            case "SmartThief" ->
                    new SmartThief(st.x(), st.y(), st.direction());
            default ->
                    throw new IllegalArgumentException("Unknown NPC type: "
                            + st.type());
        };
    }
}
