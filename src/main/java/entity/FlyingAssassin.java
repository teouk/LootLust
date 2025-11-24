package entity;

import model.Level;
import utils.Directions;

/**
 * Flying assassin is a NPC that turns when it reaches the boarder
 *
 * @author Rhys Phillips
 */
public class FlyingAssassin extends NPC {
    //current position, direction and level boundaries of the flying assassin
    private int x;
    private int y;
    private Directions direction;
    private int levelWidth;
    private int levelHeight;

    /**
     * Creates a new Flying assassin
     *
     * @param startX starting x coordinate
     * @param startY starting y coordinate
     * @param startDirection starting movement direction (which way its facing)
     */
    public FlyingAssassin(int startX, int startY, Directions startDirection) {
        super(startX, startY, startDirection);
        this.levelWidth = levelWidth;
        this.levelHeight = levelHeight;
    }

    public void tick() {
        int nextX = x;
        int nextY = y;

        switch (direction) {
            case UP: nextY--; break;
            case DOWN: nextY++; break;
            case LEFT: nextX--; break;
            case RIGHT: nextX++; break;
        }

        // checking if the next move will hit a boundary
        if (nextX < 0 || nextX >= levelWidth|| nextY < 0 || nextY >= levelHeight) {
            reverse(); // change the direction
            return;
        }

        //otherwise just move
        x = nextX;
        y = nextY;
    }

    /**
     * reverses the direction of the flying assassin
     */
    private void reverse(){
        direction = switch (direction) {
            case UP -> Directions.DOWN;
            case DOWN -> Directions.UP;
            case LEFT -> Directions.RIGHT;
            case RIGHT -> Directions.LEFT;
        };
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Directions getDirection() {
        return direction;
    }

    @Override
    public String getEntityType() {
        return "A";
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/images/enemies/Flying_Assassin_Down.png";
    }

    @Override
    public void move(Level level) {

    }
}
