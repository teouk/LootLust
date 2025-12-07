package highscores;
/**
 * Highscore table, displaying a list of best scores per level.
 * 
 * 
 * @author Riordan Williams
 */
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class HSTable {

    private static final int MAX_ENTRIES = 10;
    private static final String DEFAULT_PATH = "data/highscores/";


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
    //Saves highscore to file.
    public void saveToFile(String filepath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filepath))) {

            for (ScoreEntry entry : entries) {
                writer.write(entry.getPlayerName() + "," + entry.getScore());
                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Error saving highscores: " + filepath);
            e.printStackTrace();
        }
    }
    //Loads highcore from file
    public void loadFromFile(String filepath) {
        entries.clear();

        File file = new File(filepath);
        if (!file.exists()) {
            // No file = no highscores yet
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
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
            e.printStackTrace();
        }
    }
    //Loads the current highscores for a nonspecific level.
    public static HSTable loadForLevel(int levelNumber) {
        HSTable table = new HSTable();
        String path = DEFAULT_PATH + "level" + levelNumber + ".txt";
        table.loadFromFile(path);
        return table;
    }
    //Saves current highscores for a nonspecific level
    public void saveForLevel(int levelNumber) {
        String path = DEFAULT_PATH + "level" + levelNumber + ".txt";
        saveToFile(path);
    }
    //Submit score to file, sort and save.
    public static void submitScore(int levelNumber, String playerName, int score) {
        HSTable table = loadForLevel(levelNumber);
        table.addScore(playerName, score);
        table.saveForLevel(levelNumber);
    }
}