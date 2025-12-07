package highscores;

/**
 * Represents a single high score entry used within the {@code HSTable}.
 * Each entry stores the player's name and their associated score.
 * 
 * This class implements {@link Comparable} so entries can be sorted
 * in descending order based on score (highest scores first).
 *
 * @author Riordan Williams
 * @version 1.0
 */
public class ScoreEntry implements Comparable<ScoreEntry> {

    /** The name of the player associated with this score. */
    private final String playerName;

    /** The score achieved by the player. */
    private final int score;

    /**
     * Creates a new {@code ScoreEntry} containing a player's name and score.
     *
     * @param playerName the name of the player
     * @param score      the score achieved by the player
     */
    public ScoreEntry(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }

    /**
     * Returns the name of the player who achieved this score.
     *
     * @return the player's name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Returns the numeric score associated with this entry.
     *
     * @return the score value
     */
    public int getScore() {
        return score;
    }

    /**
     * Compares this score entry with another for sorting purposes.
     * 
     * Sorting is performed in **descending** order, meaning higher
     * scores appear before lower ones.
     * 
     *
     * @param other the other score entry to compare against
     * @return a negative integer, zero, or a positive integer depending on
     *         whether this score is greater than, equal to, or less than the other's score
     */
    @Override
    public int compareTo(ScoreEntry other) {
        return Integer.compare(other.score, this.score);
    }
}
