package model;

import items.Item;
import entity.Entity;
import items.Item;
import model.Levels;
import utils.Colours;

/**
 * @author Femi Ajayi
 */
public class Positions {

    private int x;
    private int y;
    private String color;
    private Item item;
    private Entity entity;

    public Positions(int x, int y, String color, Item item, Entity entity){
        this.x = x;
        this.y = y;
        this.color = color;
        this.item = item;
        this.entity = entity;       
    }

    public void setX(int x){
        this.x = x;     
    }

    public void setY(int y){
        this.y = y;     
    }

    public void setColor(String color){
        this.color = color;
    }

    public void setItem(Item item){
        this.item = item;
    }

    public void setEntity(Entity entity){
        this.entity = entity;
    }

    public int getX(){
        return x;     
    }

    public int getY(){
        return y;
    }

    public String getColor(){
        return color;
    }

    public Item getItem(){
        return item;
    }

    public Entity getEntity(){
        return entity;
    }

}
