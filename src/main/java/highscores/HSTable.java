package highscores;

import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents a highscore table for a specific game level.
 * Stores up to {@value #MAX_ENTRIES} of the highest scoring {@link ScoreEntry}
 * records, keeps them sorted in descending score order, and provides
 * functionality to save and load highscore data from files.
 * Highscore files are saved under {@code data/highscores/} by default,
 * with each level stored in a file named {@code levelX.txt}
 * @author Riordan Williams
 * @version 1.1
 */
public class HSTable {

    /** Maximum number of highscore entries stored per table. */
    private static final int MAX_ENTRIES = 10;

    /** Default directory where highscore files are stored. */
    private static final String DEFAULT_PATH = "data/highscores/";

    /** List of all highscore entries, kept sorted in descending order. */
    private List<ScoreEntry> entries;

    /**
     * Creates an empty highscore table.
     */
    public HSTable() {
        this.entries = new ArrayList<>();
    }

    /**
     * Adds a new score to the table, then re-sorts the table and enforces
     * the maximum number of entries.
     *
     * @param playerName the name of the player submitting the score
     * @param score      the score achieved
     */
    public void addScore(String playerName, int score) {
        ScoreEntry newEntry = new ScoreEntry(playerName, score);
        entries.add(newEntry);

        // Sort descending
        Collections.sort(entries);

        // Enforce max of 10 entries
        if (entries.size() > MAX_ENTRIES) {
            entries = new ArrayList<>(entries.subList(0, MAX_ENTRIES));
        }
    }

    /**
     * Removes all highscore entries belonging to a given player.
     * Mainly used when deleting or resetting a player profile.
     *
     * @param playerName the player name whose entries should be removed
     */
    public void removeScore(String playerName) {
        entries.removeIf(entry -> entry.playerName().equals(playerName));
    }

    /**
     * Returns a defensive copy of the list of top scores.
     *
     * @return a list of {@link ScoreEntry} objects sorted in descending order
     */
    public List<ScoreEntry> getTopScores() {
        return new ArrayList<>(entries);
    }

    /**
     * Retrieves a score entry for a given player.
     *
     * @param playerName the name of the player to look up
     * @return the matching {@link ScoreEntry}, or {@code null} if none exists
     */
    public ScoreEntry getScore(String playerName) {
        for (ScoreEntry entry : entries) {
            if (entry.playerName().equals(playerName)) {
                return entry;
            }
        }
        return null;
    }

    /**
     * Saves the current highscore table to a text file.
     * Each line in the file is stored as:
     * {@code playerName,score}
     *
     * @param filepath the file path where the highscores should be saved
     */
    public void saveToFile(String filepath) {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filepath))) {

            for (ScoreEntry entry : entries) {
                writer.write(entry.playerName() + "," + entry.score());
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error saving highscores: " + filepath);
            e.fillInStackTrace();
        }
    }

    /**
     * Loads highscore data from a file at the given path.
     * If the file does not exist, the table is simply left empty.
     *
     * @param filepath the file path to load highscores from
     */
    public void loadFromFile(String filepath) {
        entries.clear();

        File file = new File(filepath);
        if (!file.exists()) {
            // No file = no highscores yet
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filepath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 2) {
                    String playerName = parts[0];
                    int score = Integer.parseInt(parts[1]);
                    entries.add(new ScoreEntry(playerName, score));
                }
            }

            Collections.sort(entries);

        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading highscores: " + filepath);
            e.fillInStackTrace();
        }
    }

    /**
     * Loads the highscore table for a specific level.
     * Files are expected to be stored in the form:
     * {@code data/highscores/levelX.txt}
     *
     * @param levelNumber the level whose highscore table to load
     * @return a fully loaded {@code HSTable} instance
     */
    public static HSTable loadForLevel(int levelNumber) {
        HSTable table = new HSTable();
        String path = DEFAULT_PATH + "level" + levelNumber + ".txt";
        table.loadFromFile(path);
        return table;
    }

    /**
     * Saves the current highscore table for the specified level.
     *
     * @param levelNumber the level number associated with this table
     */
    public void saveForLevel(int levelNumber) {
        String path = DEFAULT_PATH + "level" + levelNumber + ".txt";
        saveToFile(path);
    }

    /**
     * Convenience method for submitting a score directly to a level's 
     * highscore file.
     * Loads the existing table, inserts the new score, re-sorts, 
     * and saves it back to disk.
     * @param levelNumber the level the score is associated with
     * @param playerName  the name of the player
     * @param score       the score achieved
     */
    public static void submitScore(int levelNumber,
                                   String playerName,
                                   int score) {
        HSTable table = loadForLevel(levelNumber);
        table.addScore(playerName, score);
        table.saveForLevel(levelNumber);
    }
}
