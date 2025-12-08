package model;

import utils.Direction;

import java.io.Serializable;

/**
 * NPC State Data Transfer Object.
 * @param type NPC type
 * @param x Coordinate
 * @param y Coordinate
 * @param direction Direction
 * @param alive Whether the NPC is alive
 * @param followColour Colour to follow
 */
public record NPCState(String type, int x, int y, Direction direction, boolean alive,
                       String followColour) implements Serializable {
}
