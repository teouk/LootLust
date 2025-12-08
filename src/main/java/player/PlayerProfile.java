package player;

/**
 * Represents a player's profile within the game.
 * A profile stores the player's unique identifier, display name,
 * and their highest level reached. This information is used for
 * progression tracking, saving/loading data, and highscore tables.
 * @author Riordan Williams
 * @version 1.0
 */
public class PlayerProfile {

    /** Unique identifier for the player. */
    private final String playerID;

    /** Display name chosen by the player. */
    private final String playerName;

    /** The highest level reached by this player. */
    private int highestLevel;

    /** Path to this profile's save file */
    private String saveFilePath;

    /**
     * Constructs a new {@code PlayerProfile} with the given ID and name.
     * The highest level defaults to 0 until updated.
     *
     * @param playerID   the unique ID associated with this player
     * @param playerName the display name of the player
     */
    public PlayerProfile(String playerID, String playerName) {
        this.playerID = playerID;
        this.playerName = playerName;
        this.highestLevel = 0;
        this.saveFilePath = "saves/" + playerID + "_save.dat";
    }

    /**
     * Returns the unique identifier of this player.
     *
     * @return the player ID
     */
    public String getPlayerID() {
        return playerID;
    }

    /**
     * Returns the display name of the player.
     *
     * @return the player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Returns the highest level reached by the player.
     *
     * @return the highest level achieved
     */
    public int getHighestLevel() {
        return highestLevel;
    }

    /**
     * Updates the highest level reached by the player,
     * but only if the provided level is greater than the current one.
     *
     * @param level the new level achieved
     */
    public void updateHighestLevel(int level) {
        if (level > this.highestLevel) {
            this.highestLevel = level;
        }
    }

    /**
     * Returns the path to this profile's save file.
     *
     * @return the save file path
     */
    public String getSaveFilePath() {
        return saveFilePath;
    }

    public void setSaveFilePath(String saveFilePath) {
        this.saveFilePath = saveFilePath;
    }

    /**
     * Returns a string representation of this player profile.
     * Includes the player's ID, name, and highest unlocked level.
     *
     * @return a formatted string describing the player profile
     */
    @Override
    public String toString() {
        return playerID + "," + playerName + ","
                + highestLevel + "," + saveFilePath;
    }
}
