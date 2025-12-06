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

public class SaveManager {

    // Save game state to file
    public static void saveGame(GameEngine engine, String filename) {
        GameData data = captureGameState(engine);

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(data);
            System.out.println("Game saved to " + filename);
        } catch (Exception e) {
            System.err.println("Error saving game: " + e.getMessage());
            e.printStackTrace();
        }
    }


    // Rebuild game from data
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
            e.printStackTrace();
            return null;
        }
    }


    // Load game data from file
    private static GameData loadGameData(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (GameData) in.readObject();
        } catch (Exception e) {
            System.err.println("Could not read save file: " + filename);
            return null;
        }
    }


    // Capture game state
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


    // Restore all items
    private static void restoreItems(Level level, GameData data) {

        List<Item> items = level.getItems();
        List<ItemState> states = data.getItems();

        for (Item item : items) {
            ItemState st = states.stream()
                    .filter(s ->
                            s.getX() == item.getX() &&
                                    s.getY() == item.getY() &&
                                    s.getType().equals(item.getClass().getSimpleName())
                    )
                    .findFirst()
                    .orElse(null);

            if (st == null) {
                System.err.println("No saved state for item at ("
                        + item.getX() + "," + item.getY() + ")");
                continue;
            }

            if (st.isCollected()) {
                level.removeItem(item);
                continue;
            }

            if (item instanceof Bomb b) {
                b.setTriggered(st.isTriggered());
                b.setExploded(st.isExploded());
            }

            if (item instanceof Door d) {
                d.setLocked(st.isLocked());
            }

            if (item instanceof Gate g) {
                g.setOpen(st.isOpen());
            }
        }
    }


    // Restore all NPCs
    private static void restoreNPCs(Level level, GameData data) {

        List<NPC> restored = new ArrayList<>();

        for (NPCState st : data.getNpcs()) {
            NPC npc = createNPCFromState(st);

            if (!st.isAlive()) {
                npc.kill();
            }

            restored.add(npc);
        }

        level.setNPCs(restored);
    }

    private static NPC createNPCFromState(NPCState st) {
        return switch (st.getType()) {

            case "FlyingAssassin" ->
                    new FlyingAssassin(st.getX(), st.getY(), st.getDirection());

            case "FloorFollowingThief" ->
                    new FloorFollowingThief(st.getX(), st.getY(),
                            st.getDirection(),
                            Colours.valueOf(st.getFollowColour()));

            case "SmartThief" ->
                    new SmartThief(st.getX(), st.getY(), st.getDirection());

            default ->
                    throw new IllegalArgumentException("Unknown NPC type: " + st.getType());
        };
    }
}
