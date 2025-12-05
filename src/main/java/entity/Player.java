package entity;

import utils.Direction;

public class Player extends Entity {

    private int score;

    public Player(int x, int y) {
        super(x, y, Direction.DOWN);
        this.score = 0;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) { // Needed for SaveManager
        this.score = score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    @Override
    public String getEntityType() {
        return "P";
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/images/player.png";
    }
}
