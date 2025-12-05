package entity;

import items.*;
import model.Level;
import model.Tile;
import utils.Direction;
import java.util.*;

public class SmartThief extends NPC {
    /**
     * Constructs a Smart Thief entity.
     * @param x location on the x-axis
     * @param y location on the y-axis
     * @param direction facing direction
     */
    public SmartThief(int x, int y, Direction direction) {
        super(x, y, direction);
    }

    /**
     * Finds the shortest path to the target using BFS.
     * @param level current level
     * @param validLoot true if the target must be loot or lever,
     *                 false otherwise
     * @return the direction of the shortest path to the target,
     * null if no path is found
     */
    private Direction findShortestPath(Level level, boolean validLoot) {
        Queue<Node> queue = new LinkedList<>();
        boolean[][] visited = new boolean[level.getWidth()][level.getHeight()];
        visited[x][y] = true;

        for (Direction direction : Direction.values()) {
            int nextX = x + direction.getDx();
            int nextY = y + direction.getDy();
            if (isValidMove(level, x, y, nextX, nextY)) {
                if (isTarget(level, nextX, nextY, validLoot)) {
                    return direction;
                }
                visited[nextX][nextY] = true;
                queue.add(new Node(nextX, nextY, direction));
            }
        }

        // Runs BFS algorithm.
        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // This checks neighboring tiles for valid moves.
            for (Direction direction : Direction.values()) {
                int nextX = current.x + direction.getDx();
                int nextY = current.y + direction.getDy();

                // Checks if the move is valid and not visited yet.
                if (isValidMove(level, current.x, current.y, nextX, nextY)
                        && !visited[nextX][nextY]) {
                    // Checks if the next tile is a target.
                    if (isTarget(level, nextX, nextY, validLoot)) {
                        return current.firstMove; // Returns the first move found.
                    }

                    visited[nextX][nextY] = true;
                    queue.add(new Node(nextX, nextY, current.firstMove));
                }
            }
        }
        return null; // No valid path found.
    }

    /**
     * Checks if the move from current tile to next tile is valid.
     * @param level current level
     * @param currentX current tile X coordinate
     * @param currentY current tile Y coordinate
     * @param nextX next tile X coordinate
     * @param nextY next tile Y coordinate
     * @return true if the move is valid, false otherwise
     */
    private boolean isValidMove(Level level,
                                int currentX,
                                int currentY,
                                int nextX,
                                int nextY) {
        if (nextX < 0 || nextX >= level.getWidth() ||
                nextY < 0 || nextY >= level.getHeight()) {
            return false;
        }

        // Checks if colour of current tile matches colour of next tile.
        Tile currentTile = level.getTile(currentX, currentY);
        Tile nextTile = level.getTile(nextX, nextY);

        if (currentTile == null || nextTile == null) {
            return false;
        }

        if (!currentTile.isMutualColour(nextTile)) {
            return false;
        }

        // Checks if the player is on the same tile as the thief.
        Player p = level.getPlayer();
        if (currentX == p.getX() && currentY == p.getY()) {
            return false;
        }

        // Checks if the thief is on the same tile as any other NPC.
        for (NPC npc : level.getNPCs()) {
            if (npc != this && npc.isAlive() && npc.getX()
                    == currentX && npc.getY() == currentY) {
                return false;
            }
        }

        // Checks if the thief is on the same tile as any other item such as bomb or gate.
        Item item = level.getItemAt(nextX, nextY);
        if (item instanceof Bomb || (item instanceof Gate && !((Gate) item).isOpen())) {
            return false;
        }
        return true;
    }

    /**
     * If Smart Thief cannot find the shortest path, it will move randomly.
     * @param level current level
     */
    private void moveRandomly(Level level) {
        List<Direction> validMoves = new ArrayList<>();
        for (Direction direction : Direction.values()) {
            int nextX = x + direction.getDx();
            int nextY = y + direction.getDy();
            if (isValidMove(level, x, y, nextX, nextY)) {
                validMoves.add(direction);
            }
        }
        if (!validMoves.isEmpty()) {
            Direction randomMove = validMoves.get((int) (Math.random() * validMoves.size()));
            this.x += randomMove.getDx();
            this.y += randomMove.getDy();
            this.direction = randomMove;
        }
    }

    /**
     * Checks if there is any loot remaining in the level and its type is either Loot or Lever.
     * @param level current level
     * @return true if there is any loot remaining, false otherwise
     */
    private boolean isRemainingTarget(Level level) {
        for (Item item : level.getItems()) {
            if (item.isCollectable() && !item.isCollected()) {
                if (item instanceof Loot
                        || item instanceof Lever
                        || item instanceof Clocks) {
                    return true;
                }
            }
        }
        return false;
    }


    // This class is used to store the nodes in the BFS algorithm.
    private static class Node {
        int x;
        int y;
        Direction firstMove;

        Node(int x, int y, Direction firstMove) {
            this.x = x;
            this.y = y;
            this.firstMove = firstMove;
        }
    }

    /**
     * Checks if the tile at (x, y) is a valid target.
     * @param level current level
     * @param x coordinate x of item
     * @param y coordinate y of item
     * @param validLoot true if the target must be loot or lever, false otherwise
     * @return true if the tile is a valid target, false otherwise
     */
    private boolean isTarget(Level level, int x, int y, boolean validLoot) {
        Item item = level.getItemAt(x, y);
        if (item == null || item.isCollected()) {
            return false;
        }
        if (validLoot) {
            return item instanceof Loot || item instanceof Lever || item instanceof Clocks;
        }
        return item instanceof Door;
    }

    private int moveCooldown = 2;   // Smart Thief moves every 2 NPC ticks slower
    private int tickCounter = 0;

    /**
     * Moves the Smart Thief towards the target using the BFS algorithm.
     * @param level current level
     */
    @Override
    public void move(Level level) {

        // slower movement handler
        tickCounter++;
        if (tickCounter < moveCooldown) {
            return;
        }
        tickCounter = 0;

        // Check if we are looking for loot or the door.
        boolean validLoot = isRemainingTarget(level);

        // Find the shortest path to the target using BFS.
        Direction nextMove = findShortestPath(level, validLoot);

        // If no path is found, move randomly.
        if (nextMove == null) {
            moveRandomly(level);
        } else {
            // Move in the direction of the shortest path.
            x += nextMove.getDx();
            y += nextMove.getDy();
            direction = nextMove;
        }
    }

    /**
     * Returns the entity type.
     * @return Entity type as a string e.g. "S" for Smart Thief.
     */
    @Override
    public String getEntityType() {
        return "S";
    }

    /**
     * Returns the sprite path of the Smart Thief.
     * @return Sprite path as a string.
     */
    @Override
    public String getSpritePath() {
        return "src/main/resources/images/enemies/Smart_Thief_Down.png";
    }
}
