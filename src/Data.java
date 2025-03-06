import java.util.*;

public class Data {
    private static List<String> teams = new ArrayList<>();
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();
    private static Map<String, Map<String, Integer>> matchResults = new HashMap<>();

    // Adds team to the system
    public static void addMainData(Scanner scanner) {
        System.out.print("Enter Team Name: ");
        String teamName = scanner.nextLine();

        if (teams.contains(teamName)) {
            System.out.println("Team already exists!");
            return;
        }

        teams.add(teamName);
        teamPlayers.put(teamName, new ArrayList<>());
        System.out.println("Team added successfully!");
    }

    // Adds a player to a team
    public static void addPlayerPerformance(Scanner scanner) {
        System.out.print("Enter Player Name: ");
        String playerName = scanner.nextLine();
        System.out.print("Enter Team Name: ");
        String teamName = scanner.nextLine();
        System.out.print("Enter Player Role (Batsman/Bowler/All-Rounder/WicketKeeper/Fielder): ");
        String role = scanner.nextLine();

        if (!teams.contains(teamName)) {
            System.out.println("Team does not exist. Add team first.");
            return;
        }

        teamPlayers.get(teamName).add(playerName);
        playerStats.put(playerName, new HashMap<>());
        playerStats.get(playerName).put("Runs", 0);
        playerStats.get(playerName).put("Balls Faced", 0);
        playerStats.get(playerName).put("Wickets", 0);
        playerStats.get(playerName).put("Overs Bowled", 0);
        playerStats.get(playerName).put("Catches", 0);
        playerStats.get(playerName).put("Stumpings", 0);
        playerStats.get(playerName).put("Byes Conceded", 0);

        System.out.println("Player added to " + teamName + " successfully as " + role + "!");
    }

    // Logs match results
    public static void logMatchResult(Scanner scanner) {
        System.out.print("Enter Team 1 Name: ");
        String team1 = scanner.nextLine();
        System.out.print("Enter Team 2 Name: ");
        String team2 = scanner.nextLine();

        if (!teams.contains(team1) || !teams.contains(team2)) {
            System.out.println("Both teams must exist in the system.");
            return;
        }

        System.out.print("Enter Runs Scored by " + team1 + ": ");
        int runsTeam1 = scanner.nextInt();
        System.out.print("Enter Runs Scored by " + team2 + ": ");
        int runsTeam2 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String winner = (runsTeam1 > runsTeam2) ? team1 : team2;
        System.out.println("Match Winner: " + winner);

        matchResults.put(team1, new HashMap<>());
        matchResults.put(team2, new HashMap<>());
        matchResults.get(team1).put("Runs Scored", runsTeam1);
        matchResults.get(team2).put("Runs Scored", runsTeam2);
    }

    // Displays match summary
    public static void displayMatchSummary() {
        System.out.println("\n=== Match Summary ===");
        for (String team : matchResults.keySet()) {
            System.out.println(team + " - Runs Scored: " + matchResults.get(team).get("Runs Scored"));
        }
    }

    // Displays player rankings
    public static void displayPlayerRankings() {
        System.out.println("\n=== Player Rankings ===");
        System.out.println("Top 3 Batsmen by Runs:");
        displayTopPlayers("Runs");

        System.out.println("\nTop 3 Bowlers by Wickets:");
        displayTopPlayers("Wickets");

        System.out.println("\nTop 3 All-Rounders (Weighted Performance):");
        displayTopPlayers("All-Rounder");

        System.out.println("\nBest Wicket Keeper (Stumpings & Byes Stopped):");
        displayTopPlayers("Stumpings");
    }

    // Helper function to display top 3 players based on a stat
    private static void displayTopPlayers(String stat) {
        List<Map.Entry<String, Integer>> sortedPlayers = new ArrayList<>();
        for (String player : playerStats.keySet()) {
            if (playerStats.get(player).containsKey(stat)) {
                sortedPlayers.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(stat)));
            }
        }

        sortedPlayers.sort((a, b) -> b.getValue().compareTo(a.getValue())); // Sort in descending order

        int count = 0;
        for (Map.Entry<String, Integer> entry : sortedPlayers) {
            System.out.println(entry.getKey() + " - " + stat + ": " + entry.getValue());
            count++;
            if (count == 3) break; // Show top 3 players
        }
    }
}
