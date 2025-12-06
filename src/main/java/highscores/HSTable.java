package highscores;
/**
 * Highscore table, displaying a list of best scores per level.
 * 
 * 
 * @author Riordan Williams
 */
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class HSTable {

    private static final int MAX_ENTRIES = 10;

    private List<ScoreEntry> entries;

    public HSTable() {
        this.entries = new ArrayList<>();
    }

    //Add and maintain sorted order and max entries
    public void addScore(String playerName, int score) {
        ScoreEntry newEntry = new ScoreEntry(playerName, score);
        entries.add(newEntry);

        //Sort descending
        Collections.sort(entries);

        //Enforce max of 10 entries
        if (entries.size() > MAX_ENTRIES) {
            entries = new ArrayList<>(entries.subList(0, MAX_ENTRIES));
        }
    }
    //Removes all score entry for playername (Used in deletion)
    public void removeScore(String playerName) {
        entries.removeIf(entry -> entry.getPlayerName().equals(playerName));
    }

    //Returns copy of list
    public List<ScoreEntry> getTopScores() {
        return new ArrayList<>(entries); 
    }
    //Returns score entry that match playername (Unused as of yet)
    public ScoreEntry getScore(String playerName) {
        for (ScoreEntry entry : entries) {
            if (entry.getPlayerName().equals(playerName)) {
                return entry;
            }
        }
        return null;
    }
}


