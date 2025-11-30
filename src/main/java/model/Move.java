package model;

import entity.Entity;
import utils.Colours;
import utils.Direction;

/**
 * The Move Class for moving entites around the board
 * @author Femi Ajayi
 */

public class Move {

    public Move(Entity ent){
            Direction dir = ent.getDirection();
            int x = ent.getX();
            int y = ent.getY();
            if (!(isOutOfBounds(x, y, dir))){
                if (!(isColorWrong(x,y,dir))){
                    ent.setDirection(dir);
                    switch (dir) {
                    case LEFT:
                        x--;
                        break;
                    case RIGHT:
                        x++;
                        break;
                    case UP:
                        y++;
                        break;
                    case DOWN:
                        y--;
                        break;
                    default:
                        break;
                    }
                    ent.setX(x);
                    ent.setY(y);
                }
            }
        }

    private boolean isColorWrong(int x, int y, Direction dir){
        Colours[] currentColour = Level.getTile(x,y).getTileColours();
        switch (dir) {
            case LEFT:
                x--;
                break;
            case RIGHT:
                x++;
                break;
            case UP:
                y++;
                break;
            case DOWN:
                y--;
                break;
            default:
                break;
        }
        Colours[] nextColour = Level.getTile(x,y).getTileColours();
        if (currentColour.equals(nextColour)){
            return false;
        }
        return true;
    }

    private boolean isOutOfBounds(int x, int y, Direction dir){
        switch (dir) {
            case LEFT:
                x--;
                break;
            case RIGHT:
                x++;
                break;
            case UP:
                y++;
                break;
            case DOWN:
                y--;
                break;
            default:
                break;
        }
        if (x > Level.getWidth()) {
            return true;
        }
        if (y > Level.getHeight()) { 
            return true;
        }
        return false;
    }

}
