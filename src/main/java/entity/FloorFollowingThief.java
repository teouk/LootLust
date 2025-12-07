package entity;

import model.Level;
import model.Tile;
import utils.Colours;
import utils.Direction;

/**
 * FloorFollowingThief NPC that moves by following the coloured
 * floor tiles that match its assigned colour.
 * @author Rhys
 * Always tries to follow the left most path
 */
public class FloorFollowingThief extends NPC {
    /** Path to the sprite for the floor-following thief. */
    private static final String FLOOR_FOLLOWING_THIEF_SPRITE_PATH =
            "src/main/resources/images/enemies/Floor_Following_Thief_Down.png";
    /** Colour the thief must follow. */
    private final Colours followColour;

    /**
     * Creates a new floor following thief.
     * @param x Starting x position
     * @param y starting y position
     * @param directions initial facing direction
     * @param followColour colour of tile thief must follow
     */
    public FloorFollowingThief(int x, int y,
                               Direction directions,
                               Colours followColour) {
        super(x, y, directions);
        this.followColour = followColour;
    }

    /**
     * Returns the colour the thief must follow.
     * @return followColour
     */
    public Colours getFollowColour() {
        return followColour;
    }

    /**
     * Moves the thief one step in the highest priority movement.
     * @param level current level
     */
    @Override
    public void move(Level level) {

        Direction left = direction.rotateLeft();
        Direction right = direction.rotateRight();
        Direction back = direction.opposite();

        //if it can move try move left first
        if (canMoveInto(level, left)) {
            direction = left;
            step(direction);
            return;
        }

        //if it can move, then try straight next
        if (canMoveInto(level, direction)) {
            step(direction);
            return;
        }

        //if it can move, then try right next
        if (canMoveInto(level, right)) {
            direction = right;
            step(direction);
            return;
        }

        // has to go back
        direction = back;
        step(direction);
    }

    /**
     * Checks if the thief can move into the tile in the given direction.
     *
     * @param level current level
     * @param dir direction to check
     * @return True if movement is possible, False if not
     */
    private boolean canMoveInto(Level level, Direction dir) {
        int nx = x + dir.getDx();
        int ny = y + dir.getDy();

        // bounds check
        if (nx < 0 || nx >= level.getWidth()) {
            return false;
        }
        if (ny < 0 || ny >= level.getHeight()) {
            return false;
        }

        //only move if the tile colour matches
        Tile tile = level.getTile(nx, ny);
        return tile.hasColour(followColour);
    }

    /**
     * Moves the NPC by one tile in the provided direction.
     * @param dir movement direction
     */
    private void step(Direction dir) {
        x += dir.getDx();
        y += dir.getDy();
    }

    /**
     * Returns the entity type.
     * @return Entity type as a string e.g. "P" for Player.
     */
    @Override
    public String getEntityType() {
        return "F";
    }

    /**
     * Returns the sprite path of the floor-following thief.
     * @return Sprite path as a string.
     */
    @Override
    public String getSpritePath() {
        return FLOOR_FOLLOWING_THIEF_SPRITE_PATH;
    }
}
