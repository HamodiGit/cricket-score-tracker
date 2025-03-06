import java.time.chrono.JapaneseEra;
import java.util.*;

public class Data {
    private static List<String> teams = new ArrayList<>();
    private static Map<String, List<String>> teamPlayers = new HashMap<>();
    private static Map<String, Map<String, Integer>> playerStats = new HashMap<>();
    private static Map<String, String> playerRole = new HashMap<>();

    // Prefilled data for testing purposes
    static {
        initializeData();
    }

    private static void initializeData() {
        System.out.println("Adding preset data...");

        teams.add("India");
        teams.add("Pakistan");
        teamPlayers.put("India", new ArrayList<>());
        teamPlayers.put("Pakistan", new ArrayList<>());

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
        System.out.println(" With Jersey Number: " + jersey +" having played " + played + " matches!");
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
    public static void displayTopPlayers(String statType) {
        if (!statType.equals("Runs Scored") && !statType.equals("Wickets")) {
            System.out.println("Invalid stat type.");
            return;
        }

        // Create a list to store player stats for sorting
        List<Map.Entry<String, Integer>> playerList = new ArrayList<>();

        for (String player : playerStats.keySet()) {
            String role = playerRole.get(player);

            // For batsmen, check Runs Scored
            if (statType.equals("Runs Scored") && (role.equals("Batsman") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }

            // For bowlers, check Wickets
            if (statType.equals("Wickets") && (role.equals("Bowler") || role.equals("All-Rounder"))) {
                playerList.add(new AbstractMap.SimpleEntry<>(player, playerStats.get(player).get(statType)));
            }
        }

        // Sort the players in descending order of the chosen stat
        playerList.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Display top 3 players
        System.out.println("\nTop 3 Players based on " + statType + ":");
        for (int i = 0; i < Math.min(3, playerList.size()); i++) {
            String playerName = playerList.get(i).getKey();
            int statValue = playerList.get(i).getValue();
            System.out.println((i + 1) + ". " + playerName + " - " + statValue + " " + statType);
        }
    }

}