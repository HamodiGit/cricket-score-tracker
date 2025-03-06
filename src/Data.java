import java.time.chrono.JapaneseEra;
import java.util.*;

public class Data {
    private static List<String> teams = new ArrayList<>();
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();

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
        int jersey;
        int played;
        System.out.print("Enter Jersey Number: ");
        try {
            jersey = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input, Jersey number must be a number!");
            scanner.nextLine();
            return;
        }
        System.out.print("Enter Number of Matches Played: ");
        try {
            played = scanner.nextInt();
            scanner.nextLine(); // Consume the newline
        } catch (InputMismatchException e) {
            System.out.println("Invalid input, Matches Played must be a number!");
            scanner.nextLine(); // Clear invalid input
            return;
        }
        // Makes sure we have the Team that the player is being added to.
        if (!teams.contains(teamName)) {
            System.out.println("Team does not exist. Add team first.");
            return;
        }
        // Makes sure that there are no duplicate players
        if (playerStats.containsKey(playerName)) {
            System.out.println("Player already exists!");
            return;
        }

        teamPlayers.get(teamName).add(playerName);
        // initialising Scores for Each player
        playerStats.put(playerName, new HashMap<>());
        playerStats.get(playerName).put("Jersey Number", jersey);
        playerStats.get(playerName).put("Wickets", 0);
        playerStats.get(playerName).put("Catches", 0);
        playerStats.get(playerName).put("Runs Scored", 0);
        playerStats.get(playerName).put("Matches Played", played);


        System.out.println("Player added to " + teamName + " successfully as " + role + "&");
        System.out.println(" With Jersey Number: " + jersey +" having played" + played +" matches!");
    }

    public static void displayPlayerStat(String playerName, String type) {

    }
}