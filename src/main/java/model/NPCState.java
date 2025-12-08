package model;

import utils.Direction;

import java.io.Serializable;

public record NPCState(String type, int x, int y, Direction direction, boolean alive,
                       String followColour) implements Serializable {
}
