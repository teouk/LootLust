package entity;

import model.Level;
import utils.Directions;
import java.util.Objects;

public class SmartThief extends NPC {

    public SmartThief(int x, int y, Directions direction) {
        super(x, y, direction);
    }

    /*private void findNearestPath(Level level) {
        List<Item> path = new ArrayList<>();

        for (Item item : level.getItems()) {
             (!item.isCollected()) {
                if (item instanceof Loot || item instanceof GateAndLevers) {
                    path.add(item);
                }
            }
        }

        if (path.isEmpty()) {
            for (Item item : level.getItems()) {
                if (item instanceof Door) {
                    path.add(item);
                }
            }
        }
    }*/

    @Override
    public void move(Level level) {

    }

    @Override
    public String getEntityType() {
        return "S";
    }

    @Override
    public String getSpritePath() {
        return Objects.requireNonNull(getClass().getResource("/entity/smart_thief.png")).toString();
    }
}
