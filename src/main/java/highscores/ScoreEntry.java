package highscores;
/**
 * Individual highscore entry for use in HSTable.
 * 
 * 
 * @author Riordan Williams
 */
public class ScoreEntry implements Comparable<ScoreEntry> {

    private final String playerName;
    private final int score;

    public ScoreEntry(String playerName, int score) {
        this.playerName = playerName;
        this.score = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    // Compare by score (highest first)
    @Override
    public int compareTo(ScoreEntry other) {
        return Integer.compare(other.score, this.score);
    }
}

