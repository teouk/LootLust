package entity;

import model.Level;
import utils.Direction;

public abstract class NPC extends Entity {

    public NPC(int x, int y, Direction direction) {
        super(x, y, direction);
    }

    public abstract void move(Level level);
}
