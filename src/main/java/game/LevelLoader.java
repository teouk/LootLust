package game;

import items.*;
import entity.*;
import model.*;
import utils.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * Utility class responsible for parsing level files and creating Level objects.
 * Reads tile configurations, entity positions, and items from text files.
 *
 * @author Teoman Pisenis
 * @version 1.0
 */
public class LevelLoader {
    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_TYPE = 0;
    /** Indexes of various fields in a level tile line. */
    private static final int INDEX_X = 1;
    /** Indexes of various fields in a level tile line. */
    private static final int INDEX_Y = 2;

    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_DIRECTION = 3;
    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_COLOR = 3;
    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_BONUS = 3;
    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_COIN_TYPE = 3;
    /** Indexes of various fields in a level entity line. */
    private static final int INDEX_FLOOR_THIEF_COLOR = 4;

    /**
     * Loads a level from the specified file path.
     *
     * @param levelPath The file path of the level text file.
     * @return A constructed Level object populated with tiles and entities.
     * @throws IOException If the file cannot be read or parsing fails.
     */
    public static Level loadLevel(String levelPath) throws IOException {
        File file = new File(levelPath);

        try (Scanner scanner = new Scanner(file)) {
            // Read dimensions and create the empty Level object
            Level level = readLevelSetup(scanner);

            // Fill the grid with tiles
            readTiles(scanner, level);

            // Populate the level with enemies and items
            readEntities(scanner, level);
            return level;
        }
    }

    /**
     * Reads the level dimensions and time limit.
     * @param scanner The file scanner.
     * @return An empty Level object with defined dimensions.
     * @throws IOException If a format is invalid.
     */
    private static Level readLevelSetup(Scanner scanner) throws IOException {
        if (!scanner.hasNextLine()) {
            throw new IOException("Level file is empty");
        }

        // Read the dimensions
        String line = scanner.nextLine();
        String[] dims = line.trim().split("\\s+");
        int width;
        int height;

        if (dims.length >= 2) {
            width = Integer.parseInt(dims[0]);
            height = Integer.parseInt(dims[1]);
        } else {
            width = Integer.parseInt(dims[0]);
            if (!scanner.hasNextLine()) {
                throw new IOException("Error while reading height");
            }
            String heightLine = scanner.nextLine();
            height = Integer.parseInt(heightLine.trim());
        }

        // Read Time Limit
        if (!scanner.hasNextLine()) {
            throw new IOException("Error while reading time limit");
        }
        String timeLine = scanner.nextLine();
        int timeLimit = Integer.parseInt(timeLine.trim());

        return new Level(width, height, timeLimit);
    }

    /**
     * Reads the tile grid from the file.
     * @param scanner The file scanner.
     * @param level The level object to populate.
     * @throws IOException If tile data is missing.
     */
    private static void readTiles(Scanner scanner, Level level) throws IOException {
        for (int y = 0; y < level.getHeight(); y++) {
            if (!scanner.hasNextLine()) {
                throw new IOException("Error while reading tiles at row " + y);
            }

            String line = scanner.nextLine();
            String[] tileStrings = line.trim().split("\\s+");

            for (int x = 0; x < level.getWidth(); x++) {
                if (x < tileStrings.length) {
                    level.setTile(x, y, new Tile(tileStrings[x]));
                } else {
                    level.setTile(x, y, new Tile("XXXX"));
                }
            }
        }
    }

    /**
     * Reads entities (NPCs, Items, Player) from the remainder of the file.
     * @param scanner The file scanner.
     * @param level The level object to populate.
     */
    private static void readEntities(Scanner scanner, Level level) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                try {
                    processEntityLine(line, level);
                } catch (Exception e) {
                    System.err.println("Error getting entity: "
                            + line + " -> " + e.getMessage());
                }
            }
        }
    }

    /**
     * Adds a loot item to the level at the specified position.
     * @param level The level object.
     * @param parts The line parts.
     * @param x Coordinate on the X axis.
     * @param y Coordinate on the Y axis.
     */
    private static void addLoot(Level level, String[] parts, int x, int y) {
        // Ensures the line actually contains the coin type
        if (parts.length <= INDEX_COIN_TYPE) {
            return;
        }
        try {
            CoinType coinType = CoinType.valueOf(parts[INDEX_COIN_TYPE]);
            level.addItem(new Loot(x, y, coinType));
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid Loot Type: " + parts[INDEX_COIN_TYPE]);
        }
    }

    /**
     * Parses a specific entity line and adds it to the level.
     * @param line The text line describing the entity.
     * @param level The level object.
     */
    private static void processEntityLine(String line, Level level) {
        String[] parts = line.split("\\s+");
        String type = parts[INDEX_TYPE];
        int x = Integer.parseInt(parts[INDEX_X]);
        int y = Integer.parseInt(parts[INDEX_Y]);

        switch (type) {
            case "PLAYER" -> level.setPlayer(new Player(x, y));
            case "FLYING_ASSASSIN" -> level.addNPC(new FlyingAssassin(x, y,
                    Direction.valueOf(parts[INDEX_DIRECTION])));
            case "FLOOR_THIEF" -> level.addNPC(new FloorFollowingThief(x, y,
                    Direction.valueOf(parts[INDEX_DIRECTION]),
                    Colours.valueOf(parts[INDEX_FLOOR_THIEF_COLOR])));
            case "SMART_THIEF" -> level.addNPC(new SmartThief(x, y,
                    Direction.valueOf(parts[INDEX_DIRECTION])));
            case "LOOT" -> addLoot(level, parts, x, y);
            case "CLOCK" -> level.addItem(new Clocks(x, y,
                    Integer.parseInt(parts[INDEX_BONUS])));
            case "GATE" -> level.addItem(new Gate(x, y,
                    Colours.fromChar(parts[INDEX_COLOR].charAt(0))));
            case "LEVER" -> level.addItem(new Lever(x, y,
                    Colours.fromChar(parts[INDEX_COLOR].charAt(0))));
            case "BOMB" -> level.addItem(new Bomb(x, y));
            case "DOOR" -> level.addItem(new Door(x, y));
            default -> throw new
                    IllegalArgumentException("Unknown entity type: " + type);
        }
    }
}
