//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 18-April-2025
import java.util.*;
import java.util.stream.Collectors;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Enumeration representing the different roles a cricket player can have.
 * These roles determine the player's primary skill set and are used when
 * creating player objects and displaying categorized statistics.
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
enum Role {
    Batsman,
    Bowler,
    AllRounder,
    Wicketkeeper;
}

/**
 * Interface defining basic operations for updating and retrieving
 * individual statistical fields for a player.
 * This allows flexibility in how different types of players manage
 * their stats (runs, wickets, matches, etc.), while enforcing a
 * consistent API for all subclasses of Player.
 *
 * @author Muhammad Zohaib Talat
 * @version 1.0
 * @email muhammadzohaib.talat@ucalgary.ca
 */
interface StatTracking {
    /**
     * Updates the specified stat by the given value.
     * @param stat  The name of the stat to update (e.g., "Runs", "Wickets")
     * @param value The amount to add to the current stat
     */
    void updateStat(String stat, int value);

    /**
     * Retrieves the current value of a specified stat.
     * @param stat The name of the stat to retrieve
     * @return The current value of the stat, or -1 if the stat is invalid
     */
    int getStat(String stat);
}

/**
 * Abstract base class representing a cricket player.
 * This class encapsulates all core attributes and behaviors common to all player types.
 * Each player is assigned a unique jersey number within their team,
 * and their statistics can be updated and retrieved through the StatTracking interface.
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
abstract class Player implements Comparable<Player>, StatTracking {

    // Identity Information
    /**
     * The player's full name (e.g., "Virat Kohli")
     */
    private final String name;
    /**
     * Unique jersey number within the team
     */
    private final int jerseyNumber;
    /**
     * The player's designated role (e.g., Batsman, Bowler)
     */
    private final Role role;
    /**
     * The team this player belongs to
     */
    private final Team team;

    // Performance Statistics
    /**
     * Total matches played by the player
     */
    protected int matches;
    /**
     * Total runs scored by the player
     */
    protected int runs;
    /**
     * Total wickets taken by the player
     */
    protected int wickets;
    /**
     * Total catches taken by the player
     */
    protected int catches;

    /**
     * Constructs a new Player with all relevant identity and statistical information.
     * This constructor is used by subclasses (Batsman, Bowler, etc.) to initialize fields.
     *
     * @param name        The full name of the player (e.g., "Virat Kohli")
     * @param jerseyNumber The unique jersey number within the team
     * @param role        The role of the player (Batsman, Bowler, etc.)
     * @param team        The team object this player belongs to
     * @param matches     The number of matches the player has played
     * @param runs        The number of runs scored by the player
     * @param wickets     The number of wickets taken by the player
     * @param catches     The number of catches taken by the player
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public Player(String name, int jerseyNumber, Role role, Team team, int matches, int runs, int wickets, int catches) {
        // Initialize identity fields
        this.name = name;
        this.jerseyNumber = jerseyNumber;
        this.role = role;
        this.team = team;

        // Initialize performance statistics
        this.matches = matches;
        this.runs = runs;
        this.wickets = wickets;
        this.catches = catches;
    }

    /**
     * Gets the player's name.
     *
     * @return The full name of the player.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public String getName() { return name; }

    /**
     * Gets the player's jersey number.
     *
     * @return The player's jersey number.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public int getJerseyNumber() { return jerseyNumber; }

    /**
     * Gets the role of the player (e.g., Batsman, Bowler).
     *
     * @return The player's role as a {@link Role} enum.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public Role getRole() { return role; }

    /**
     * Updates a specific statistical field for the player.
     * Accepts the stat name as a string and increments its current value.
     *
     * @param stat  The name of the stat to update.
     * @param value The value to add to the existing stat.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public void updateStat(String stat, int value) {
        // Update the appropriate stat based on the string identifier
        switch (stat) {
            case "Matches" -> matches += value;  // Add to matches played
            case "Runs" -> runs += value;        // Add to total runs
            case "Wickets" -> wickets += value;  // Add to wickets taken
            case "Catches" -> catches += value;  // Add to catches taken
        }
    }

    /**
     * Retrieves the current value of a specific statistical field for the player.
     *
     * @param stat The name of the stat to retrieve.
     * @return The current value of the stat, or -1 if the stat is not recognized.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public int getStat(String stat) {
        // Return the appropriate stat based on the string identifier
        return switch (stat) {
            case "Matches" -> matches;
            case "Runs" -> runs;
            case "Wickets" -> wickets;
            case "Catches" -> catches;
            default -> -1;  // Invalid stat name
        };
    }

    /**
     * Compares this player to another player for sorting purposes.
     * Players are first compared by their team name alphabetically,
     * and then by their jersey number numerically.
     *
     * @param other The other player to compare to.
     * @return A negative integer, zero, or a positive integer as this player
     *         is less than, equal to, or greater than the specified player.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Override
    public int compareTo(Player other) {
        // First sort by team name alphabetically,
        // then by jersey number if teams are the same
        return Comparator.comparing(Player::getTeamName)
                .thenComparingInt(Player::getJerseyNumber)
                .compare(this, other);
    }

    /**
     * Returns the name of the team this player belongs to.
     * This is used internally to support sorting players by team.
     *
     * @return The team name as a string.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public String getTeamName() {
        return team.getName();
    }

    /**
     * Checks equality between this player and another object.
     * Two players are considered equal if they have the same jersey number
     * and belong to the same team.
     *
     * @param obj The object to compare with.
     * @return true if the players are considered equal, false otherwise.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Override
    public boolean equals(Object obj) {
        // Reference check
        if (this == obj) return true;

        // Null check and type check
        if (obj == null || getClass() != obj.getClass()) return false;

        // Cast and compare key fields
        Player player = (Player) obj;
        return jerseyNumber == player.jerseyNumber && team.equals(player.team);
    }

    /**
     * Generates a hash code for this player.
     * Consistent with {@link #equals(Object)}, the hash is based on
     * the jersey number and team to ensure reliable behavior in hash-based collections.
     *
     * @return Hash code of the player.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Override
    public int hashCode() {
        return Objects.hash(jerseyNumber, team);
    }

    /**
     * Returns a formatted string representation of the player,
     * including their name, role, jersey number, and statistics.
     *
     * @return Readable string representing the player's data.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    @Override
    public String toString() {
        return String.format("%s (%s) [Jersey: %d, Matches: %d, Runs: %d, Wickets: %d, Catches: %d]",
                name, role, jerseyNumber, matches, runs, wickets, catches);
    }
}

// INHERITANCE: Player Role Subclasses
// These extend the abstract Player class to represent specific cricket roles
// Each subclass sets default values for stats based on the player's primary responsibility
// All below functions are made by;
// author Muhammad Zohaib Talat
// version 1.0
// email muhammadzohaib.talat@ucalgary.ca
/**
 * Represents a Batsman player, whose primary role is scoring runs.
 * Wickets are automatically set to 0 since batsmen do not bowl.
 */
class Batsman extends Player {
    public Batsman(String name, int jersey, Team team, int matches, int runs, int catches) {
        super(name, jersey, Role.Batsman, team, matches, runs, 0, catches);
    }
}
/**
 * Represents a Bowler player, whose primary role is taking wickets.
 * Runs are automatically set to 0 since bowlers typically do not bat significantly.
 */
class Bowler extends Player {
    public Bowler(String name, int jersey, Team team, int matches, int wickets, int catches) {
        super(name, jersey, Role.Bowler, team, matches, 0, wickets, catches);
    }
}
/**
 * Represents an AllRounder player who contributes as both a batsman and a bowler.
 * Both runs and wickets are provided for this role.
 */
class AllRounder extends Player {
    public AllRounder(String name, int jersey, Team team, int matches, int runs, int wickets, int catches) {
        super(name, jersey, Role.AllRounder, team, matches, runs, wickets, catches);
    }
}
/**
 * Represents a Wicketkeeper player, a fielding specialist who also bats.
 * Wickets are automatically set to 0 since they do not bowl.
 */
class Wicketkeeper extends Player {
    public Wicketkeeper(String name, int jersey, Team team, int matches, int runs, int wickets, int catches) {
        super(name, jersey, Role.Wicketkeeper, team, matches, runs, wickets, catches);
    }
}
/**
 * Represents a cricket team that consists of multiple players.
 * Each team has a name, a number of matches won, and a list of players.
 * This class supports functionality for:
 * - Adding and removing players
 * - Looking up players by jersey number
 * - Comparing teams alphabetically
 * - Tracking wins
 */
class Team implements Comparable<Team> {

    /**
     * Name of the team (e.g., \"India\", \"Australia\")
     */
    private final String name;
    /**
     * Number of matches this team has won
     */
    private int wins;
    /**
     * List of players belonging to this team
     */
    private final List<Player> players;

    /**
     * Constructs a new Team with the given name and initial win count.
     * Initializes an empty list of players.
     *
     * @param name The name of the team (e.g., "India")
     * @param wins The number of matches the team has already won
     */

    public Team(String name, int wins) {
        this.name = name;
        this.wins = wins;
        this.players = new ArrayList<>();
    }

    /**
     * Retrieves the name of the team.
     * @return The team name.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the number of matches this team has won.
     * @return The number of wins.
     */
    public int getWins() {
        return wins;
    }

    /**
     * Updates the number of wins for this team.
     * @param wins The new win count to set.
     */
    public void setWins(int wins) {
        this.wins = wins;
    }

    /**
     * Retrieves the list of all players currently on this team.
     * @return A list of {@link Player} objects
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Adds a player to this team if they are not already present.
     * Uses the player's {@code equals()} method for uniqueness check.
     * @param player The player to add to the team.
     */
    public void addPlayer(Player player) {
        // Prevent duplicate players (based on jersey + team)
        if (!players.contains(player)) players.add(player);
    }

    /**
     * Removes a player from this team if they exist in the roster.
     * @param player The player to remove.
     */
    public void removePlayer(Player player) {
        players.remove(player);
    }

    /**
     * Retrieves a player on this team by their name (case-insensitive).
     * @param playerName The name of the player to look up.
     * @return The matching {@link Player} object, or {@code null} if not found.
     */
    public Player getPlayerByName(String playerName) {
        return players.stream()
                .filter(p -> p.getName().equalsIgnoreCase(playerName))
                .findFirst()
                .orElse(null);
    }

    /**
     * Compares this team to another team alphabetically by team name.
     * Case-insensitive to ensure consistent sorting regardless of input format.
     * Used when sorting lists of teams.
     * @param other The team to compare to.
     * @return A negative number if this team comes before the other, 0 if equal, or a positive number if after.
     */
    @Override
    public int compareTo(Team other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    /**
     * Checks if this team is equal to another object.
     * Teams are considered equal if they have the same name.
     * @param obj The object to compare with.
     * @return true if both objects represent the same team, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Team team = (Team) obj;
        return name.equalsIgnoreCase(team.name);
    }
    /**
     * Generates a hash code for this team, consistent with {@link #equals(Object)}.
     * Uses the lowercase version of the team name for case-insensitive matching.
     * @return Hash code based on team name.
     */
    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }
    /**
     * Returns a simple string representation of the team,including its name and number of wins.
     * @return Formatted string, e.g., "India (Wins: 10)".
     */
    @Override
    public String toString() {
        return name + " (Wins: " + wins + ")";
    }
}
// Zohaib Functions End

/**
 * Manages all cricket-related data in the application, including teams and players.
 * Acts as the primary logic layer that connects user input (via UI) with data storage.
 * This class is responsible for:
 * - Adding, updating, and removing teams and players
 * - Retrieving team/player information
 * - Computing statistics like top performers and dream teams
 * - Saving and loading data via CSV
 *
 * @author Muhammad Ahmad
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca
 */
public class Data {
    /**
     * Internal list of all teams in the system
     */
    private final List<Team> teams = new ArrayList<>();

    /**
     * Adds a new team to the system if it does not already exist.
     * Team uniqueness is determined using {@code equals()}, based on name.
     *
     * @param name The name of the team to add.
     * @param wins The number of matches the team has won.
     * @return A message indicating whether the team was successfully added or already exists.
     *
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String addTeam(String name, int wins) {
        Team team = new Team(name, wins);

        // Add team only if it doesn’t already exist
        if (!teams.contains(team)) {
            teams.add(team);
            return "Team \"" + name + "\" added with " + wins + " wins.";
        } else {
            return "Team \"" + name + "\" already exists.";
        }
    }

    /**
     * Updates the number of matches won for a given team.
     * If the team does not exist, returns an appropriate status message.
     *
     * @param name    The name of the team to update.
     * @param newWins The new win count to assign to the team.
     * @return A message indicating whether the update was successful or if the team was not found.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String updateTeamWins(String name, int newWins) {
        Team team = getTeam(name);

        // Update win count if team exists, otherwise return error message
        if (team != null) {
            team.setWins(newWins);
            return "Updated wins for team \"" + name + "\" to " + newWins + ".";
        } else {
            return "Team \"" + name + "\" does not exist.";
        }
    }

    /**
     * Removes a team from the system based on its name.
     * If the team is not found, returns an appropriate status message.
     *
     * @param name The name of the team to remove.
     * @return A message indicating whether the team was successfully removed or not found.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String removeTeam(String name) {
        Team team = getTeam(name);

        // Remove team if it exists, otherwise return error message
        if (team != null) {
            teams.remove(team);
            return "Team \"" + name + "\" has been removed.";
        } else {
            return "Team \"" + name + "\" does not exist.";
        }
    }

    /**
     * Retrieves a team by name (case-insensitive).
     *
     * @param name The name of the team to look for.
     * @return The {@link Team} object if found, or {@code null} if not.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public Team getTeam(String name) {
        return teams.stream()
                .filter(t -> t.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /**
     * Adds a new player to a team based on their role and stats.
     * Dynamically creates a specific player subclass (Batsman, Bowler, etc.)
     * based on the provided role. If the player already exists (based on jersey and team),
     * they are not added again.
     *
     * @param name     The full name of the player.
     * @param teamName The name of the team the player belongs to.
     * @param role     The role of the player (as a {@link Role} enum).
     * @param jersey   Jersey number (unique within a team).
     * @param matches  Number of matches played.
     * @param runs     Runs scored (used by roles that bat).
     * @param wickets  Wickets taken (used by roles that bowl).
     * @param catches  Catches taken (used by all roles).
     * @return A message indicating whether the player was successfully added or why the operation failed.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String addPlayer(String name, String teamName, Role role, int jersey, int matches, int runs, int wickets, int catches) {
        // Attempt to get the team the player belongs to
        Team team = getTeam(teamName);
        if (team == null) {
            return "Team \"" + teamName + "\" does not exist.";
        }

        // Dynamically create the correct player object based on role
        Player newPlayer = switch (role) {
            case Batsman -> new Batsman(name, jersey, team, matches, runs, catches);
            case Bowler -> new Bowler(name, jersey, team, matches, wickets, catches);
            case AllRounder -> new AllRounder(name, jersey, team, matches, runs, wickets, catches);
            case Wicketkeeper -> new Wicketkeeper(name, jersey, team, matches, runs, wickets, catches); // Note: Wicketkeeper uses runs + catches, not wickets
        };

        // Check if player already exists in the team (by equals & hashCode)
        for (Player existing : team.getPlayers()) {
            if (existing.equals(newPlayer)) {
                return "Player with jersey number " + jersey + " already exists in team \"" + teamName + "\".";
            }
        }

        // Add the new player to the team
        team.addPlayer(newPlayer);
        return "Player \"" + name + "\" added to team \"" + teamName + "\".";
    }

    /**
     * Deletes a player from the specified team if they exist.
     * Uses player name to locate the player within the team.
     * If either the team or player is not found, returns an appropriate status message.
     *
     * @param playerName The name of the player to delete.
     * @param teamName   The name of the team the player belongs to.
     * @return A message indicating whether the deletion was successful or why it failed.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String deletePlayer(String playerName, String teamName) {
        Team team = getTeam(teamName);
        if (team != null) {
            Player player = team.getPlayerByName(playerName);

            // If player exists in team, remove them
            if (player != null) {
                team.removePlayer(player);
                return "Player \"" + playerName + "\" successfully removed from team \"" + teamName + "\".";
            } else {
                return "Player \"" + playerName + "\" does not exist in team \"" + teamName + "\".";
            }
        }
        return "Team \"" + teamName + "\" does not exist.";
    }

    /**
     * Updates multiple statistical fields for a given player in a given team.
     * Accepts a map of stat names to replace the current values (e.g., {"Runs": 50}).
     * If the player or team is not found, returns an appropriate status message.
     *
     * @param playerName The name of the player to update.
     * @param teamName   The team the player belongs to.
     * @param updates    A map of stat names and values to set (e.g., "Matches", "Runs", etc.).
     * @return A message indicating whether the update was successful or why it failed.
     *
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String updatePlayerStats(String playerName, String teamName, Map<String, Integer> updates) {
        Team team = getTeam(teamName);
        if (team != null) {
            Player player = team.getPlayerByName(playerName);

            if (player != null) {
                // Directly replace fields by matching stat names
                updates.forEach((stat, value) -> {
                    switch (stat) {
                        case "Matches" -> player.matches = value;
                        case "Runs" -> player.runs = value;
                        case "Wickets" -> player.wickets = value;
                        case "Catches" -> player.catches = value;
                    }
                });
                return "Player \"" + playerName + "\" in team \"" + teamName + "\" has been updated.";
            } else {
                return "Player \"" + playerName + "\" not found in team \"" + teamName + "\".";
            }
        }
        return "Team \"" + teamName + "\" does not exist.";
    }

    /**
     * Displays a single stat value for a specific player in a team.
     * Supported stat types include "Matches", "Runs", "Wickets", and "Catches".
     * If the player or team is not found, prints an error message.
     *
     * @param playerName The player's name.
     * @param teamName   The team the player is on.
     * @param statType   The type of stat to display.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String displayPlayerStat(String playerName, String teamName, String statType) {
        Team team = getTeam(teamName);

        // Check if team exists
        if (team == null) {
            return "Team \"" + teamName + "\" does not exist.";
        }

        Player player = team.getPlayerByName(playerName);

        // Check if player exists within the team
        if (player == null) {
            return "Player \"" + playerName + "\" does not exist in team \"" + teamName + "\".";
        }

        // Check if stat is valid
        int value = player.getStat(statType);
        if (value == -1) {
            return "Invalid stat type: " + statType;
        }

        // Return formatted stat message
        return playerName + " in " + teamName + " has " + value + " " + statType + ".";
    }

    /**
     * Retrieves a sorted list of all teams in the system.
     * Sorting is based on team name in alphabetical order (case-insensitive).
     *
     * @return A sorted list of {@link Team} objects.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public List<Team> getAllTeams() {
        // Use natural ordering defined in Team.compareTo()
        return teams.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Displays the top N players across all teams, sorted by a specific stat.
     * If no players are found, or if the stat is invalid, returns an appropriate message.
     * Supported stats include: "Runs", "Wickets", "Matches".
     * This method is used to generate GUI-friendly output, similar to other display methods.
     *
     * @param stat  The name of the stat to sort by (e.g., "Runs", "Wickets").
     * @param limit The maximum number of top players to return.
     * @return A formatted string showing the top players, or a message if no data is available.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String displayTopPlayers(String stat, int limit) {
        Set<String> validStats = Set.of("Runs", "Wickets", "Matches");

        // Validate input stat
        if (!validStats.contains(stat)) {
            return "Invalid stat type. Please use Runs, Wickets, or Matches.";
        }

        // Gather all players across all teams
        List<Player> topPlayers = teams.stream()
                .flatMap(team -> team.getPlayers().stream())
                .sorted(Comparator.comparingInt((Player p) -> p.getStat(stat)).reversed())
                .limit(limit)
                .collect(Collectors.toList());

        // Handle case where no players exist
        if (topPlayers.isEmpty()) {
            return "No players available to show Top " + limit + " by " + stat + ".";
        }

        // Format output string
        StringBuilder sb = new StringBuilder();
        sb.append("Top ").append(limit).append(" Players by ").append(stat).append(":\n\n");

        int i = 1;
        for (Player p : topPlayers) {
            sb.append(i++).append(". ").append(p).append("\n");
        }

        return sb.toString();
    }

    /**
     * Retrieves the top N players across all teams, ranked by a specific stat.
     * This method is used for internal logic (e.g., dream team) where raw player objects are needed.
     * It supports sorting by "Runs", "Wickets", or "Matches".
     * If the stat is invalid, it returns an empty list.
     *
     * @param stat  The name of the stat to rank players by (e.g., "Runs", "Wickets", "Matches").
     * @param limit The maximum number of top players to return.
     * @return A list of top-performing {@link Player} objects sorted in descending order of the given stat.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public List<Player> getTopPlayers(String stat, int limit) {
        // Set of allowed stat types to rank by
        Set<String> validStats = Set.of("Runs", "Wickets", "Matches");

        // Return empty list if an unsupported stat is provided
        if (!validStats.contains(stat)) {
            return new ArrayList<>();
        }

        // Stream all players across all teams, sort them in descending order based on the specified stat,
        // limit the number of results to 'limit', and collect them into a list
        return teams.stream()
                .flatMap(team -> team.getPlayers().stream()) // flatten all players across teams
                .sorted(Comparator.comparingInt((Player p) -> p.getStat(stat)).reversed()) // sort descending
                .limit(limit) // take top 'limit' players
                .collect(Collectors.toList()); // collect into a List<Player>
    }

    /**
     * Displays a "Dream Team" composed of the top 6 batsmen (by runs)
     * and top 5 bowlers (by wickets) from all available players.
     * If no players exist in the system, a message is shown instead.
     * Player rankings are based on performance data across all teams.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String displayDreamTeam() {
        // Check if any players exist at all
        if (teams.stream().flatMap(t -> t.getPlayers().stream()).count() == 0) {
            return "No players available to form a Dream Team!";
        }

        // Select top 6 batsmen by runs and top 5 bowlers by wickets
        List<Player> topBatsmen = getTopPlayers("Runs", 6);
        List<Player> topBowlers = getTopPlayers("Wickets", 5);

        StringBuilder sb = new StringBuilder();
        sb.append("🏏 Dream Team Selection 🏆\n\n");

        // Append batsmen
        sb.append("Top 6 Batsmen:\n");
        for (int i = 0; i < topBatsmen.size(); i++) {
            sb.append((i + 1)).append(". ").append(topBatsmen.get(i)).append("\n");
        }

        // Append bowlers
        sb.append("\nTop 5 Bowlers:\n");
        for (int i = 0; i < topBowlers.size(); i++) {
            sb.append((i + 1)).append(". ").append(topBowlers.get(i)).append("\n");
        }

        sb.append("\nDream Team Selection Completed!");
        return sb.toString();
    }

    /**
     * Displays the number of matches won for each team in the system.
     * Teams are shown in alphabetical order using {@code getAllTeams()}.
     * If no teams are available, a message is shown instead.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String displayTeamWins() {
        // Handle empty system state
        if (teams.isEmpty()) {
            return "No teams available!";
        }

        // Display each team and their win count
        StringBuilder sb = new StringBuilder();
        for (Team team : getAllTeams()) {
            sb.append(team.getName())
                    .append(" has won ")
                    .append(team.getWins())
                    .append(" matches.\n");
        }
        return sb.toString();
    }

    /**
     * Returns a formatted string displaying all teams and their associated players.
     * <ul>
     *     <li>Teams are displayed in alphabetical order.</li>
     *     <li>Players within each team are sorted first by team, then by jersey number.</li>
     *     <li>If no teams or players are present, a suitable message is returned.</li>
     * </ul>
     *
     * @return A formatted string showing all teams and their players, or a message indicating no data is available.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String displayTeamsAndPlayers() {
        // If no teams have been added, notify the user
        if (teams.isEmpty()) {
            return "No teams have been added yet.\n";
        }

        StringBuilder sb = new StringBuilder();

        // Loop through all teams in alphabetical order
        for (Team team : getAllTeams()) {
            sb.append("\n").append(team).append("\n");  // Uses Team.toString()

            // Get sorted list of players for this team
            List<Player> players = team.getPlayers()
                    .stream()
                    .sorted()
                    .collect(Collectors.toList());

            // Show message if no players exist
            if (players.isEmpty()) {
                sb.append("  No players in team.\n");
            } else {
                // Display each player
                for (Player player : players) {
                    sb.append("  - ").append(player).append("\n");
                }
            }
        }

        return sb.toString();
    }

    /**
     * Clears all stored team and player data from the system.
     * Typically used before loading new data from a file to prevent duplication.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void clearAll() {
        teams.clear();
    }

    /**
     * Saves all current team and player data to a CSV file.
     * <ul>
     *     <li>Only teams with at least one player are included in the file.</li>
     *     <li>Teams without players are skipped and listed in a warning message.</li>
     *     <li>The output file includes a header row and one row per player.</li>
     *     <li>If an error occurs while writing to the file, an appropriate error message is returned.</li>
     * </ul>
     * <p>CSV Format:<br>
     * {@code TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches}</p>
     *
     * @param filename The name (or path) of the file to write to (e.g., "data.csv").
     * @return A string message indicating success, warning for empty teams, or file I/O failure.
     *
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String saveToCSV(String filename) {
        // Filter out teams with players for saving
        List<Team> teamsWithPlayers = teams.stream()
                .filter(team -> !team.getPlayers().isEmpty())
                .collect(Collectors.toList());

        // Get names of empty teams to warn the user
        List<String> emptyTeamNames = teams.stream()
                .filter(team -> team.getPlayers().isEmpty())
                .map(Team::getName)
                .collect(Collectors.toList());

        StringBuilder result = new StringBuilder();

        // Warn about empty teams
        if (!emptyTeamNames.isEmpty()) {
            result.append("Warning: The following teams have no players and were not saved:\n");
            for (String teamName : emptyTeamNames) {
                result.append(" - ").append(teamName).append("\n");
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Write CSV header
            writer.println("TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches");

            // Write data rows for each player in each team
            for (Team team : teamsWithPlayers) {
                for (Player p : team.getPlayers()) {
                    writer.printf("%s,%d,%s,%s,%d,%d,%d,%d,%d\n",
                            team.getName(), team.getWins(),
                            p.getName(), p.getRole(), p.getJerseyNumber(),
                            p.getStat("Matches"), p.getStat("Runs"),
                            p.getStat("Wickets"), p.getStat("Catches"));
                }
            }

            result.append("Data successfully saved to ").append(filename).append(".");
        } catch (IOException e) {
            // Handle file write errors
            return "Error saving data: " + e.getMessage();
        }

        return result.toString();
    }

    /**
     * Loads team and player data from a CSV file and populates the system.
     * <ul>
     *     <li>All existing in-memory data is cleared before loading new content.</li>
     *     <li>Malformed lines and the header row are skipped automatically.</li>
     *     <li>Teams are created if they do not already exist before adding players.</li>
     *     <li>Player roles are parsed using {@link Role#valueOf(String)}.</li>
     *     <li>If any error occurs (e.g., file not found, invalid format), an error message is returned.</li>
     * </ul>
     * <p>Expected CSV Format:<br>
     * {@code TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches}</p>
     *
     * @param filename The name of the CSV file to load (e.g., "data.csv").
     * @return A message indicating whether the file was successfully loaded or an error occurred.
     * @author Muhammad Ahmad
     * @version 1.1
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public String loadFromCSV(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            clearAll(); // Clear existing data before importing new

            reader.readLine(); // Skip CSV header

            String line;
            while ((line = reader.readLine()) != null) {
                // Split line into parts; expect 9 fields
                String[] parts = line.split(",");
                if (parts.length != 9) continue; // Skip malformed line

                // Parse individual data fields
                String teamName = parts[0];
                int wins = Integer.parseInt(parts[1]);
                String playerName = parts[2];
                Role role = Role.valueOf(parts[3]);
                int jersey = Integer.parseInt(parts[4]);
                int matches = Integer.parseInt(parts[5]);
                int runs = Integer.parseInt(parts[6]);
                int wickets = Integer.parseInt(parts[7]);
                int catches = Integer.parseInt(parts[8]);

                // Ensure team exists before adding the player
                if (getTeam(teamName) == null) addTeam(teamName, wins);

                // Add player to their respective team
                addPlayer(playerName, teamName, role, jersey, matches, runs, wickets, catches);
            }

            return "Data successfully loaded from " + filename + ".";
        } catch (IOException | IllegalArgumentException e) {
            // Handle both file errors and enum parsing errors
            return "Error loading data: " + e.getMessage();
        }
    }
}