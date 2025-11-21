package entity;

import model.Level;
import utils.Directions;

public class FlyingAssasin extends NPC {

    public FlyingAssasin(int x, int y, Directions direction) {
        super(x, y, direction);
    }

    @Override
    public void move(Level level) {

    }

    @Override
    public String getEntityType() {
        return "A";
    }
}
