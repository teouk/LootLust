package player;
/**
 * Represents Player Profiles. Stores progression and identifiers.
 * Used in Highscore table, as well as saving/loading individual progress.
 * 
 * @author Riordan Williams
 */


/*Basic implementation done, will figure out persistence soon.*/
public class PlayerProfile {

    private String playerID;
    private String playerName;
    private int highestLevel;

    public PlayerProfile(String playerID, String playerName) {
        this.playerID = playerID;
        this.playerName = playerName;
        this.highestLevel = 0;
    }

    public String getPlayerID() {
        return null;
    }

    public String getPlayerName() {
        return null;
    }

    public int getHighestLevel() {
        return 0;
    }

    //Update highest level if current level higher.
    public void updateHighestLevel(int level) {
            if (level > this.highestLevel) {
            this.highestLevel = level;
        }
    }
}

