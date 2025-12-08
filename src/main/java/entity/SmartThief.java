package entity;

import items.*;
import model.Level;
import model.Tile;
import utils.Direction;
import java.util.*;

/**
 * Smart Thief NPC that moves towards loot or the door.
 * @author Teoman Pisenis
 * @version 1.0
 */
public class SmartThief extends NPC {
    /** Smarter Thief movement counter. */
    private int tickCounter = 0;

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
                        // Returns the first move found.
                        return current.firstMove;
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
        if (nextX < 0 || nextX >= level.getWidth()
                || nextY < 0 || nextY >= level.getHeight()) {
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

        // Checks if the thief is on the same tile as any other item
        Item item = level.getItemAt(nextX, nextY);
        return !(item instanceof Bomb)
                && (!(item instanceof Gate)
                || ((Gate) item).isOpen());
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
            Direction randomMove =
                    validMoves.get((int) (Math.random() * validMoves.size()));
            this.x += randomMove.getDx();
            this.y += randomMove.getDy();
            this.direction = randomMove;
        }
    }

    /**
     * Checks if there is any loot remaining in the level
     * and its type is either Loot or Lever.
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

    /**
     * Represents a node used for pathfinding in the SmartThief class.
     * @param x the x-coordinate of the node
     * @param y the y-coordinate of the node
     * @param firstMove the initial direction taken to reach this node
     */
    private record Node(int x, int y, Direction firstMove) {

    }

    /**
     * Checks if the tile at (x, y) is a valid target.
     * @param level current level
     * @param x coordinate x of item
     * @param y coordinate y of item
     * @param validLoot true if the target must be loot or lever,
     *                 false otherwise
     * @return true if the tile is a valid target, false otherwise
     */
    private boolean isTarget(Level level, int x, int y, boolean validLoot) {
        Item item = level.getItemAt(x, y);
        if (item == null || item.isCollected()) {
            return false;
        }
        if (validLoot) {
            return item instanceof Loot
                    || item instanceof Lever
                    || item instanceof Clocks;
        }
        return item instanceof Door;
    }

    /**
     * Moves the Smart Thief towards the target using the BFS algorithm.
     * @param level current level
     */
    @Override
    public void move(Level level) {
        // slower movement handler
        tickCounter++;
        int moveCooldown = 2;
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
