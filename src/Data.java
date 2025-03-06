import java.time.chrono.JapaneseEra;
import java.util.*;

public class Data {
    private static List<String> teams = new ArrayList<>();
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();
    private static Map<String, String> playerRole = new HashMap<>();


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

        String role = "";
        while (true) {
            System.out.println("\nSelect Player Role:");
            System.out.println("1 - Batsman");
            System.out.println("2 - Bowler");
            System.out.println("3 - All-Rounder");
            System.out.print("Enter your choice (1/2/3): ");

            int roleChoice;
            try {
                roleChoice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 3.");
                scanner.nextLine();
                return;
            }

            if (roleChoice == 1) {
                role = "Batsman";
                break;
            } else if (roleChoice == 2) {
                role = "Bowler";
                break;
            } else if (roleChoice == 3) {
                role = "All-Rounder";
                break;
            } else {
                System.out.println("Invalid choice! Please select a valid role (1, 2, or 3).");
            }
        }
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
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input, Matches Played must be a number!");
            scanner.nextLine();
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
        if (playerRole.containsKey(playerName)) {
            System.out.println("Player already exists!");
            return;
        }
        // Assigning Team with players and players with their roles.
        playerRole.put(playerName, role);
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
        if (!playerStats.containsKey(playerName)) {
            System.out.println("Player " + playerName + " does not exist!");
            return;
        }
        int statValue = playerStats.get(playerName).get(type);
        System.out.println("Player " + playerName + " has " + statValue + " " + type +"." );
    }

    public static void updatePlayerStats(Scanner scanner) {
        System.out.print("Enter Player Name: ");
        String playerName = scanner.nextLine();

        String role = playerRole.get(playerName);
        System.out.println(playerName + " has " + role + ".");

        List<String> update = new ArrayList<>();
        if (role.equals("Batsman")) {
            update = Arrays.asList("Runs Scored", "Matches Played","Catches");
        } else if (role.equals("Bowler")) {
            update = Arrays.asList("Wickets", "Matches Played", "Catches");
        } else if (role.equals("All-Rounder")) {
            update = Arrays.asList("Runs Scored", "Matches Played", "Catches", "Wickets");
        }

        for (String stat : update) {
            System.out.println("Enter Value to be added for " + stat + " (Current: " + playerStats.get(playerName).get(stat) + ")");

            try {
                int valueToAdd = scanner.nextInt();
                scanner.nextLine();
                if (valueToAdd<=0){
                    System.out.println("Invalid input! Please enter positive number!.");
                    return;
                }
                playerStats.get(playerName).put(stat, playerStats.get(playerName).get(stat) + valueToAdd);

                System.out.println(stat + " updated to" + playerStats.get(playerName).get(stat) + ".");

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number!");
                scanner.nextLine();
                return;
            }
        }
        System.out.println("Stats updated successfully!");
    }
}