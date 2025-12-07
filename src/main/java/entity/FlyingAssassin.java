package entity;

import model.Level;
import utils.Direction;

/**
 * Flying assassin is a NPC that turns when it reaches the border.
 *
 * @author Rhys Phillips
 * @version 1.0
 */
public class FlyingAssassin extends NPC {
    /**
     * Constructs a FlyingAssassin NPC with the specified starting position
     * and initial direction.
     *
     * @param startX The starting x-coordinate on the game grid.
     * @param startY The starting y-coordinate on the game grid.
     * @param startDirection The initial direction it is facing.
     */
    public FlyingAssassin(int startX, int startY, Direction startDirection) {
        super(startX, startY, startDirection);
    }

    /**
     * It moves the Flying Assassin in the direction it is facing.
     * @param level the current level
     */
    @Override
    public void move(Level level) {
        // getting the next position
        int nextX = x + direction.getDx();
        int nextY = y + direction.getDy();

        // if the next movement is out of bounds, reverse movement
        if (nextX < 0 || nextX >= level.getWidth()
                || nextY < 0 || nextY >= level.getHeight()) {

            direction = direction.opposite(); // Reverse movement
            return;
        }
        //otherwise just move
        x = nextX;
        y = nextY;

        // Check for collisions with other NPCs
        // If the assassin lands on another NPC, remove that NPC from the game
        for (NPC npc : level.getNPCs()) {
            if (npc != this && npc.isAlive()
                    && npc.getX() == x
                    && npc.getY() == y) {
                // Removing it from the game loop
                npc.kill();
            }
        }
    }

    /**
     * Gets the entity type.
     * @return Entity type as string.
     */
    @Override
    public String getEntityType() {
        return "A";
    }

    /**
     * Gets the sprite path.
     * @return Sprite path as a string.
     */
    @Override
    public String getSpritePath() {
        return "src/main/resources/images/enemies/Flying_Assassin_Down.png";
    }
}
