package player;
/**
 * Manages Player profiles, supporting creation, removal, and selection.
 * 
 * 
 * @author Riordan Williams
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
/*Basic methods implemented, will expand on persistence soon. Figuring out how it works in Java. */

public class PlayerProfileManager {

    private final List<PlayerProfile> profiles;
    private static final String PROFILE_FILE = "profiles.txt";

    //constructor
    public PlayerProfileManager() {
        this.profiles = new ArrayList<>();
        loadProfiles();

    }
    //Adds new profile to the List.
    public void addProfile(String playerID, String playerName) {
        if (selectProfile(playerID) == null) {
            PlayerProfile profile = new PlayerProfile(playerID, playerName);
            profiles.add(profile);
            saveProfiles();
        }
    }
    //Removes profiles matching playerID
    public boolean removeProfile(String playerID) {
        boolean removed = profiles.removeIf(p -> p.getPlayerID().equals(playerID));
        if (removed) {
            saveProfiles();
        }
        return removed;
    }

    //Checks list for matching PlayerID, returns null if not found.
    public PlayerProfile selectProfile(String playerID) {
        for (PlayerProfile profile : profiles) {
            if (profile.getPlayerID().equals(playerID)) {
                return profile;
            }
        }
        return null;
    }

    /**
     * Saves profiles to profiles.txt
     */
    public void saveProfiles() {
        try (PrintWriter out = new PrintWriter(new FileWriter(PROFILE_FILE))) {
            for (PlayerProfile p : profiles) {
                out.println(p.getPlayerID() + "," + p.getPlayerName() + "," + p.getHighestLevel());
            }
        } catch (IOException e) {
            System.err.println("Error saving profiles: " + e.getMessage());
        }
    }

    /**
     * Loads profiles from profiles.txt
     */
    private void loadProfiles() {
        profiles.clear();
        File file = new File(PROFILE_FILE);
        if (!file.exists()) return; // No file created yet, that's fine

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String id = parts[0];
                    String name = parts[1];
                    int level = Integer.parseInt(parts[2]);

                    PlayerProfile p = new PlayerProfile(id, name);
                    // Manually set the level by "updating" it from 0 to the saved value
                    p.updateHighestLevel(level);
                    profiles.add(p);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error loading profiles: " + e.getMessage());
        }
    }

    //lists profiles
    public List<PlayerProfile> listProfiles() {
        return new ArrayList<>(profiles);
    }
}

