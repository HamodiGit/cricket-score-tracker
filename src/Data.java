//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908 TUT02
//Date: 28-March-2025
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
    public Wicketkeeper(String name, int jersey, Team team, int matches, int runs, int catches) {
        super(name, jersey, Role.Wicketkeeper, team, matches, runs, 0, catches);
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
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void addTeam(String name, int wins) {
        Team team = new Team(name, wins);

        // Add team only if it doesn’t already exist
        if (!teams.contains(team)) {
            teams.add(team);
        }
    }

    /**
     * Updates the number of matches won for a given team.
     * If the team does not exist, prints an error message.
     *
     * @param name    The name of the team to update.
     * @param newWins The new win count to assign to the team.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void updateTeamWins(String name, int newWins) {
        Team team = getTeam(name);

        // Update win count if team exists, otherwise show error
        if (team != null) {
            team.setWins(newWins);
        } else {
            System.out.println("Team does not exist!");
        }
    }

    /**
     * Removes a team from the system based on its name.
     * If the team is not found, prints an error message.
     *
     * @param name The name of the team to remove.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void removeTeam(String name) {
        Team team = getTeam(name);

        // Remove team if it exists, otherwise show error
        if (team != null) {
            teams.remove(team);
        } else {
            System.out.println("Team " + name + " does not exist!");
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
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void addPlayer(String name, String teamName, Role role, int jersey, int matches, int runs, int wickets, int catches) {
        // Attempt to get the team the player belongs to
        Team team = getTeam(teamName);
        if (team == null) return;

        // Dynamically create the correct player object based on role
        Player newPlayer = switch (role) {
            case Batsman -> new Batsman(name, jersey, team, matches, runs, catches);
            case Bowler -> new Bowler(name, jersey, team, matches, wickets, catches);
            case AllRounder -> new AllRounder(name, jersey, team, matches, runs, wickets, catches);
            case Wicketkeeper -> new Wicketkeeper(name, jersey, team, matches, runs, catches);
        };

        // Check if player already exists in the team (by equals & hashCode)
        for (Player existing : team.getPlayers()) {
            if (existing.equals(newPlayer)) {
                System.out.println("Player already exists in team " + teamName + "!");
                return;
            }
        }

        // Add the new player to the team
        team.addPlayer(newPlayer);
    }

    /**
     * Deletes a player from the specified team if they exist.
     * Uses player name to locate the player within the team.
     * If either the team or player is not found, prints an error message.
     *
     * @param playerName The name of the player to delete.
     * @param teamName   The name of the team the player belongs to.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void deletePlayer(String playerName, String teamName) {
        Team team = getTeam(teamName);
        if (team != null) {
            Player player = team.getPlayerByName(playerName);

            // If player exists in team, remove them
            if (player != null) {
                team.removePlayer(player);
            } else {
                System.out.println("Player " + playerName + " does not exist in " + teamName + "!");
            }
        }
    }

    /**
     * Updates multiple statistical fields for a given player in a given team.
     * Accepts a map of stat names to increment values (e.g., {"Runs": 50}).
     * If the player or team is not found, prints an error message.
     *
     * @param playerName The name of the player to update.
     * @param teamName   The team the player belongs to.
     * @param updates    A map of stat names and values to add (e.g., "Matches", "Runs", etc.).
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void updatePlayerStats(String playerName, String teamName, Map<String, Integer> updates) {
        Team team = getTeam(teamName);
        if (team != null) {
            Player player = team.getPlayerByName(playerName);

            // If player exists, apply all stat updates
            if (player != null) {
                updates.forEach(player::updateStat);
            } else {
                System.out.println("Player not found in " + teamName + "!");
            }
        }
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
    public void displayPlayerStat(String playerName, String teamName, String statType) {
        Team team = getTeam(teamName);
        if (team != null) {
            Player player = team.getPlayerByName(playerName);

            // Retrieve and print the requested stat if player exists
            if (player != null) {
                int value = player.getStat(statType);
                System.out.println(playerName + " in " + teamName + " has " + value + " " + statType);
            } else {
                System.out.println("Player " + playerName + " does not exist in " + teamName + "!");
            }
        }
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
     * Retrieves the top N players across all teams, sorted by a specific stat.
     * Supported stats include: "Runs", "Wickets", "Matches".
     * If the stat is invalid, an empty list is returned with an error message.
     *
     * @param stat  The name of the stat to sort by (e.g., "Runs").
     * @param limit The maximum number of top players to return.
     * @return A list of {@link Player} objects sorted by the specified stat in descending order.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public List<Player> getTopPlayers(String stat, int limit) {
        // Define which stats are valid for ranking
        Set<String> validStats = Set.of("Runs", "Wickets", "Matches");

        // If invalid stat, return empty list and notify user
        if (!validStats.contains(stat)) {
            System.out.println("Invalid stat type.");
            return new ArrayList<>();
        }

        // Stream all players from all teams and sort by requested stat (descending)
        return teams.stream()
                .flatMap(team -> team.getPlayers().stream())
                .sorted(Comparator.comparingInt((Player p) -> p.getStat(stat)).reversed())
                .limit(limit)
                .collect(Collectors.toList());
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
    public void displayDreamTeam() {
        // Check if any players exist at all
        if (teams.stream().flatMap(t -> t.getPlayers().stream()).count() == 0) {
            System.out.println("No players available to form a Dream Team!");
            return;
        }

        // Select top 6 batsmen by runs and top 5 bowlers by wickets
        List<Player> topBatsmen = getTopPlayers("Runs", 6);
        List<Player> topBowlers = getTopPlayers("Wickets", 5);

        // Output selected batsmen
        System.out.println("\nTop 6 Batsmen:");
        for (int i = 0; i < topBatsmen.size(); i++) {
            System.out.println((i + 1) + ". " + topBatsmen.get(i));
        }

        // Output selected bowlers
        System.out.println("\nTop 5 Bowlers:");
        for (int i = 0; i < topBowlers.size(); i++) {
            System.out.println((i + 1) + ". " + topBowlers.get(i));
        }

        System.out.println("Dream Team Selection Completed!");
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
    public void displayTeamWins() {
        // Handle empty system state
        if (teams.isEmpty()) {
            System.out.println("No teams available!");
            return;
        }

        // Display each team and their win count
        for (Team team : getAllTeams()) {
            System.out.println(team.getName() + " has won " + team.getWins() + " matches.");
        }
    }

    /**
     * Displays all teams and their associated players.
     * - Teams are displayed in alphabetical order.
     * - Players within each team are also sorted (by team, then jersey).
     * - If no teams or players exist, appropriate messages are shown.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void displayTeamsAndPlayers() {
        // If no teams have been added, notify the user
        if (teams.isEmpty()) {
            System.out.println("No teams have been added yet.");
            return;
        }

        // Loop through all teams in alphabetical order
        for (Team team : getAllTeams()) {
            System.out.println("\n" + team);  // Uses Team.toString()

            // Get sorted list of players for this team
            List<Player> players = team.getPlayers()
                    .stream()
                    .sorted()
                    .collect(Collectors.toList());

            // Show message if no players exist
            if (players.isEmpty()) {
                System.out.println("  No players in team.");
            } else {
                // Display each player
                for (Player player : players) {
                    System.out.println("  - " + player);
                }
            }
        }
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
     * Saves the current data (teams and players) to a CSV file.
     * - Teams without any players are not saved and trigger a user confirmation prompt.
     * - The CSV file includes headers and contains one row per player.
     * - If an error occurs during writing, a message is printed.
     * CSV Format:
     * {@code TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches}
     *
     * @param filename The name of the file to write to (e.g., "data.csv").
     * @param scanner  A Scanner object to handle user input for confirmation.
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void saveToCSV(String filename, Scanner scanner) {
        // Filter out teams with players for saving
        List<Team> teamsWithPlayers = teams.stream()
                .filter(team -> !team.getPlayers().isEmpty())
                .collect(Collectors.toList());

        // Get names of empty teams to warn the user
        List<String> emptyTeamNames = teams.stream()
                .filter(team -> team.getPlayers().isEmpty())
                .map(Team::getName)
                .collect(Collectors.toList());

        // Warn user about teams with no players
        if (!emptyTeamNames.isEmpty()) {
            System.out.println("Warning: The following teams have no players and will not be saved:");
            for (String teamName : emptyTeamNames) {
                System.out.println(" - " + teamName);
            }

            // Prompt for confirmation before proceeding
            System.out.print("Do you still want to save the file? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!confirm.equals("yes")) {
                System.out.println("Save cancelled.");
                return;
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

            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            // Handle file write errors
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    /**
     * Loads team and player data from a CSV file and populates the system.
     * - Existing data is cleared before loading.
     * - Skips malformed lines and ignores the header row.
     * - If a team is not yet created, it is added before adding the player.
     * - Supports loading roles using {@link Role#valueOf(String)}.
     * - Prints an error message if the file cannot be read or contains invalid input.
     * CSV Format (with header):
     * {@code TeamName,MatchesWon,PlayerName,Role,Jersey,Matches,Runs,Wickets,Catches}
     *
     * @param filename The name of the CSV file to load (e.g., "data.csv").
     *
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public void loadFromCSV(String filename) {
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

            System.out.println("Data loaded from " + filename);

        } catch (IOException | IllegalArgumentException e) {
            // Handle both file errors and enum parsing errors
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}