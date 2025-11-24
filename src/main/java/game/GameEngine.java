package game;

import entity.*;
import items.*;
import model.*;
import utils.*;
import java.util.*;

public class GameEngine {
    private Level level;
    private double timeRemaining;
    private GameState state;

    public enum GameState {
        PLAYING, WON, LOST
    }

    public GameEngine(Level level) {
        this.level = level;
        this.timeRemaining = level.getTimeLimit();
        this.state = GameState.PLAYING;
    }

    public Level getLevel() {
        return level;
    }

    public double getTimeRemaining() {
        return timeRemaining;
    }

    public GameState getState() {
        return state;
    }
}
