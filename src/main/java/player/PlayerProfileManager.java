package player;
/**
 * Manages Player profiles, supporting creation, removal, and selection.
 * 
 * 
 * @author Riordan Williams
 */

import java.util.List;
import java.util.ArrayList;
/*Basic methods implemented, will expand on persistence soon. Figuring out how it works in Java. */

public class PlayerProfileManager {

    private List<PlayerProfile> profiles;
    //constructor
    public PlayerProfileManager() {
        this.profiles = new ArrayList<>();

    }
    //Adds new profile to the List.
    public PlayerProfile addProfile(String playerID, String playerName) {
        PlayerProfile profile = new PlayerProfile(playerID, playerName);
        profiles.add(profile);
        return profile;
    }
    //Removes profiles matching playerID
    public boolean removeProfile(String playerID) {
        return profiles.removeIf(p -> p.getPlayerID().equals(playerID));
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
    //lists profiles
    public List<PlayerProfile> listProfiles() {
        return new ArrayList<>(profiles);
    }
}

