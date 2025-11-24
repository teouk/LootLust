package model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import Items.Item;
import Items.Loot;
import Items.Lever;
import Items.Door;
import Items.Clocks;
import Items.Gate;
import Items.Bomb;
import entity.FloorFollowingThief;
import entity.FlyingAssassin;
import entity.SmartThief;
import entity.Player;
import entity.Entity;
import items.*;
import utils.CoinType;
import utils.Colours;
import utils.Directions;
/**
 * 
 * @author Femi Ajayi
 */
public class Levels {
    private List<String> data;
    private int width;
    private int height;
    private int time;
    private ArrayList<String> colourList = new ArrayList<>();
    private ArrayList<String> itemList = new ArrayList<>();
    private ArrayList<String> entityList = new ArrayList<>();
    private ArrayList<Object> positions = new ArrayList<>();

    public Levels(String file) throws IOException{
        //
        Scanner in = new Scanner (new File (file));
        
        width = in.nextInt();
        height = in.nextInt();
        time = in.nextInt();

        for (int i = 0; i < height * width; i++) {
            int x = in.nextInt();
            int y = in.nextInt();
            String colour = in.next();
            Item item = createItem(in.next());
            Entity entity = createEntity(in.next());

            positions.add(Arrays.asList(x,y,colour,item,entity));
        }
        
    }

    private Tile createTile(String x){
        String[] parts = x.split("");
        Tile tile = tile();
        return tile;
    }

    private Item createItem(String x){
        String[] parts = x.split(",");
        Item item;
        switch (parts[0]) {
            case "LOOT":
                item = new Loot(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),CoinType.valueOf(parts[3]));
                break;
            case "CLOCK":
                item = new Clocks(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Integer.valueOf(parts[3]));
                break;
            case "GATE":
                item = new Gate(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Colours.valueOf(parts[3]));
                break;
            case "LEVER":
                item = new Lever(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Colours.valueOf(parts[3]));
                break;
            case "BOMB":
                item = new Bomb(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                break;
            case "DOOR":
                item = new Door(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                break;
            default:
                throw new AssertionError();
        }
        return item;
    }

    private Entity createEntity(String x){
        String[] parts = x.split(",");
        Entity entity;
        switch (parts[0]) {
            case "Player":
                entity = new Player(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]));
                break;
            case "FLOOR_THIEF":
                entity = new FloorFollowingThief(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Directions.valueOf(parts[3]),Colours.valueOf(parts[4]));
                break;
            case "SMART_THIEF":
                entity = new SmartThief(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Directions.valueOf(parts[3]));
                break;
            case "FLYING_ASSASSIN":
                entity = new FlyingAssassin(Integer.parseInt(parts[1]),Integer.parseInt(parts[2]),Directions.valueOf(parts[3]));
                break;
            default:
                throw new AssertionError();
        }
        return entity;
    }

}
