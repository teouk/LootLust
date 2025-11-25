package game;

import items.*;
import entity.*;
import model.*;
import utils.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LevelLoader {
    public static Level loadLevel(String levelPath) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(levelPath));

        // Read dimensions (Robust check for single line or two lines)
        String line = reader.readLine();
        if (line == null) throw new IOException("Level file is empty");

        // Split by whitespace to handle "8 6" or just "8"
        String[] dims = line.trim().split("\\s+");
        int width, height;

        if (dims.length >= 2) {
            // Format: "8 6" (Width and Height on one line)
            width = Integer.parseInt(dims[0]);
            height = Integer.parseInt(dims[1]);
        } else {
            // Format: "8" (Width on line 1)
            //         "6" (Height on line 2)
            width = Integer.parseInt(dims[0]);

            String heightLine = reader.readLine();
            if (heightLine == null) throw new IOException("Unexpected end of file while reading height");
            height = Integer.parseInt(heightLine.trim());
        }

        // Read time limit
        line = reader.readLine();
        if (line == null) throw new IOException("Unexpected end of file while reading time limit");
        int timeLimit = Integer.parseInt(line.trim());

        Level level = new Level(width, height, timeLimit);

        // Read tiles
        for (int y = 0; y < height; y++) {
            line = reader.readLine();
            if (line == null) throw new IOException("Unexpected end of file while reading tiles at row " + y);

            String[] tileStrings = line.trim().split("\\s+");
            for (int x = 0; x < width; x++) {
                if (x < tileStrings.length) {
                    level.setTile(x, y, new Tile(tileStrings[x]));
                } else {
                    // Fallback for missing tile data in file
                    level.setTile(x, y, new Tile("XXXX"));
                }
            }
        }

        // Read Entities and Items
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+"); // Split by any whitespace
            String type = parts[0];

            try {
                switch (type) {
                    case "PLAYER":
                        int px = Integer.parseInt(parts[1]);
                        int py = Integer.parseInt(parts[2]);
                        level.setPlayer(new Player(px, py));
                        break;

                    case "FLYING_ASSASSIN":
                        int fax = Integer.parseInt(parts[1]);
                        int fay = Integer.parseInt(parts[2]);
                        Directions faDir = Directions.valueOf(parts[3]);
                        level.addNPC(new FlyingAssassin(fax, fay, faDir));
                        break;

                    case "FLOOR_THIEF":
                        int ftx = Integer.parseInt(parts[1]);
                        int fty = Integer.parseInt(parts[2]);
                        Directions ftDir = Directions.valueOf(parts[3]);
                        Colours ftColor = Colours.valueOf(parts[4]);
                        level.addNPC(new FloorFollowingThief(ftx, fty, ftDir, ftColor));
                        break;

                    case "SMART_THIEF":
                        int stx = Integer.parseInt(parts[1]);
                        int sty = Integer.parseInt(parts[2]);
                        Directions stDir = Directions.valueOf(parts[3]);
                        level.addNPC(new SmartThief(stx, sty, stDir));
                        break;

                    case "LOOT":
                        int lx = Integer.parseInt(parts[1]);
                        int ly = Integer.parseInt(parts[2]);
                        // Ensure CoinType exists
                        if (parts.length > 3) {
                            try {
                                CoinType lType = CoinType.valueOf(parts[3]);
                                level.addItem(new Loot(lx, ly, lType));
                            } catch (IllegalArgumentException e) {
                                System.err.println("Unknown CoinType: " + parts[3]);
                            }
                        }
                        break;

                    case "CLOCK":
                        int cx = Integer.parseInt(parts[1]);
                        int cy = Integer.parseInt(parts[2]);
                        int bonus = Integer.parseInt(parts[3]);
                        level.addItem(new Clocks(cx, cy, bonus));
                        break;

                    case "GATE":
                        int gx = Integer.parseInt(parts[1]);
                        int gy = Integer.parseInt(parts[2]);
                        Colours gColor = Colours.valueOf(parts[3]);
                        level.addItem(new Gate(gx, gy, gColor));
                        break;

                    case "LEVER":
                        int lvx = Integer.parseInt(parts[1]);
                        int lvy = Integer.parseInt(parts[2]);
                        Colours lColor = Colours.valueOf(parts[3]);
                        level.addItem(new Lever(lvx, lvy, lColor));
                        break;

                    case "BOMB":
                        int bx = Integer.parseInt(parts[1]);
                        int by = Integer.parseInt(parts[2]);
                        level.addItem(new Bomb(bx, by));
                        break;

                    case "DOOR":
                        int dx = Integer.parseInt(parts[1]);
                        int dy = Integer.parseInt(parts[2]);
                        level.addItem(new Door(dx, dy));
                        break;
                }
            } catch (Exception e) {
                System.err.println("Error parsing line: " + line + " -> " + e.getMessage());
            }
        }
        reader.close();
        return level;
    }

    public static void main(String[] args) throws IOException {
        loadLevel("src/main/resources/levels/level2.txt");
    }
}
