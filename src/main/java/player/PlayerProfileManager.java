package player;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Manages all {@link PlayerProfile} objects in the game.
 * This class supports creating, removing, saving, loading,
 * and selecting player profiles.
 * Profiles are stored in a simple text file
 * (<code>profiles.txt</code>) for persistence.
 * @author Riordan Williams
 * @version 1.2
 */
public class PlayerProfileManager {

    /** List of all loaded player profiles. */
    private final List<PlayerProfile> profiles;
    /** Name of the file where profile data is stored. */
    private static final String PROFILE_FILE = "data/profiles/profiles.txt";

    /**
     * Constructs a new {@code PlayerProfileManager} and automatically loads
     * previously saved player profiles from disk.
     */
    public PlayerProfileManager() {
        this.profiles = new ArrayList<>();
        loadProfiles();
    }

    /**
     * Creates and adds a new player profile
     * if the given ID does not already exist.
     * After adding, profiles are saved to disk.
     * @param playerID   the unique identifier for the player
     * @param playerName the display name of the player
     */
    public void addProfile(String playerID, String playerName) {
        if (selectProfile(playerID) == null) {
            PlayerProfile profile = new PlayerProfile(playerID, playerName);
            profiles.add(profile);
            saveProfiles();
        }
    }

    /**
     * Searches for a profile by its unique player ID.
     * @param playerID the ID of the profile to search for
     * @return the matching {@code PlayerProfile},
     * or {@code null} if none exists
     */
    public PlayerProfile selectProfile(String playerID) {
        for (PlayerProfile profile : profiles) {
            if (profile.getPlayerID().equals(playerID)) {
                return profile;
            }
        }
        return null;
    }

    /**
     * Saves all player profiles to disk in a comma-separated format.
     * Each line contains: {@code playerID,playerName,highestLevel}
     */
    public void saveProfiles() {
        ensureProfileDirectoryExists();
        try (PrintWriter out = new PrintWriter(new FileWriter(PROFILE_FILE))) {
            for (PlayerProfile p : profiles) {
                out.println(p.getPlayerID()
                        + "," + p.getPlayerName()
                        + "," + p.getHighestLevel());
            }
        } catch (IOException e) {
            System.err.println("Error saving profiles: " + e.getMessage());
        }
    }

    /**
    * Removes the profile belonging to the specified player name, if it exists,
    * and then saves the updated profile list to storage.
    *
    * @param playerName the name of the player whose profile should be removed
    */
    public void removeProfile(String playerName) {
        profiles.removeIf(p -> p.getPlayerName().equals(playerName));
        saveProfiles();
    }

    /**
     * Loads player profiles from {@code profiles.txt}.
     * If the file does not exist, the method returns quietly.
     * If profiles are found, they are reconstructed and added to the list.
     */
    private void loadProfiles() {
        profiles.clear();
        File file = new File(PROFILE_FILE);
        if (!file.exists()) {
            return; // No file created yet, that's fine
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String id = parts[0];
                    String name = parts[1];
                    int level = Integer.parseInt(parts[2]);

                    PlayerProfile p = new PlayerProfile(id, name);
                    p.updateHighestLevel(level);
                    profiles.add(p);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error loading profiles: " + e.getMessage());
        }
    }

    /**
     * Helper method to ensure the directory for profiles exists.
     */
    private void ensureProfileDirectoryExists() {
        File file = new File(PROFILE_FILE);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }
    }

    /**
     * Returns a list of all player profiles currently stored.
     * A defensive copy is returned to prevent external modification.
     * @return a new {@code List} containing all profiles
     */
    public List<PlayerProfile> listProfiles() {
        return new ArrayList<>(profiles);
    }
}
