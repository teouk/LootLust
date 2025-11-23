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

        //Read dimensions;
        String[] dims = reader.readLine().split(" ");
        int width = Integer.parseInt(dims[0]);
        int height = Integer.parseInt(dims[1]);

        //Read time limit
        int timeLimit = Integer.parseInt(reader.readLine().trim());

        Level level = new Level(width, height, timeLimit);

        //Read tiles
        for (int y = 0; y < height; y++) {
            String[] tileStrings = reader.readLine().trim().split(" ");
            for (int x = 0; x < width; x++) {
                level.setTile(x, y, new Tile(tileStrings[x]));
            }
        }

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(" ");
            String type = parts[0];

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
                    CoinType lType = CoinType.valueOf(parts[3]);
                    level.addItem(new Loot(lx, ly, lType));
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
        }
        reader.close();
        return level;
    }
}
