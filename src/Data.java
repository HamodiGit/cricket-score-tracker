//Muhammad Ahmad 30239993 TUT02, Zonaira Omar 30215560 TUT14, Muhammad Zohaib Talat 30257908, TUT02
//Date: 06-March-2025
import java.util.*;
/**
 * The Data class serves as the central storage and logic handler for the
 * Cricket Score Tracker program. It maintains team and player statistics,
 * processes updates, and retrieves data for output operations.
 * This class uses static methods and data structures (HashMaps & ArrayLists)
 * to ensure compliance with the procedural programming requirements.
 *
 * @author Muhammad Ahmad, Muhammad Zohaib Talat, Zonaira Omar
 * @version 1.0
 * @email ahmad.ahmad1@ucalgary.ca, muhammadzohaib.talat@ucalgary.ca, zonaira.omar@ucalgary.ca
 */
public class Data {
    // List of all team names in the Cricket Score Tracker system
    private static List<String> teams = new ArrayList<>();
    // Maps team names to their respective players
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    // Stores player statistics for each player in the system
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();
    // Maps player names to their respective roles (e.g., Batsman, Bowler, etc.)
    private static Map<String, String> playerRole = new HashMap<>();
    // Maps team names to the number of matches they have won
    private static Map<String, Integer> teamWins = new HashMap<>();
    // Constants
    private static final String STAT_JERSEY = "Jersey Number";
    private static final String STAT_MATCHES = "Matches Played";
    private static final String STAT_RUNS = "Runs Scored";
    private static final String STAT_WICKETS = "Wickets";
    private static final String STAT_CATCHES = "Catches";

    /*// Dataset for debugging
    static {
        initializeData(); // Initialize the pre-filled dataset for teams and players
    }
    *//**
     * Initializes a pre-filled dataset with teams and players for debugging purposes.
     * This method adds teams "India" and "Pakistan" and populates them with sample players.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     *//*
    private static void initializeData() {System.out.println("Making pre-filled dataset...");
        addTeam("India", 35);
        addTeam("Pakistan", 30);
        // India
        addPlayer("Virat Kohli", "India", "Batsman", 18, 254, 12000, 10, 5);
        addPlayer("Rohit Sharma", "India", "Batsman", 45, 230, 9800, 5, 4);
        addPlayer("Shubman Gill", "India", "Batsman", 77, 90, 2500, 1, 1);
        addPlayer("KL Rahul", "India", "Batsman", 1, 150, 5000, 3, 2);
        addPlayer("Hardik Pandya", "India", "All-Rounder", 33, 130, 3000, 50, 8);
        addPlayer("Jasprit Bumrah", "India", "Bowler", 93, 120, 500, 170, 12);
        addPlayer("Mohammed Shami", "India", "Bowler", 11, 110, 400, 160, 9);
        addPlayer("Ravindra Jadeja", "India", "All-Rounder", 8, 140, 3500, 90, 15);
        addPlayer("Kuldeep Yadav", "India", "Bowler", 23, 100, 300, 140, 6);
        addPlayer("Ishan Kishan", "India", "Wicketkeeper", 21, 60, 1000, 0, 10);
        addPlayer("Shreyas Iyer", "India", "Batsman", 41, 110, 4000, 2, 1);
        // Pakistan
        addPlayer("Babar Azam", "Pakistan", "Batsman", 56, 230, 10500, 8, 6);
        addPlayer("Fakhar Zaman", "Pakistan", "Batsman", 39, 150, 7000, 6, 3);
        addPlayer("Mohammad Rizwan", "Pakistan", "Wicketkeeper", 16, 180, 8200, 0, 12);
        addPlayer("Imam-ul-Haq", "Pakistan", "Batsman", 3, 120, 4200, 2, 2);
        addPlayer("Shadab Khan", "Pakistan", "All-Rounder", 29, 125, 2800, 85, 9);
        addPlayer("Shaheen Afridi", "Pakistan", "Bowler", 10, 110, 350, 180, 14);
        addPlayer("Hasan Ali", "Pakistan", "Bowler", 32, 95, 290, 150, 7);
        addPlayer("Haris Rauf", "Pakistan", "Bowler", 97, 85, 200, 130, 8);
        addPlayer("Naseem Shah", "Pakistan", "Bowler", 71, 60, 120, 100, 5);
        addPlayer("Shoaib Malik", "Pakistan", "All-Rounder", 7, 200, 6500, 70, 13);
        addPlayer("Sarfaraz Ahmed", "Pakistan", "Wicketkeeper", 54, 170, 7500, 0, 11);
        System.out.println("Pre-filled dataset loaded successfully!");
    }*/

    /**
     * Formats the player key by combining the player's name and team name
     * with a separator ("|") to create a unique identifier for each player.
     * This method ensures that each player can be uniquely identified by
     * their name and team combination.
     *
     * @param playerName The name of the player.
     * @param teamName The name of the team the player belongs to.
     * @return A formatted string representing the player key in the format "playerName|teamName".
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    private static String formatPlayerKey(String playerName, String teamName) {
        return playerName + "|" + teamName; // Return formatted player key
    }

    /**
     * Adds a new team to the system.
     * If the team already exists, it will print an error message.
     * The team is added to the list of teams, and a new entry is created for the team
     * in both the teamPlayers map (to store players) and teamWins map (to store the number of wins).
     *
     * @param teamName The name of the team to be added.
     * @param matchesWon The number of matches won by the team, to be stored in the teamWins map.
     * @author Muhammad Zohaib Talat
     * @version 1.0
     * @email muhammadzohaib.talat@ucalgary.ca
     */
    public static void addTeam(String teamName, int matchesWon) {
        // Check if the team already exists in the list
        if (teams.contains(teamName)) {
            System.out.println("Team already exists!"); // Error message if team already exists
            return; // Exit the method if the team is already present
        }

        // Add the team to the teams list and create a new empty list for players
        teams.add(teamName);
        teamPlayers.put(teamName, new ArrayList<>()); // Initialize an empty list of players for the team
        teamWins.put(teamName, matchesWon); // Store the number of matches won for the team
        System.out.println("Team '" + teamName + "' added successfully with " + matchesWon + " wins!");
    }

    /**
     * Updates the number of matches won for a given team.
     * If the team doesn't exist in the system, it prints an error message.
     * Otherwise, it updates the matches won for the specified team.
     *
     * @param teamName The name of the team whose matches won count is being updated.
     * @param newWins The new number of matches won by the team.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void updateTeamWins(String teamName, int newWins) {
        // Check if the team exists in the teamWins map
        if (!teamWins.containsKey(teamName)) {
            System.out.println("Team does not exist!"); // Error message if doesn't exist
            return; // Exit the method if the team is not found
        }

        // Update the team's matches won count in the teamWins map
        teamWins.put(teamName, newWins);
        System.out.println("Updated " + teamName + "'s match wins to: " + newWins); // Success message
    }

    /**
     * Removes a team and its associated players from the system.
     *
     * @param teamName The name of the team to be removed.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void removeTeam(String teamName) {
        // Check if the team exists in the system
        if (!teamPlayers.containsKey(teamName)) {
            System.out.println("Team " + teamName + " does not exist!");
            return; // Exit the method if the team doesn't exist
        }

        // Get the list of players associated with the team
        List<String> players = teamPlayers.get(teamName);

        // Iterate through each player to remove their data
        for (String player : players) {
            // Remove player statistics and their role from the data maps
            playerStats.remove(player); // Remove player data from playerStats
            playerRole.remove(player);  // Remove player role from playerRole map
        }

        // Remove the team from teamPlayers, teams list, and teamWins
        teamPlayers.remove(teamName); // Remove the team from teamPlayers
        teams.remove(teamName);       // Remove the team from the main teams list
        teamWins.remove(teamName);    // Remove the team from teamWins

        // Inform the user that the team and players have been removed
        System.out.println("Team '" + teamName + "' and all associated players have been removed successfully!");
    }

    /**
     * Adds a new player to a specific team and records their statistics.
     * The method ensures that the team exists and that the player doesn't already exist in the team.
     * The player’s stats (e.g., runs, wickets, catches) are stored in the playerStats map.
     *
     * @param playerName The name of the player to be added.
     * @param teamName The name of the team to which the player is being added.
     * @param role The role of the player (e.g., Batsman, Bowler, All-Rounder).
     * @param jersey The jersey number of the player.
     * @param matches The number of matches played by the player.
     * @param runs The number of runs scored by the player (for Batsmen/All-Rounders).
     * @param wickets The number of wickets taken by the player (for Bowlers/All-Rounders).
     * @param catches The number of catches taken by the player (for all players).
     * @author Muhammad Ahmad, Muhammad Zohaib Talat
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca, muhammadzohaib.talat@ucalgary.ca
     */
    public static void addPlayer(String playerName, String teamName, String role, int jersey, int matches, int runs, int wickets, int catches) {
        // Check if the team exists before adding the player
        if (!teams.contains(teamName)) {
            System.out.println("Team does not exist. Please add the team first."); // Error message if team doesn't exist
            return; // Exit the method if the team is not found
        }

        // Generate a unique player key by combining the player's name and team name
        String playerKey = formatPlayerKey(playerName, teamName);

        // Check if the player already exists in the team
        if (playerStats.containsKey(playerKey)) {
            System.out.println("Player already exists in team " + teamName + "!"); // Error message if player already exists
            return; // Exit the method if the player is already present
        }

        // Add the player's role and stats to the system
        playerRole.put(playerKey, role); // Store player's role
        teamPlayers.get(teamName).add(playerKey); // Add player to the team's player list
        playerStats.put(playerKey, new HashMap<>()); // Initialize a new stats map for the player
        playerStats.get(playerKey).put(STAT_JERSEY, jersey); // Store the player's jersey number
        playerStats.get(playerKey).put(STAT_MATCHES, matches); // Store the number of matches played
        playerStats.get(playerKey).put(STAT_RUNS, runs); // Store the player's runs scored
        playerStats.get(playerKey).put(STAT_WICKETS, wickets); // Store the player's wickets taken
        playerStats.get(playerKey).put(STAT_CATCHES, catches); // Store the number of catches taken

        System.out.println("Player '" + playerName + "' added to team '" + teamName + "' successfully!"); // Success message
    }

    /**
     * Displays the statistics of a specific player in a given team.
     * The method retrieves the player's statistics (e.g., runs scored, wickets, etc.)
     * based on the type of stat specified (e.g., "Runs Scored", "Wickets").
     * If the player doesn't exist in the specified team, an error message is displayed.
     *
     * @param playerName The name of the player whose statistics are to be displayed.
     * @param teamName The name of the team the player belongs to.
     * @param type The type of statistic to display (e.g., "Runs Scored", "Wickets").
     * @author Muhammad Zohaib Talat
     * @version 1.0
     * @email muhammadzohaib.talat@ucalgary.ca
     */
    public static void displayPlayerStat(String playerName, String teamName, String type) {
        // Create a unique key to identify the player using their name and team
        String playerKey = formatPlayerKey(playerName, teamName);

        // Check if the player exists in the system
        if (!playerStats.containsKey(playerKey)) {
            System.out.println("Player " + playerName + " does not exist in " + teamName + "!"); // Error message if player is not found
            return; // Exit the method if the player doesn't exist
        }

        // Retrieve the value for the specified statistic type
        int statValue = playerStats.get(playerKey).get(type);

        // Display the player's statistic for the given type
        System.out.println("Player " + playerName + " in " + teamName + " has " + statValue + " " + type + ".");
    }

    /**
         * Updates the statistics of a specific player based on their role.
         * The method prompts the user to enter new values for updatable statistics
         * such as runs scored, wickets taken, matches played, and catches.
         * Only the stats relevant to the player's role (e.g., batsman, bowler, all-rounder)
         * will be available for updating.
         *
         * @param scanner A Scanner object to handle user input.
         * @author Muhammad Zohaib Talat
         * @version 1.0
         * @email muhammadzohaib.talat@ucalgary.ca
         */
    public static void updatePlayerStats(Scanner scanner) {
        System.out.print("Enter Player Name: ");
        String playerName = scanner.nextLine(); // Get player name from user input
        System.out.print("Enter Team Name: ");
        String teamName = scanner.nextLine(); // Get team name from user input

        // Create a unique player key using name and team
        String playerKey = formatPlayerKey(playerName, teamName);

        // Check if the player exists in the system
        if (!playerStats.containsKey(playerKey)) {
            System.out.println("Player not found in " + teamName + "!"); // Error message if player not found
            return; // Exit the method if player is not found
        }

        // Get the player's role
        String role = playerRole.get(playerKey);
        System.out.println(playerName + " has the role: " + role); // Display the player's role

        // List of statistics that can be updated based on the player's role
        List<String> updatableStats = new ArrayList<>();

        // Add relevant stats based on the player's role
        if (role.equals("Batsman") || role.equals("All-Rounder")) {
            updatableStats.add(STAT_RUNS); // Add runs scored for batsmen and all-rounders
        }
        if (role.equals("Bowler") || role.equals("All-Rounder")) {
            updatableStats.add(STAT_WICKETS); // Add wickets for bowlers and all-rounders
        }
        updatableStats.add(STAT_MATCHES); // Matches played is available for all players
        updatableStats.add(STAT_CATCHES); // Catches are available for all players

        // Iterate over the list of updatable stats and ask for new values
        for (String stat : updatableStats) {
            System.out.println("Enter value to add for " + stat + " (Current: " + playerStats.get(playerKey).get(stat) + "):");

            try {
                int valueToAdd = scanner.nextInt(); // Get the value to add
                scanner.nextLine();

                // Validate input to ensure it's not negative
                if (valueToAdd < 0) {
                    System.out.println("Invalid input! Value must be positive.");
                    return; // Exit the method if the value is negative
                }

                // Update the player's stat with the new value
                playerStats.get(playerKey).put(stat, playerStats.get(playerKey).get(stat) + valueToAdd);
                System.out.println(stat + " updated to: " + playerStats.get(playerKey).get(stat)); // Show updated stat
            } catch (InputMismatchException e) {
                // Handle invalid input (non-integer)
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear the scanner buffer
                return; // Exit the method if input is invalid
            }
        }

        System.out.println("Player stats updated successfully!"); // Final success message
    }

    /**
     * Deletes a player from the specified team and removes their associated data from the system.
     *
     * @param playerName The name of the player to be removed.
     * @param teamName The name of the team from which the player will be removed.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void deletePlayer(String playerName, String teamName) {
        // Generate the player key by combining player name and team name
        String playerKey = formatPlayerKey(playerName, teamName);

        // Check if the player exists in the playerStats map
        if (!playerStats.containsKey(playerKey)) {
            System.out.println("Player " + playerName + " does not exist in " + teamName + "!");
            return; // Exit if the player is not found
        }

        // Remove player from the list of players in the given team
        teamPlayers.get(teamName).remove(playerKey);

        playerStats.remove(playerKey);  // Remove player data from playerStats
        playerRole.remove(playerKey);   // Remove player role from playerRole

        // Inform the user that the player has been deleted successfully
        System.out.println("Player '" + playerName + "' from team '" + teamName + "' has been deleted successfully!");
    }


    /**
     * Displays the top 3 players based on a specified statistic.
     * The method retrieves players' statistics from the system and sorts them based on the specified stat type.
     * It then prints the top 3 players for that stat type.
     *
     * @param statType The statistic type to rank players by (e.g., "Runs Scored" or "Wickets").
     * @throws IllegalArgumentException If the statType is invalid (neither "Runs Scored" nor "Wickets").
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void displayTopPlayers(String statType) {
        // Validate the stat type to ensure it's either "Runs Scored" or "Wickets"
        if (!statType.equals(STAT_RUNS) && !statType.equals(STAT_WICKETS)) {
            System.out.println("Invalid stat type."); // Display error message if the stat type is invalid
            return; // Exit the method if the stat type is invalid
        }

        // List to store player names and their corresponding stat values
        List<Map.Entry<String, Integer>> playerList = new ArrayList<>();

        // Iterate over all players and add them to the playerList based on the stat type
        for (String player : playerStats.keySet()) {
            String role = playerRole.get(player);

            // Add players stats for "Runs Scored" based on their role
            if (statType.equals(STAT_RUNS) && (role.equals("Batsman") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }

            // Add players stats for "Wickets" based on their role
            if (statType.equals(STAT_WICKETS) && (role.equals("Bowler") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }
        }

        // Sort the players by their stat values in descending order
        playerList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Display the top 3 players (or fewer if there are not enough players)
        for (int i = 0; i < Math.min(3, playerList.size()); i++) {
            String playerName = playerList.get(i).getKey();
            int statValue = playerList.get(i).getValue();
            System.out.println((i + 1) + ". " + playerName + " - " + statValue + " " + statType); // Output player ranking and stat
        }
    }

    /**
     * Displays all the teams and their players, including player statistics.
     * The teams are listed in alphabetical order, and for each team, its players and their statistics are shown.
     * If no teams or players are added, an appropriate message is displayed.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static void displayTeams() {
        Collections.sort(teams); // Sort teams in alphabetical order

        // Check if there are any teams to display
        if (teamPlayers.isEmpty()) {
            System.out.println("No teams have been added yet."); // Inform the user if no teams are present
            return; // Exit if no teams exist
        }

        // Display total teams and players in each team
        System.out.println("\nTotal Teams & Players:");
        for (String team : teams) {
            // Retrieve and display the number of matches won by the team
            int wins = teamWins.getOrDefault(team, 0);
            System.out.println(team + ": (Has won " + wins + " matches)");

            // Retrieve and display players for each team
            List<String> players = teamPlayers.get(team);
            Collections.sort(players); // Sort players alphabetically by name

            // Check if the team has any players
            if (players == null || players.isEmpty()) {
                System.out.println("  No players added yet."); // Message if no players are present in the team
            } else {
                // For each player in the team, display their statistics
                for (String player : players) {
                    Map<String, Integer> stats = playerStats.get(player); // Retrieve player's statistics
                    System.out.println("  - " + player.split("\\|")[0] + " (" + playerRole.get(player) + ") " +
                            "[Jersey: " + stats.get(STAT_JERSEY) + ", Matches: " + stats.get(STAT_MATCHES) + ", Runs: " + stats.get(STAT_RUNS) + ", " +
                            "Wickets: " + stats.get(STAT_WICKETS) + ", Catches: " + stats.get(STAT_CATCHES) + "]"); // Output player details and stats
                }
            }
        }
    }

    /**
     * Displays the Dream Team consisting of the top 6 batsmen and top 5 bowlers.
     * The top batsmen are selected based on the highest number of runs scored,
     * while the top bowlers are selected based on the highest number of wickets taken.
     * All-rounders are considered for both categories.
     * The Dream Team is displayed with player names and their respective stats.
     * @author Muhammad Ahmad
     * @version 1.0
     * @email ahmad.ahmad1@ucalgary.ca
     */
    public static void displayDreamTeam() {
        System.out.println("\nDream Team Selection:");

        // Lists to hold top batsmen and top bowlers
        List<Map.Entry<String, Integer>> topBatsmen = new ArrayList<>();
        List<Map.Entry<String, Integer>> topBowlers = new ArrayList<>();

        // Extract top batsmen and bowlers based on player roles
        for (String player : playerStats.keySet()) {
            String role = playerRole.get(player);

            // Add players to top batsmen list if they are Batsmen or All-Rounders
            if (role.equals("Batsman") || role.equals("All-Rounder")) {
                topBatsmen.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(STAT_RUNS)));
            }

            // Add players to top bowlers list if they are Bowlers or All-Rounders
            if (role.equals("Bowler") || role.equals("All-Rounder")) {
                topBowlers.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(STAT_WICKETS)));
            }
        }

        // If no players exist, print an error message and return
        if (topBatsmen.isEmpty() && topBowlers.isEmpty()) {
            System.out.println("No players available to form a Dream Team!");
            return;
        }

        // Sort batsmen by runs scored in descending order
        topBatsmen.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Sort bowlers by wickets taken in descending order
        topBowlers.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Display the top 6 batsmen
        System.out.println("\nTop 6 Batsmen:");
        for (int i = 0; i < Math.min(6, topBatsmen.size()); i++) {
            System.out.println((i + 1) + ". " + topBatsmen.get(i).getKey() + " - " + topBatsmen.get(i).getValue() + " Runs");
        }

        // Display the top 5 bowlers
        System.out.println("\nTop 5 Bowlers:");
        for (int i = 0; i < Math.min(5, topBowlers.size()); i++) {
            System.out.println((i + 1) + ". " + topBowlers.get(i).getKey() + " - " + topBowlers.get(i).getValue() + " Wickets");
        }

        System.out.println("\nDream Team Selection Completed!");
    }

    /**
     * Displays the total number of matches won by each team.
     * The method retrieves the number of wins from the teamWins map and displays it for each team.
     * If a team has no recorded wins, it will show 0 wins.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static void displayTeamWins() {
        // Check if there are no teams
        if (teams.isEmpty()) {
            System.out.println("No teams available!");
            return;
        }

        System.out.println("\nTotal Matches Won by Each Team:");

        // Iterate through all teams and display their win count
        for (String team : teams) {
            int wins = teamWins.getOrDefault(team, 0); // Get the wins or 0 if no record is found
            System.out.println("- " + team + " has won " + wins + " matches."); // Display the team's win count
        }
    }
    //The below methods are used in JUnit testing to access private fields.
    //These fields must remain private as per the assignment rubric, so we made these getters for controlled access in tests.

    /**
     * Clears all stored data. Used in testing to reset state before each test case.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static void clearAll() {
        teamWins.clear();
        teamPlayers.clear();
        teams.clear();
        playerStats.clear();
        playerRole.clear();
    }

    /**
     * Retrieves a copy of the list of teams.
     * Used in testing to verify team existence and structure.
     *
     * @return A list containing all teams.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static List<String> getTeams() {
        return new ArrayList<>(teams);
    }

    /**
     * Formats a player's key using the private `formatPlayerKey` method.
     * Required for testing as `formatPlayerKey` is private.
     *
     * @param playerName The name of the player.
     * @param teamName The team the player belongs to.
     * @return The formatted player key.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getFormattedPlayerKey(String playerName, String teamName) {
        return formatPlayerKey(playerName, teamName);
    }

    /**
     * Retrieves a copy of the map containing team win records.
     * Ensures encapsulation by returning a new map.
     * Used in testing to verify correct tracking of team wins.
     *
     * @return A map of team names to their respective win counts.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static Map<String, Integer> getTeamWins() {
        return new HashMap<>(teamWins);
    }

    /**
     * Retrieves a deep copy of the team-players mapping.
     * This prevents external modification of the original structure.
     * Used in testing to validate team and player associations.
     *
     * @return A map where each key is a team name and the value is a list of players.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static Map<String, List<String>> getTeamPlayers() {
        Map<String, List<String>> copy = new HashMap<>();

        // Create a deep copy to prevent external modification
        for (Map.Entry<String, List<String>> entry : teamPlayers.entrySet()) {
            copy.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }

        return copy;
    }

    /**
     * Retrieves a deep copy of player statistics.
     * This prevents direct modification of the original data.
     * Used in testing to ensure player stats are updated and retrieved correctly.
     *
     * @return A map where each key is a player and the value is a map of their statistics.
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static Map<String, Map<String, Integer>> getPlayerStats() {
        Map<String, Map<String, Integer>> copy = new HashMap<>();

        for (Map.Entry<String, Map<String, Integer>> entry : playerStats.entrySet()) {
            copy.put(entry.getKey(), new HashMap<>(entry.getValue())); // Deep copy
        }

        return copy;
    }

    //The following getter methods are required for testing to access private statistic keys (`STAT_...` constants)

    /**
     * Retrieves the jersey number stat key.
     * Used in testing to ensure correct stat retrieval.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getStatJersey() {
        return STAT_JERSEY;
    }

    /**
     * Retrieves the matches played stat key.
     * Used in testing for stat validation.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getStatMatches() {
        return STAT_MATCHES;
    }

    /**
     * Retrieves the runs scored stat key.
     * Used in testing for stat validation.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getStatRuns() {
        return STAT_RUNS;
    }

    /**
     * Retrieves the wickets taken stat key.
     * Used in testing for stat validation.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getStatWickets() {
        return STAT_WICKETS;
    }

    /**
     * Retrieves the catches taken stat key.
     * Used in testing for stat validation.
     *
     * @author Zonaira Omar
     * @version 1.0
     * @email zonaira.omar@ucalgary.ca
     */
    public static String getStatCatches() {
        return STAT_CATCHES;
    }
}
