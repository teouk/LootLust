package entity;

import model.Level;
import utils.Direction;

public class SmartThief extends NPC {

    public SmartThief(int x, int y, Direction direction) {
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
        return "src/main/resources/images/enemies/Smart_Thief_Down.png";
    }
}
