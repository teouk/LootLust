package entity;

import model.Level;
import utils.Colours;
import utils.Direction;

public class FloorFollowingThief extends NPC {

    private Colours followColour;

    public FloorFollowingThief(int x, int y, Direction directions, Colours followColour) {
        super(x, y, directions);
        this.followColour = followColour;
    }

    public Colours getFollowColour() {
        return followColour;
    }

    @Override
    public void move(Level level) {
        kill();
    }

    @Override
    public String getEntityType() {
        return "F";
    }

    @Override
    public String getSpritePath() {
        return "src/main/resources/images/enemies/Floor_Following_Thief_Down.png";
    }
}
