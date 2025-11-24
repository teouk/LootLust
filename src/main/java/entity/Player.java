package entity;

import utils.Directions;

public class Player extends Entity {

    private int score;

    public Player(int x, int y) {
        super(x, y, Directions.DOWN);
        this.score = 0;
    }

    public int getScore() {
        return score;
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
        return "images/player/player.png";
    }
}
