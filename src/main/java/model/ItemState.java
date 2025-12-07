package model;

import java.io.Serializable;

/**
 * Represents the state of an item within a level.
 * @param type The type of item
 * @param x The x coordinate of the item
 * @param y The y coordinate of the item
 * @param collected Represents a collected item
 * @param exploded Optional fields specific to item types Bomb
 * @param triggered Represents a triggered item
 * @param locked Represents a locked door
 * @param open Represents an open door
 * @author James
 */
public record ItemState(String type,
                        int x,
                        int y,
                        boolean collected,
                        boolean exploded,
                        boolean triggered,
                        boolean locked,
                        boolean open) implements Serializable {
}
