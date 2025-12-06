package entity;

import model.Level;
import utils.Direction;

/**
 * Flying assassin is a NPC that turns when it reaches the boarder
 *
 * @author Rhys Phillips
 */
public class FlyingAssassin extends NPC {

    public FlyingAssassin(int startX, int startY, Direction startDirection) {
        super(startX, startY, startDirection);
    }

    @Override
    public void move(Level level) {

        // getting the next position
        int nextX = x + direction.getDx();
        int nextY = y + direction.getDy();

        // if next movement is out of bounds reverse movement
        if (nextX < 0 || nextX >= level.getWidth() ||
                nextY < 0 || nextY >= level.getHeight()) {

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
    @Override
    public String getEntityType() {
        return "A";
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/images/enemies/Flying_Assassin_Down.png";
    }
}
