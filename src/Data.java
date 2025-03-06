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
    public static void addPlayerInfo(Scanner scanner) {
        System.out.print("Enter Player Name: ");
        String playerName = scanner.nextLine();
        System.out.print("Enter Team Name: ");
        String teamName = scanner.nextLine();
        System.out.print("Enter Player Role (Batsman/Bowler/All-Rounder): ");
        String role = scanner.nextLine();

        if (!teams.contains(teamName)) {
            System.out.println("Team does not exist. Add team first.");
            return;
        }



        System.out.println("Player added to " + teamName + " successfully as " + role + "!");
    }


    // Displays match summary (placeholder for now)
    public static void displayMatchSummary() {
        System.out.println("\n=== Match Summary ===");
        for (String team : matchResults.keySet()) {
            System.out.println(team + " - Runs Scored: " + matchResults.get(team).get("Runs Scored"));
        }
    }

    // Displays player rankings (placeholder for now)
    public static void displayPlayerRankings() {
        System.out.println("\n=== Player Rankings ===");
        System.out.println("(Ranking logic will be implemented later)");
    }
}