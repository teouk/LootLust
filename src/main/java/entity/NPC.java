package entity;

import model.Level;
import utils.Directions;

public abstract class NPC extends Entity {

    public NPC(int x, int y, Directions direction) {
        super(x, y, direction);
    }

    public abstract void move(Level level);
}
