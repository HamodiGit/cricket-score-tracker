import java.util.*;

public class Data {
    private static List<String> teams = new ArrayList<>();
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();
    private static Map<String, String> playerRole = new HashMap<>();
    private static Map<String, Integer> teamWins = new HashMap<>();

    //Dataset for debugging
    static {
        initializeData();
    }
    private static void initializeData() {        System.out.println("Making pre-filled dataset...");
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
    }

    // Helper function to format the player key
    private static String formatPlayerKey(String playerName, String teamName) {
        return playerName + "|" + teamName;
    }

    // Add a new team
    public static void addTeam(String teamName, int matchesWon) {
        if (teams.contains(teamName)) {
            System.out.println("Team already exists!");
            return;
        }
        teams.add(teamName);
        teamPlayers.put(teamName, new ArrayList<>());
        teamWins.put(teamName, matchesWon); // Store matches won
        System.out.println("Team '" + teamName + "' added successfully with " + matchesWon + " wins!");
    }
    // Update matches won for a team
    public static void updateTeamWins(String teamName, int newWins) {
        if (!teamWins.containsKey(teamName)) {
            System.out.println("Team does not exist!");
            return;
        }
        teamWins.put(teamName, newWins);
        System.out.println("Updated " + teamName + "'s match wins to: " + newWins);
    }
    // Add a new player
    public static void addPlayer(String playerName, String teamName, String role, int jersey, int matches, int runs, int wickets, int catches) {
        if (!teams.contains(teamName)) {
            System.out.println("Team does not exist. Please add the team first.");
            return;
        }

        String playerKey = formatPlayerKey(playerName, teamName);

        if (playerStats.containsKey(playerKey)) {
            System.out.println("Player already exists in team " + teamName + "!");
            return;
        }

        playerRole.put(playerKey, role);
        teamPlayers.get(teamName).add(playerKey);
        playerStats.put(playerKey, new HashMap<>());
        playerStats.get(playerKey).put("Jersey Number", jersey);
        playerStats.get(playerKey).put("Matches Played", matches);
        playerStats.get(playerKey).put("Runs Scored", runs);
        playerStats.get(playerKey).put("Wickets", wickets);
        playerStats.get(playerKey).put("Catches", catches);

        System.out.println("Player '" + playerName + "' added to team '" + teamName + "' successfully!");
    }

    // Display player statistics
    public static void displayPlayerStat(String playerName, String teamName, String type) {
        String playerKey = formatPlayerKey(playerName, teamName);
        if (!playerStats.containsKey(playerKey)) {
            System.out.println("Player " + playerName + " does not exist in " + teamName + "!");
            return;
        }
        int statValue = playerStats.get(playerKey).get(type);
        System.out.println("Player " + playerName + " in " + teamName + " has " + statValue + " " + type + ".");
    }
    // Update player statistics
    public static void updatePlayerStats(Scanner scanner) {
        System.out.print("Enter Player Name: ");
        String playerName = scanner.nextLine();
        System.out.print("Enter Team Name: ");
        String teamName = scanner.nextLine();

        String playerKey = formatPlayerKey(playerName, teamName);

        if (!playerStats.containsKey(playerKey)) {
            System.out.println("Player not found in " + teamName + "!");
            return;
        }

        String role = playerRole.get(playerKey);
        System.out.println(playerName + " has the role: " + role);

        List<String> updatableStats = new ArrayList<>();
        if (role.equals("Batsman") || role.equals("All-Rounder")) {
            updatableStats.add("Runs Scored");
        }
        if (role.equals("Bowler") || role.equals("All-Rounder")) {
            updatableStats.add("Wickets");
        }
        updatableStats.add("Matches Played");
        updatableStats.add("Catches");

        for (String stat : updatableStats) {
            System.out.println("Enter value to add for " + stat + " (Current: " + playerStats.get(playerKey).get(stat) + "):");
            try {
                int valueToAdd = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                if (valueToAdd < 0) {
                    System.out.println("Invalid input! Value must be positive.");
                    return;
                }

                playerStats.get(playerKey).put(stat, playerStats.get(playerKey).get(stat) + valueToAdd);
                System.out.println(stat + " updated to: " + playerStats.get(playerKey).get(stat));
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                return;
            }
        }
        System.out.println("Player stats updated successfully!");
    }
    public static void displayTopPlayers(String statType) {
        if (!statType.equals("Runs Scored") && !statType.equals("Wickets")) {
            System.out.println("Invalid stat type.");
            return;
        }

        List<Map.Entry<String, Integer>> playerList = new ArrayList<>();
        for (String player : playerStats.keySet()) {
            String role = playerRole.get(player);
            if (statType.equals("Runs Scored") && (role.equals("Batsman") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }
            if (statType.equals("Wickets") && (role.equals("Bowler") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }
        }

        playerList.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        for (int i = 0; i < Math.min(3, playerList.size()); i++) {
            String playerName = playerList.get(i).getKey();
            int statValue = playerList.get(i).getValue();
            System.out.println((i + 1) + ". " + playerName + " - " + statValue + " " + statType);
        }
    }
    // Displays all available teams
    public static void displayTeams() {
        if (teamPlayers.isEmpty()) {
            System.out.println("No teams have been added yet.");
            return;
        }

        System.out.println("\nTotal Teams & Players:");
        for (String team : teams) {
            System.out.println(team + ":");
            List<String> players = teamPlayers.get(team);
            if (players == null || players.isEmpty()) {
                System.out.println("  No players added yet.");
            } else {
                for (String player : players) {
                    System.out.println("  - " + player.split("\\|")[0] + " (" + playerRole.get(player) + ")");
                }
            }
        }
    }


    // Displays all players in a given team
    public static void displayPlayersInTeam(String teamName) {
        if (!teamPlayers.containsKey(teamName)) {
            System.out.println("Team " + teamName + " does not exist.");
            return;
        }

        List<String> players = teamPlayers.get(teamName);
        if (players.isEmpty()) {
            System.out.println("No players have been added to " + teamName + " yet.");
            return;
        }

        System.out.println("\nPlayers in " + teamName + ":");
        for (String player : players) {
            System.out.println("- " + player + " (" + playerRole.get(player) + ")");
        }
    }

    // Displays a "Dream Team" of top players based on performance
    public static void displayDreamTeam() {
        System.out.println("\nDream Team Selection:");

        List<Map.Entry<String, Integer>> topBatsmen = new ArrayList<>();
        List<Map.Entry<String, Integer>> topBowlers = new ArrayList<>();

        // Extract top batsmen and bowlers
        for (String player : playerStats.keySet()) {
            String role = playerRole.get(player);

            // If the player is a batsman or all-rounder, consider their runs scored
            if (role.equals("Batsman") || role.equals("All-Rounder")) {
                topBatsmen.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get("Runs Scored")));
            }

            // If the player is a bowler or all-rounder, consider their wickets taken
            if (role.equals("Bowler") || role.equals("All-Rounder")) {
                topBowlers.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get("Wickets")));
            }
        }

        // Sort batsmen by runs scored (descending order)
        topBatsmen.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Sort bowlers by wickets taken (descending order)
        topBowlers.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Select the top 6 batsmen
        System.out.println("\nTop 6 Batsmen:");
        for (int i = 0; i < Math.min(6, topBatsmen.size()); i++) {
            System.out.println((i + 1) + ". " + topBatsmen.get(i).getKey() + " - " + topBatsmen.get(i).getValue() + " Runs");
        }

        // Select the top 5 bowlers
        System.out.println("\nTop 5 Bowlers:");
        for (int i = 0; i < Math.min(5, topBowlers.size()); i++) {
            System.out.println((i + 1) + ". " + topBowlers.get(i).getKey() + " - " + topBowlers.get(i).getValue() + " Wickets");
        }

        System.out.println("\nDream Team Selection Completed!");
    }

    public static void displayTeamWins() {
        System.out.println("\nTotal Matches Won by Each Team:");
        for (String team : teams) {
            int wins = teamWins.getOrDefault(team, 0);
            System.out.println("- " + team + " has won " + wins + " matches.");
        }
    }
}
