package game;

import entity.*;
import items.*;
import javafx.scene.Node;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import model.*;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import utils.Colours;

public class GameCanvas {
    private static final int TILE_SIZE = 60;

    public void render(GraphicsContext gc, GameEngine engine) {
        Level level = engine.getLevel();

        // 1. Clear the screen (Using TILE_SIZE to cover the whole area)
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, level.getWidth() * TILE_SIZE, level.getHeight() * TILE_SIZE);

        // 2. Call the draw methods (These were missing in your original render method)
        drawTiles(gc, level);
        drawItems(gc, level);
        drawEntities(gc, level);
        if (engine.getState() == GameEngine.GameState.PAUSED) {
            drawPause(gc, level.getWidth() * TILE_SIZE,
                    level.getHeight() * TILE_SIZE);
        }
    }


    private void drawTiles(GraphicsContext gc, Level level) {
        for (int y = 0; y < level.getHeight(); y++) {
            for (int x = 0; x < level.getWidth(); x++) {
                Tile tile = level.getTile(x, y);
                if (tile == null) continue;

                Colours[] colours = tile.getTileColours();
                if (colours == null) continue;

                int px = x * TILE_SIZE;
                int py = y * TILE_SIZE;
                int half = TILE_SIZE / 2;

                drawQuadrant(gc, px, py, half, colours[0]); // Top-Left
                drawQuadrant(gc, px + half, py, half, colours[1]); // Top-Right
                drawQuadrant(gc, px + half, py + half, half, colours[2]); // Bot-Right
                drawQuadrant(gc, px, py + half, half, colours[3]); // Bot-Left

                gc.setStroke(Color.BLACK);
                gc.setLineWidth(3);
                gc.strokeRect(px, py, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    private void drawQuadrant(GraphicsContext gc, int x, int y, int size, Colours c) {
        gc.setFill(c != null ? c.toFXColor() : Color.GRAY);
        gc.fillRect(x, y, size, size);
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);
        gc.strokeRect(x, y, size, size);
    }

    private void drawItems(GraphicsContext gc, Level level) {
        for (Item item : level.getItems()) {
            if (!item.isCollected()) {
                int px = item.getX() * TILE_SIZE;
                int py = item.getY() * TILE_SIZE;

                Image sprite = item.getSprite();
                if (sprite != null) {
                    gc.drawImage(sprite, px, py, TILE_SIZE, TILE_SIZE);
                } else {
                    System.out.println("Sprite is not found for item");

                    if (item instanceof Gate && !((Gate) item).isOpen()) {
                        gc.setFill(Color.RED);
                    } else if (item instanceof Bomb && ((Bomb) item).isTriggered()) {
                        gc.setFill(Color.RED);
                    } else {
                        gc.setFill(Color.GREEN);
                    }
                }
            }
        }
    }

    public void drawEntities(GraphicsContext gc, Level level) {
        for (NPC npc : level.getNPCs()) {
            if (npc.isAlive()) {
                int px = npc.getX() * TILE_SIZE;
                int py = npc.getY() * TILE_SIZE;

                Image sprite = npc.getSprite();
                if (sprite != null) {
                    gc.drawImage(sprite, px, py, TILE_SIZE, TILE_SIZE);
                } else {
                    System.out.println("Sprite is not found for item");

                    switch (npc) {
                        case FlyingAssassin flyingAssassin -> gc.setFill(Color.RED);
                        case FloorFollowingThief floorFollowingThief -> gc.setFill(Color.ORANGE);
                        case SmartThief smartThief -> gc.setFill(Color.PURPLE);
                        default -> {
                        }
                    }
                }
            }
        }
        Player player = level.getPlayer();
        if (player.isAlive()) {
            int px = player.getX() * TILE_SIZE;
            int py = player.getY() * TILE_SIZE;

            Image sprite = player.getSprite();
            if (sprite != null) {
                gc.drawImage(sprite, px, py, TILE_SIZE, TILE_SIZE);
            } else {
                System.out.println("Player image is not found");
            }
        }
    }

    private void drawPause(GraphicsContext gc, double width, double height) {
        gc.setFill(Color.rgb(0, 0, 0, 0.7));
        gc.fillRect(0, 0, width, height);
        gc.setFill(Color.WHITE);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFont(new Font("Arial", 50));
        gc.fillText("PAUSED", width / 2, height / 2 - 50);
        gc.fillText("Press ESC to continue", width / 2, height / 2 + 50);
    }
}
