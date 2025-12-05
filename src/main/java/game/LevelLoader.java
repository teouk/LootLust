package game;

import items.*;
import entity.*;
import model.*;
import utils.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LevelLoader {
    private static final int INDEX_TYPE = 0;
    private static final int INDEX_X = 1;
    private static final int INDEX_Y = 2;

    private static final int INDEX_DIRECTION = 3;
    private static final int INDEX_COLOR = 3; // sometimes pos 3 is color
    private static final int INDEX_BONUS = 3; // sometimes pos 3 is bonus
    private static final int INDEX_COIN_TYPE = 3; // sometimes pos 3 is coin type
    private static final int INDEX_FLOOR_THIEF_COLOR = 4;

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

    // Handles Dimensions and Time Limit
    private static Level readLevelSetup(Scanner scanner) throws IOException {
        if (!scanner.hasNextLine()) throw new IOException("Level file is empty");

        // Read the dimensions
        String line = scanner.nextLine();
        String[] dims = line.trim().split("\\s+");
        int width, height;

        if (dims.length >= 2) {
            // "8 6" (Width and Height on one line)
            width = Integer.parseInt(dims[0]);
            height = Integer.parseInt(dims[1]);
        } else {
            // "8" "6" (Width and Height on separate lines)
            width = Integer.parseInt(dims[0]);

            if (!scanner.hasNextLine()) {
                throw new IOException("Error while reading height");
            }
            String heightLine = scanner.nextLine();
            height = Integer.parseInt(heightLine.trim());
        }

        // Read Time Limit
        if (!scanner.hasNextLine()) throw new IOException("Error while reading time limit");
        String timeLine = scanner.nextLine();
        int timeLimit = Integer.parseInt(timeLine.trim());

        return new Level(width, height, timeLimit);
    }

    // Loops through the grid rows
    private static void readTiles(Scanner scanner, Level level) throws IOException {
        for (int y = 0; y < level.getHeight(); y++) {
            if (!scanner.hasNextLine()) throw new IOException("Error while reading tiles at row " + y);

            String line = scanner.nextLine();
            String[] tileStrings = line.trim().split("\\s+");

            for (int x = 0; x < level.getWidth(); x++) {
                if (x < tileStrings.length) {
                    level.setTile(x, y, new Tile(tileStrings[x]));
                } else {
                    level.setTile(x, y, new Tile("XXXX")); // XXXX
                }
            }
        }
    }

    // Iterates through the rest of the file
    private static void readEntities(Scanner scanner, Level level) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (!line.isEmpty()) {
                try {
                    processEntityLine(line, level);
                } catch (Exception e) {
                    System.err.println("Error getting entity: " + line + " -> " + e.getMessage());
                }
            }
        }
    }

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

    private static void processEntityLine(String line, Level level) {
        String[] parts = line.split("\\s+");
        String type = parts[INDEX_TYPE];
        int x = Integer.parseInt(parts[INDEX_X]);
        int y = Integer.parseInt(parts[INDEX_Y]);

        switch (type) {
            case "PLAYER":
                level.setPlayer(new Player(x,y));
                break;

            case "FLYING_ASSASSIN":
                Direction faDir = Direction.valueOf(parts[INDEX_DIRECTION]);
                level.addNPC(new FlyingAssassin(x, y, faDir));
                break;

            case "FLOOR_THIEF":
                Direction ftDir = Direction.valueOf(parts[INDEX_DIRECTION]);
                Colours ftColor = Colours.valueOf(parts[INDEX_FLOOR_THIEF_COLOR]);
                level.addNPC(new FloorFollowingThief(x, y, ftDir, ftColor));
                break;

            case "SMART_THIEF":
                Direction stDir = Direction.valueOf(parts[INDEX_DIRECTION]);
                level.addNPC(new SmartThief(x, y, stDir));
                break;

            case "LOOT":
                addLoot(level, parts, x, y);
                break;

            case "CLOCK":
                int bonus = Integer.parseInt(parts[INDEX_BONUS]);
                level.addItem(new Clocks(x, y, bonus));
                break;

            case "GATE":
                Colours gColor = Colours.fromChar(parts[INDEX_COLOR].charAt(0));
                level.addItem(new Gate(x, y, gColor));
                break;

            case "LEVER":
                Colours lColor = Colours.fromChar(parts[INDEX_COLOR].charAt(0));
                level.addItem(new Lever(x, y, lColor));
                break;

            case "BOMB":
                level.addItem(new Bomb(x, y));
                break;

            case "DOOR":
                level.addItem(new Door(x, y));
                break;

            default:
                throw new IllegalArgumentException("Unknown entity type: " + type);
        }
    }
}
