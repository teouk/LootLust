package entity;

import utils.Direction;

/**
 * Player entity class, stores player stats,
 * facing direction and its sprite path.
 * @author Teoman Pisenis
 * @version 1.0
 */
public class Player extends Entity {
    /** Player score. */
    private int score;
    /**
     * Constructs a player entity.
     * @param x Coordinate on the x-axis.
     * @param y Coordinate on the y-axis.
     */
    public Player(int x, int y) {
        super(x, y, Direction.DOWN);
        this.score = 0;
    }

    /**
     * Returns player's score.
     * @return score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets player's score.
     * @param score New score.
     */
    public void setScore(int score) { // Needed for SaveManager
        this.score = score;
    }

    /**
     * Increases a player's score by a given amount.
     * @param points Amount to increase score by.
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Returns the entity type as a string e.g. "P" for Player.
     * @return Entity type as a string.
     */
    @Override
    public String getEntityType() {
        return "P";
    }

    /**
     * Returns the sprite path of the player.
     * @return Sprite path as a string.
     */
    @Override
    public String getSpritePath() {
        return "src/main/resources/images/player/player.png";
    }
}
